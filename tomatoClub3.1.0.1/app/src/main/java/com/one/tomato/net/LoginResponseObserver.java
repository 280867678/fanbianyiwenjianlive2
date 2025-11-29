package com.one.tomato.net;

/* loaded from: classes.dex */
public interface LoginResponseObserver {
    void onLoginCancel();

    void onLoginFail();

    void onLoginSuccess();
}
