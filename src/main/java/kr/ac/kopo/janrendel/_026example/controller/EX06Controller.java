package kr.ac.kopo.janrendel._026example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EX06Controller {
//    @GetMapping("exam06")
//    public String requestmethod(Model model){
//        model.addAttribute("title1", "Model 유형연습1");
//        model.addAttribute("title2", "문자열값 또는 객체참조값 전달 가능");
//        return "viewPage";
//    }
    @GetMapping("exam06")
    public String requestmethod(Model model){
        model.addAttribute("title1", "Model 유형연습1-2");
        model.addAttribute("title2", "문자열값 또는 객체참조값 전달 가능");
        return "viewPage06";
    }
}
