package org.scoula.ex03.controller;

import lombok.extern.java.Log;
import lombok.extern.log4j.Log4j2;
import org.scoula.ex03.dto.SampleDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;

@Controller
@RequestMapping("/sample")
@Log4j2
public class SampleController {

    //get/post방식과 상관없이 모든 방식에 동일한 처리를 하고 싶은 경우
    @RequestMapping("") // /sample호출했을 때.
    public void basic(){
        log.info("basic() 호출됨.");
    }

    @RequestMapping(value="/basic", method= {RequestMethod.GET, RequestMethod.POST})  // url: /sample/basic
    public void basicGet(){
        log.info("basic get............");
    }

    @GetMapping("/basicOnlyGet")  // url: /sample/basicOnlyGet
    public void basicGet2(){
        log.info("basic get only get............");
    }

    @GetMapping("/ex02") //    /sample/ex01?name=hong&age=100
    public void ex02(@RequestParam("name") String name,
                     @RequestParam("age") int age){
        log.info(name + " " + age);
    } //view역할의 jsp는 /sample/ex01을 가지고 만든다.

    @GetMapping("/ex01") //    /sample/ex01?name=hong&age=100
    public void ex01(SampleDTO sampleDTO){
        //sampleDTO객체내에 set파라메터명()를 불러서 멤버 변수에 넣어줌.
        log.info(sampleDTO);
    }

    @GetMapping("/ex02List")
    //public void ex02List(@RequestParam("ids") ArrayList<String> ids){
    public void ex02List(@RequestParam("ids") String[] ids){
        log.info(Arrays.toString(ids)); //array
        //log.info(ids); //arraylist
    }

    @GetMapping("/ex04")
    public String ex04(SampleDTO sampleDTO,
                       @ModelAttribute("page") int page) {
        log.info("dto: " + sampleDTO);
        log.info("page: " + page);
        return "sample/ex04";
    }

    @GetMapping("/ex07") // /sample/ex07
    public @ResponseBody SampleDTO ex07() {
        log.info("/ex07........");
        SampleDTO dto= new SampleDTO();
        dto.setAge(10);
        dto.setName("홍길동");
        return dto;
    }
}
