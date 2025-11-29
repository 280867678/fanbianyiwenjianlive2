package com.google.firebase.crashlytics.internal;

import android.util.Log;

/* loaded from: classes2.dex */
public class Logger {

    /* renamed from: a */
    public static final Logger f26823a = new Logger("FirebaseCrashlytics");

    /* renamed from: b */
    public final String f26824b;

    /* renamed from: c */
    public int f26825c = 4;

    public Logger(String str) {
        this.f26824b = str;
    }

    /* renamed from: a */
    public static Logger m16548a() {
        return f26823a;
    }

    /* renamed from: b */
    public void m16543b(String str, Throwable th) {
        if (m16547a(6)) {
            Log.e(this.f26824b, str, th);
        }
    }

    /* renamed from: c */
    public void m16541c(String str, Throwable th) {
        if (m16547a(4)) {
            Log.i(this.f26824b, str, th);
        }
    }

    /* renamed from: d */
    public void m16539d(String str, Throwable th) {
        if (m16547a(5)) {
            Log.w(this.f26824b, str, th);
        }
    }

    /* renamed from: a */
    public final boolean m16547a(int i) {
        return this.f26825c <= i || Log.isLoggable(this.f26824b, i);
    }

    /* renamed from: a */
    public void m16545a(String str, Throwable th) {
        if (m16547a(3)) {
            Log.d(this.f26824b, str, th);
        }
    }

    /* renamed from: b */
    public void m16544b(String str) {
        m16543b(str, null);
    }

    /* renamed from: c */
    public void m16542c(String str) {
        m16541c(str, null);
    }

    /* renamed from: d */
    public void m16540d(String str) {
        m16539d(str, null);
    }

    /* renamed from: a */
    public void m16546a(String str) {
        m16545a(str, null);
    }
}
