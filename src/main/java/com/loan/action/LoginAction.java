package com.loan.action;

import com.opensymphony.xwork2.ActionSupport;
import com.loan.service.LoginService;

public class LoginAction extends ActionSupport {
    private String username;
    private String password;
    private LoginService loginService;

    public String execute() {
        return SUCCESS;
    }

    public void setLoginService(LoginService loginService) {
        this.loginService = loginService;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
