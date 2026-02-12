package com.example;
import org.springframework.web.bind.annotation.*;
@RestController
public class HelloController
{
	@GetMapping("/")
	public String home()
	{
		return "This is a Example for GetMapping";
	}
	@GetMapping("/s65")
	public String S65()
	{
		return "This is a FSAD 65 Class Room";
	}
	@GetMapping("cse")
	public String CSE()
	{
		return "This is CSE Department";
	}
	@GetMapping("klu")
	public String klu()
	{
		String str
			= "<html>"
			+ "<body bgcolor=yellow>"
			+ "<font color = \"green\">"
			+ "<h2> Welcome To KL University</h2>"
			+ "</font>"
			+ "</body>"
			+ "</html>";
		return str;
	}
	@GetMapping("tanuja")
	public String Tanuja()
	{
		String str
			= "<html>"
			+ "<body bgcolor=yellow>"
			+ "<font color = \"green\">"
			+ "<h2><marquee> Welcome To KL University</h2></marquee>"
			+ "</font>"
			+ "</body>"
			+ "</html>";
		return str;
	}
}