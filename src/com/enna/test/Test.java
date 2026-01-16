package com.enna.test;

import org.springframework.context.support.GenericXmlApplicationContext;

import com.enna.beans.DBBean;

public class Test {

	public static void main(String[] args) {
		System.setProperty("spring.profiles.active", "xxx");
		GenericXmlApplicationContext context=new GenericXmlApplicationContext();
		context.load("/com/enna/resources/applicationContex_development.xml","/com/enna/resources/applicationContex_production.xml","/com/enna/resources/xxx.xml");
		//now refresh the context ,to set the required configuration
		context.refresh();
		DBBean dbbean=(DBBean)context.getBean("dbbean");
		dbbean.dbDetails();
		
	}

}
