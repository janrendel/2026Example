package kr.ac.kopo.janrendel._026example.controller;

import kr.ac.kopo.janrendel._026example.domain.Member;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
//import org.springframework.web.bind.annotation.MatrixVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class Example09Controller {
    @GetMapping("/member")
    public String requestForm(){
        return "signUp";
    }

    @PostMapping("/member")
    public String requestFormResult(/*@MatrixVariable*/ Member member, Model model){
//        model.addAttribute("member", member);
        return "signUpResult";
    }

    @InitBinder
    public void initBinder(WebDataBinder binder){
        binder.setAllowedFields("id", "city", "hobby");
        binder.setAllowedFields("passwd", "city");
    }
}
