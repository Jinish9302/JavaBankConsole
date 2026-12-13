package dev.jtriv9302.jbc.service;

import dev.jtriv9302.jbc.model.User;

import java.util.Date;

public class SessionService {
    private static SessionService instance;
    private SessionService() {}
    public static SessionService getInstance() {
        if (instance == null) {
            instance = new SessionService();
        }
        return instance;
    }
    private User user;
    private Date validUntil;

    public void Login(User user) {
        this.user = user;
        this.validUntil = new Date(System.currentTimeMillis() + 60 * 60 * 1000); // 60 minutes from now
    }
    public void Logout() {
        this.user = null;
        this.validUntil = null;
    }
    public boolean isValid() {
        return this.user != null && this.validUntil != null && this.validUntil.after(new Date());
    }
}
