package org.example;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurerAdapter;
import org.springframework.ws.server.EndpointInterceptor;
import org.springframework.ws.soap.server.endpoint.interceptor.PayloadValidatingInterceptor;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

import java.util.List;

@EnableWs
@Configuration
public class WebServiceConfig extends WsConfigurerAdapter {
	@Bean
	public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
			ApplicationContext applicationContext) {
		MessageDispatcherServlet servlet = new MessageDispatcherServlet();
		servlet.setApplicationContext(applicationContext);
		servlet.setTransformWsdlLocations(true);
		return new ServletRegistrationBean<>(servlet, "/ws/*");
	}

	@Bean(name = "books")
	public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema booksSchema) {
		DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
		wsdl11Definition.setPortTypeName("BooksPort");
		wsdl11Definition.setLocationUri("/ws");
		wsdl11Definition.setTargetNamespace("http://example.com/book-web-service");
		wsdl11Definition.setSchema(booksSchema);
		return wsdl11Definition;
	}

	@Bean
    public XsdSchema booksSchema() {
        return new SimpleXsdSchema(new ClassPathResource("books.xsd"));
    }

    @Bean
    public Jaxb2Marshaller jaxb2Marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setClassesToBeBound(
                org.example.soap.SoapMessages.Author.class,
                org.example.soap.SoapMessages.Book.class,
                org.example.soap.SoapMessages.GetBookRequest.class,
                org.example.soap.SoapMessages.GetBookResponse.class,
                org.example.soap.SoapMessages.CreateBookRequest.class,
                org.example.soap.SoapMessages.CreateBookResponse.class,
                org.example.soap.SoapMessages.UpdateBookRequest.class,
                org.example.soap.SoapMessages.UpdateBookResponse.class,
                org.example.soap.SoapMessages.DeleteBookRequest.class,
                org.example.soap.SoapMessages.DeleteBookResponse.class,
                org.example.soap.SoapMessages.GetAuthorRequest.class,
                org.example.soap.SoapMessages.GetAuthorResponse.class,
                org.example.soap.SoapMessages.CreateAuthorRequest.class,
                org.example.soap.SoapMessages.CreateAuthorResponse.class,
                org.example.soap.SoapMessages.DeleteAuthorRequest.class,
                org.example.soap.SoapMessages.DeleteAuthorResponse.class);
        return marshaller;
    }

    @Override
    public void addInterceptors(List<EndpointInterceptor> interceptors) {
        PayloadValidatingInterceptor validator = new PayloadValidatingInterceptor();
        validator.setXsdSchema(booksSchema());
        validator.setValidateRequest(true);
        validator.setValidateResponse(true);
        interceptors.add(validator);
    }
}