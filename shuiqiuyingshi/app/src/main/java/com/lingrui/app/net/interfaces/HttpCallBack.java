package com.lingrui.app.net.interfaces;

/* loaded from: classes6.dex */
public interface HttpCallBack {
    void fielOnFile(Throwable th, int i);

    void fielSuccess(String str, int i);

    void onProgress(long j, int i, long j2, String str);
}
