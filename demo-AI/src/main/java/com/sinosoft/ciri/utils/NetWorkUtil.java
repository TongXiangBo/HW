package com.sinosoft.ciri.utils;


//import org.apache.commons.lang3.StringUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.ServerHttpRequest;

//import javax.servlet.http.HttpServletRequest;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.util.Enumeration;
import java.util.Optional;
import java.util.Properties;

public class NetWorkUtil {
    private static final Logger log = LoggerFactory.getLogger(NetWorkUtil.class);
    private static final String IP_UNKNOWN = "unknown";
    private static final String IP_LOCAL = "127.0.0.1";
    private static final int IP_LEN = 15;
    private static final String CANAL_IP_PREFIX = "10.16";
    private static Properties prop = null;
    private static String localhost = "";
    private static String serviceName = "";

    public NetWorkUtil() {
    }

    private static void initProperies() {
        if (prop == null) {
            prop = new Properties();

            try {
                InputStream in = NetWorkUtil.class.getResourceAsStream("/application.properties");
                Throwable var1 = null;

                try {
                    if (null != in) {
                        prop.load(in);
                    }
                } catch (Throwable var11) {
                    var1 = var11;
                    throw var11;
                } finally {
                    if (in != null) {
                        if (var1 != null) {
                            try {
                                in.close();
                            } catch (Throwable var10) {
                                var1.addSuppressed(var10);
                            }
                        } else {
                            in.close();
                        }
                    }

                }
            } catch (Exception var13) {
                log.error("load application.properties failure!", var13);
            }
        }

    }

    public static String getSessionID(HttpServletRequest request) {
        return request.getSession().getId();
    }

    public static String getRemoteHost(HttpServletRequest request) {
        if (request == null) {
            return null;
        } else {
            String ip = request.getHeader("x-forwarded-for");
            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("Proxy-Client-IP");
            }

            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("WL-Proxy-Client-IP");
            }

            if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getRemoteAddr();
            }

            String[] arr = ip.split(",");
            String[] var3 = arr;
            int var4 = arr.length;

            for(int var5 = 0; var5 < var4; ++var5) {
                String str = var3[var5];
                if (!"unknown".equalsIgnoreCase(str)) {
                    ip = str;
                    break;
                }
            }

            return "0:0:0:0:0:0:0:1".equals(ip) ? "127.0.0.1" : ip;
        }
    }

    public static String getRemoteHost(ServerHttpRequest request) {
        HttpHeaders headers = request.getHeaders();
        String ipAddress = headers.getFirst("x-forwarded-for");
        if (ipAddress == null || ipAddress.length() == 0 || "unknown".equalsIgnoreCase(ipAddress)) {
            ipAddress = headers.getFirst("Proxy-Client-IP");
        }

        if (ipAddress == null || ipAddress.length() == 0 || "unknown".equalsIgnoreCase(ipAddress)) {
            ipAddress = headers.getFirst("WL-Proxy-Client-IP");
        }

        if (ipAddress == null || ipAddress.length() == 0 || "unknown".equalsIgnoreCase(ipAddress)) {
            ipAddress = (String) Optional.ofNullable(request.getRemoteAddress()).map((address) -> {
                return address.getAddress().getHostAddress();
            }).orElse("");
            if ("127.0.0.1".equals(ipAddress)) {
                try {
                    InetAddress inet = InetAddress.getLocalHost();
                    ipAddress = inet.getHostAddress();
                } catch (UnknownHostException var4) {
                }
            }
        }

        if (ipAddress != null && ipAddress.length() > 15) {
            int index = ipAddress.indexOf(",");
            if (index > 0) {
                ipAddress = ipAddress.substring(0, index);
            }
        }

        return ipAddress;
    }

    public static String getLocalIP() {
        if (localhost == null || "".equals(localhost)) {
            if (isWindowsOS()) {
                localhost = getWindowsIP();
            } else {
                localhost = getLinuxLocalIp();
            }
        }

        return localhost;
    }

    public static boolean isWindowsOS() {
        boolean isWindowsOS = false;
        String osName = System.getProperty("os.name");
        if (osName.toLowerCase().indexOf("windows") > -1) {
            isWindowsOS = true;
        }

        return isWindowsOS;
    }

    public static String getLocalHostName() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException var1) {
            log.error("get hostname failure!", var1);
            return null;
        }
    }

    public static String getServiceName() {
        if (serviceName == null || "".equals(serviceName)) {
            String appName = prop.getProperty("spring.application.name");
            String namespaces = System.getProperty("apollo.bootstrap.namespaces");
            String env = "dev";
            if (StringUtils.isNotBlank(namespaces) && namespaces.contains("-")) {
                env = namespaces.split("-")[1];
            }

            serviceName = appName + "-" + env;
        }

        return serviceName;
    }

    private static String getWindowsIP() {
        String serverIP = "";
        InetAddress addr = null;

        try {
            addr = InetAddress.getLocalHost();
        } catch (UnknownHostException var4) {
        }

        if (null != addr) {
            byte[] ipAddr = addr.getAddress();

            for(int i = 0; i < ipAddr.length; ++i) {
                if (i > 0) {
                    serverIP = serverIP + ".";
                }

                serverIP = serverIP + (ipAddr[i] & 255);
            }
        }

        return serverIP;
    }

    private static String getLinuxLocalIp() {
        String ip = "";

        try {
            Enumeration en = NetworkInterface.getNetworkInterfaces();

            while(true) {
                NetworkInterface intf;
                String name;
                do {
                    do {
                        if (!en.hasMoreElements()) {
                            return ip;
                        }

                        intf = (NetworkInterface)en.nextElement();
                        name = intf.getName();
                    } while(name.contains("docker"));
                } while(name.contains("lo"));

                Enumeration enumIpAddr = intf.getInetAddresses();

                while(enumIpAddr.hasMoreElements()) {
                    InetAddress inetAddress = (InetAddress)enumIpAddr.nextElement();
                    if (!inetAddress.isLoopbackAddress()) {
                        String ipaddress = inetAddress.getHostAddress().toString();
                        if (!ipaddress.contains("::") && !ipaddress.contains("0:0:") && !ipaddress.contains("fe80") && !ipaddress.startsWith("10.16")) {
                            ip = ipaddress;
                        }
                    }
                }
            }
        } catch (Exception var7) {
            ip = "127.0.0.1";
            log.error("get linux localip failure!", var7);
            return ip;
        }
    }

    static {
        initProperies();
    }
}