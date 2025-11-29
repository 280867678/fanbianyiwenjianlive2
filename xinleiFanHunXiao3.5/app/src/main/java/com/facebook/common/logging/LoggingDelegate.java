package com.facebook.common.logging;

/* loaded from: classes7.dex */
public interface LoggingDelegate {
    /* renamed from: d */
    void mo1588d(String str, String str2);

    /* renamed from: d */
    void mo1587d(String str, String str2, Throwable th);

    /* renamed from: e */
    void mo1586e(String str, String str2);

    /* renamed from: e */
    void mo1585e(String str, String str2, Throwable th);

    int getMinimumLoggingLevel();

    /* renamed from: i */
    void mo1584i(String str, String str2);

    /* renamed from: i */
    void mo1583i(String str, String str2, Throwable th);

    boolean isLoggable(int i);

    void log(int i, String str, String str2);

    void setMinimumLoggingLevel(int i);

    /* renamed from: v */
    void mo1582v(String str, String str2);

    /* renamed from: v */
    void mo1581v(String str, String str2, Throwable th);

    /* renamed from: w */
    void mo1580w(String str, String str2);

    /* renamed from: w */
    void mo1579w(String str, String str2, Throwable th);

    void wtf(String str, String str2);

    void wtf(String str, String str2, Throwable th);
}
