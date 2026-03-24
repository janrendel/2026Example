package kr.ac.kopo.janrendel._026example.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(value = "/home")
public class EX05Controller {
    public String requestMethod(){
        return "view04";
    }

}
