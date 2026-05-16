package com.longfan.blog_new.contrller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author longfan
 */
@RestController
public class Test {

    @ResponseBody
    @RequestMapping("/test")
    public String test(){
        return "hjsdjh";
    }
}
