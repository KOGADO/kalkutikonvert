package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller()
public class HomeController {

	@GetMapping("/")
	String index() {
		return "home";
	}

	@GetMapping("/home")
	String home(Model model, @RequestParam(value = "NamePrint", required = false, defaultValue = "") String name) {

		String test = "Не пусто";

		if (name == null) {
			test = "Пусто";
		}

		model.addAttribute("name", name);
		return "home";
	}

	@PostMapping("/home")
	String toPrintText(Model model, @RequestParam(value = "NamePrint", required = false, defaultValue = "") String name) {
		model.addAttribute("name", name);
		return "home";
	}

	@GetMapping("/calc")
	String calc() {
		return "calc";
	}

	@PostMapping("/calc")
	String calculate(@RequestParam("a") double a,
			@RequestParam("b") double b,
			@RequestParam("op") String op,
			RedirectAttributes redirectAttributes) {
		double result;
		switch (op) {
			case "add":
				result = a + b;
				break;
			case "sub":
				result = a - b;
				break;
			case "mul":
				result = a * b;
				break;
			case "div":
				result = b == 0 ? Double.NaN : a / b;
				break;
			default:
				result = Double.NaN;
		}
		redirectAttributes.addAttribute("result", result);
		return "redirect:/calc/result";
	}

	@GetMapping("/calc/result")
	String calcResult(@RequestParam(value = "result", required = false) Double result, Model model) {
		model.addAttribute("result", result);
		return "calc_result";
	}

	@GetMapping("/convert")
	String convertPage(Model model,
			@RequestParam(value = "amount", required = false) Double amount,
			@RequestParam(value = "from", required = false) String from,
			@RequestParam(value = "to", required = false) String to,
			@RequestParam(value = "converted", required = false) Double converted) {
		model.addAttribute("amount", amount);
		model.addAttribute("from", from);
		model.addAttribute("to", to);
		model.addAttribute("converted", converted);
		return "convert";
	}

	@PostMapping("/convert")
	String doConvert(@RequestParam("amount") double amount,
			@RequestParam("from") String from,
			@RequestParam("to") String to,
			Model model) {
		double rate = getRate(from, to);
		double converted = amount * rate;
		model.addAttribute("amount", amount);
		model.addAttribute("from", from);
		model.addAttribute("to", to);
		model.addAttribute("converted", converted);
		return "convert";
	}

	private double getRate(String from, String to) {
		if (from.equals(to)) return 1.0;
		// Простые фиктивные курсы для примера
		double usdToRub = 90.0;
		double eurToRub = 100.0;
		double usdToEur = usdToRub / eurToRub;

		switch (from + ":" + to) {
			case "USD:RUB": return usdToRub;
			case "RUB:USD": return 1.0 / usdToRub;
			case "EUR:RUB": return eurToRub;
			case "RUB:EUR": return 1.0 / eurToRub;
			case "USD:EUR": return usdToEur;
			case "EUR:USD": return 1.0 / usdToEur;
			default: return 1.0;
		}
	}
}
