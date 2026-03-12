package ex.tp4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

import ex.tp4.servlet.EmployeeServlet;

@SpringBootApplication
public class Tp4Application {

	public static void main(String[] args) {
		SpringApplication.run(Tp4Application.class, args);
	}
	
	// Enregistrer la Servlet manuellement
	@Bean
	public ServletRegistrationBean<EmployeeServlet> employeeServletRegistration() {
	    ServletRegistrationBean<EmployeeServlet> registration = 
	        new ServletRegistrationBean<>(new EmployeeServlet(), "/employee/*");
	    registration.setLoadOnStartup(1);
	    return registration;
	}
}