package com.lingrui.app.net.interfaces;

/* loaded from: classes6.dex */
public interface RequestDataListen {
    void error(Throwable th);

    void errorMessage(String str);

    void onSuccess(String str, int i);
}
