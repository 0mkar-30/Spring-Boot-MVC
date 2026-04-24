package in.omkar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import in.omkar.model.Student;


@Controller
public class HomeController {

	@RequestMapping("/test")
	@ResponseBody
	String fun() {
		
		return "Hello Omkar";
		
	}
	
	@RequestMapping("/hello")
	String fun1() {
		
		
		return "viewpage.jsp";
		
	}
	
	@RequestMapping("/test2")
	String fun2() {
		
		return "page.jsp";
		
	}
	
	
	@RequestMapping("/demo")
	String fun3(Model m) {
		
		Student s=new Student(101,"omkar",90);
		
		m.addAttribute("sobj", s);
		
		
		return "page2.jsp";
		
	}
	
	@RequestMapping("/demo2")
	ModelAndView fun4() {
	
		Student s=new Student(102,"OMKAR BAGMARE",30);
		
	   ModelAndView mv=new ModelAndView("page3.jsp");
	
	    mv.addObject("sobj", s);
	
	return mv;
	
	}
	
}
