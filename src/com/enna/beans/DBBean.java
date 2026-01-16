package com.enna.beans;

public class DBBean {
	private String driverClass;
	private String driverUrl;
	private String dbUserName;
	private String dbPassword;
	public String getDriverClass() {
		return driverClass;
	}
	public void setDriverClass(String driverClass) {
		this.driverClass = driverClass;
	}
	public String getDriverUrl() {
		return driverUrl;
	}
	public void setDriverUrl(String driverUrl) {
		this.driverUrl = driverUrl;
	}
	public String getDbUserName() {
		return dbUserName;
	}
	public void setDbUserName(String dbUserName) {
		this.dbUserName = dbUserName;
	}
	public String getDbPassword() {
		return dbPassword;
	}
	public void setDbPassword(String dbPassword) {
		this.dbPassword = dbPassword;
	}
	
	public void dbDetails() {
		System.out.println("Database Details.......");
		System.out.println("Driver class:"+driverClass);
		System.out.println("Driver url:"+driverUrl);
		System.out.println("DB user name:"+dbUserName);
		System.out.println("Db password:"+dbPassword);
	}
}
