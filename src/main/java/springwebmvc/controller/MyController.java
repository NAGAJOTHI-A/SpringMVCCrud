package springwebmvc.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import sppringwebmvc.dto.Student;
import springwebmvc.dao.StudentDao;

@Controller
public class MyController {

	@RequestMapping("/insert")
	@ResponseBody
	public String insert(@ModelAttribute Student student) {
		System.out.println(student);
		StudentDao studentDao=new StudentDao();
		return studentDao.insert(student);

	}
	
	//localhost:1234/springwebmvc/fid?id=1
    //public ModelAndView fetchById(@RequestParam("id") long id) {
	@RequestMapping("/fid")
	
	public ModelAndView fetchById(@ModelAttribute Student std) {
		StudentDao studentDao=new StudentDao();
		Student student=studentDao.fetchById(std.getId());
		
		ModelAndView modelAndView=new ModelAndView("fetch.jsp");
		modelAndView.addObject("data",student);
		return modelAndView;
	}
	
	
   //localhost:1234/springwebmvc/did/1
   // public String deleteById(@PathVariable("id") long id) {
	@RequestMapping("/did")
	@ResponseBody
	public ModelAndView deleteById(@ModelAttribute Student std) {
		StudentDao studentDao=new StudentDao();
		studentDao.deleteById(std.getId());
		
        List<Student> list=studentDao.fetchAll();	
		ModelAndView modelAndView=new ModelAndView("fetchall.jsp");
		modelAndView.addObject("data",list);
		return modelAndView;
		
	}
	
	@RequestMapping("/fall")
	public ModelAndView fetchAll() {
		StudentDao studentDao=new StudentDao();
		List<Student> list=studentDao.fetchAll();
		
		ModelAndView modelAndView=new ModelAndView("fetchall.jsp");
		modelAndView.addObject("data",list);
		return modelAndView;
	}
	
	
	@RequestMapping("/dall")
	@ResponseBody
	public String deleteAll() 
	{
		StudentDao student=new StudentDao();
		return student.deleteAll();
		
	}
	
	@RequestMapping("/update")
	public ModelAndView edit(@ModelAttribute Student student) {
		StudentDao studentDao=new StudentDao();
		studentDao.edit(student);
		List<Student> list=studentDao.fetchAll();
		ModelAndView modelAndView=new ModelAndView("fetchall.jsp");
		modelAndView.addObject("data",list);
		return modelAndView;
		
	}
	
	
}
