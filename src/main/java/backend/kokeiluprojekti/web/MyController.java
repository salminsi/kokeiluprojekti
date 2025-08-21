package backend.kokeiluprojekti.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MyController {

    @RequestMapping("/hello")
    @ResponseBody
    public String returnGreeting(
            @RequestParam(name = "location", required = false, defaultValue = "Kuu") String paikka,
            @RequestParam(name = "name", required = false, defaultValue = "Muumi") String etunimi) {
        return "Welcome to the " + paikka + " " + etunimi + "!";

    }

    @RequestMapping("/hello2")
    @ResponseBody
    public String sayGreeting(
            @RequestParam(name = "nimesi", required = false, defaultValue = "Muumi") String etunimi,
            @RequestParam int age) {
        return "Hei " + etunimi + ", " + age + " vuotta";
    }

    @RequestMapping("/index")
    @ResponseBody
    public String returnMain() {
        return "This is the main page";

    }

    @RequestMapping("/contact")
    @ResponseBody
    public String returnContact() {
        return "This is the contact page";

    }

}
