package com.sinosoft.ciri.controller;

import com.sinosoft.ciri.service.TestService;
import com.sinosoft.ciri.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {
@Autowired
TestService testService;
    @GetMapping("/test")
    public Result test(){
      String str=  testService.testService();
        return Result.success(str);
    }
}
