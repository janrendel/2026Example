package kr.ac.kopo.janrendel._026example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class EX08Controller {
    @GetMapping("/exam08")
    public ModelAndView requestMethod(Model model){
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("title1", "ModelAndView 연습");
        modelAndView.addObject("title2", "ModelAndView AddObject()와 setViewName()를 사용");
        modelAndView.setViewName("viewPage");
        return modelAndView;
    }
}
