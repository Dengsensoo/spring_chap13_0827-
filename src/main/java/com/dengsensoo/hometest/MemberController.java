package com.dengsensoo.hometest;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MemberController {
	
	@RequestMapping(value = "/login")
	public String login(HttpServletRequest request, Model model) {
		return "login";
	}
	
	@RequestMapping(value = "/login2")
	public String login2(HttpServletRequest request, Model model) {
		return "login2";
	}
	
	@RequestMapping(value = "/join")
	public String join(HttpServletRequest request, Model model) {
		return "join";
	}
	
	@RequestMapping(value = "/loginOk")
	public String loginOk(HttpServletRequest request, HttpServletRequest response, Model model, HttpSession session) {
		
		String mid = request.getParameter("mid");
		String mpw = request.getParameter("mpw");
		
		model.addAttribute("mid", mid);
		if(mid.equals("tiger") && mpw.equals("12345")) { // 참이면 로그인 성공
			session.setAttribute("sessionId", mid);
			return "loginOk";
		} else { // 로그인 실패
			return "loginFail";
		}
		
	}
	
	@RequestMapping(value = "/loginOk2")
	public String loginOk2(@RequestParam("mid") String mid, @RequestParam("mpw") String mpw, HttpServletRequest response, Model model, HttpSession session) {
		
		model.addAttribute("mid", mid);
		if(mid.equals("tiger") && mpw.equals("12345")) { // 참이면 로그인 성공
			session.setAttribute("sessionId", mid);
			return "loginOk2";
		} else { // 로그인 실패
			return "loginFail";
		}
		
	}
	@RequestMapping(value = "/boardList/{bnum}")
	public String boardList(@PathVariable String bnum, Model model) { // parameter 이름 없이 전달된 값 받아오기
		model.addAttribute("bnum", bnum);
		
		return "boardList";
	}
	
	@RequestMapping(value = "/joinOk", method = RequestMethod.POST)
	public String joinOk(MemberDto memberDto, Model model) { // parameter 이름 없이 전달된 값 받아오기
		// MemberDto의 멤버변수와 form의 parameter 이름이 일치해야 함
//		String mid = request.getParameter("mid");
//		String mpw = request.getParameter("mpw");
//		String mname = request.getParameter("mname");
//		String mage = request.getParameter("mage");
//		
//		MemberDto memberDto = new MemberDto(mid, mpw, mname, mage); // 받아온 값으로 MemberDto 객체 초기화
		
		model.addAttribute("memberDto", memberDto);
		
		return "joinOk";
	}
	
	@RequestMapping(value = "/joinOk", method = RequestMethod.GET)
	public String joinOk2(MemberDto memberDto, Model model) { // parameter 이름 없이 전달된 값 받아오기
		// MemberDto의 멤버변수와 form의 parameter 이름이 일치해야 함
//		String mid = request.getParameter("mid");
//		String mpw = request.getParameter("mpw");
//		String mname = request.getParameter("mname");
//		String mage = request.getParameter("mage");
//		
//		MemberDto memberDto = new MemberDto(mid, mpw, mname, mage); // 받아온 값으로 MemberDto 객체 초기화
		
		model.addAttribute("memberDto", memberDto);
		
		return "joinOk";
	}
	
	@RequestMapping(value = "/studentOk")
	public String studentInfo(@ModelAttribute("sInfo") StudentInformationDto studentInformationDto,  Model model) {
		
		//model.addAttribute("studentInformationDto", studentInformationDto);
		
		return "studentOk";
	}
	
}
