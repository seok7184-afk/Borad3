package com.green.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.beanvalidation.CustomValidatorBean;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import com.green.BoardApplication;
import com.green.user.dto.UserDto;
import com.green.user.mapper.UserMapper;

@Controller
@RequestMapping("/User")
public class UserController {

    private final BoardApplication boardApplication;
	@Autowired
	private UserMapper userMapper;

    UserController(BoardApplication boardApplication) {
        this.boardApplication = boardApplication;
    }
	
	// /Users/List
	@RequestMapping("/List")
	public  String  list(Model model) {
		List<UserDto> userList = userMapper.getUserList();
		System.out.println(userList);
		model.addAttribute("userList", userList);
		return "users/list";
	}
	
	// /User/WriteForm
	@RequestMapping("/WriteForm")
	public  String  writeForm() {      
	   return  "users/write";  // write.jsp 로 이동
	}
	// /User/Write
	@RequestMapping("/Write")
	public  String  write(UserDto userDto) {
		userMapper.insertUser(userDto);
		return "redirect:/User/List";
	}
	// /User/Delete
	@RequestMapping("/Delete")
	public  ModelAndView  delete(UserDto userDto) {
		
		//넘겨받은 자료를 출력
		System.out.println("UserDto2" + userDto);
		
		// db의 자료를 삭제
		userMapper.deleteUser(userDto);
		
		// 목록으로 이동
		ModelAndView mv = new ModelAndView();
		mv.setViewName("redirect:/User/List");
		return mv;
	}
	// /User/UpdateForm
	@RequestMapping("/UpdateForm")
	public  ModelAndView  updateForm(UserDto userDto) {
		// 넘어온 userDto 정보
		System.out.println("userDto:" + userDto);
		
		// 수정을 위해 db 에서 조회한 정보
		UserDto user = userMapper.getUser(userDto);
		System.out.println("조회한 userDto:" + user);
		
		ModelAndView mv = new ModelAndView();
		mv.setViewName("users/update");
		mv.addObject("user", user);
		return mv;
	}
	
	// /User/Update
	// userid=01&passwd=1234&username=%EC%84%9D%EA%B0%80%EA%B2%BD&email=seok9388%40namver.com
	@RequestMapping("/Update")
	public  ModelAndView  update(UserDto userDto) {
		
		userMapper.updateUser(userDto);
		
		ModelAndView  mv = new ModelAndView();
		mv.setViewName("redirect:/User/List");
		 return mv;
	}
	
	
	
	
	
	
}
