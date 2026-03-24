package kr.ac.kopo.janrendel._026example.Controller;

import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Repository
public class EX02Controller {
    @RequestMapping(value = "/exam02",method = RequestMethod.GET)
    public String requestmethod(){
        return "연습중";
    }
}
