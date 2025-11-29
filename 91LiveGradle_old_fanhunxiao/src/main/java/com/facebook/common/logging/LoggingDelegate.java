package com.facebook.common.logging;

public interface LoggingDelegate {
    /* renamed from: d */
    void mo23928d(String str, String str2);

    /* renamed from: d */
    void mo23929d(String str, String str2, Throwable th);

    /* renamed from: e */
    void mo23930e(String str, String str2);

    /* renamed from: e */
    void mo23931e(String str, String str2, Throwable th);

    boolean isLoggable(int i);

    /* renamed from: v */
    void mo23933v(String str, String str2);

    /* renamed from: w */
    void mo23934w(String str, String str2);

    /* renamed from: w */
    void mo23935w(String str, String str2, Throwable th);

    void wtf(String str, String str2);

    void wtf(String str, String str2, Throwable th);
}
