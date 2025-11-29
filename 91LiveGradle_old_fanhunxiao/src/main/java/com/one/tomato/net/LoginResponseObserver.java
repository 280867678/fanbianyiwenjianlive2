package com.one.tomato.net;

public interface LoginResponseObserver {
    void onLoginCancel();

    void onLoginFail();

    void onLoginSuccess();
}
