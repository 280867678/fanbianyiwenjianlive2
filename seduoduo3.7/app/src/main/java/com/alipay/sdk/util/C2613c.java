package com.alipay.sdk.util;

import com.alipay.sdk.interior.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.alipay.sdk.util.c */
/* loaded from: classes.dex */
public class C2613c {

    /* renamed from: a */
    public static Log.ISdkLogCallback f8939a;

    /* renamed from: a */
    public static void m35469a(String str) {
        try {
            Log.ISdkLogCallback iSdkLogCallback = f8939a;
            if (iSdkLogCallback != null) {
                iSdkLogCallback.m35568a(String.format("[AlipaySDK] %s %s", new SimpleDateFormat("hh:mm:ss.SSS", Locale.getDefault()).format(new Date()), str));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static void m35465b(String str, String str2) {
        m35469a(m35461e(str, str2));
    }

    /* renamed from: c */
    public static void m35463c(String str, String str2) {
        m35469a(m35461e(str, str2));
    }

    /* renamed from: d */
    public static void m35462d(String str, String str2) {
        m35469a(m35461e(str, str2));
    }

    /* renamed from: e */
    public static String m35461e(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return String.format("[%s][%s]", str, str2);
    }

    /* renamed from: b */
    public static String m35464b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* renamed from: a */
    public static void m35468a(String str, String str2) {
        m35469a(m35461e(str, str2));
    }

    /* renamed from: a */
    public static void m35467a(String str, String str2, Throwable th) {
        String e = m35461e(str, str2);
        m35469a(e + " " + m35464b(th));
    }

    /* renamed from: a */
    public static void m35466a(Throwable th) {
        if (th != null) {
            try {
                m35469a(m35464b(th));
            } catch (Throwable unused) {
            }
        }
    }
}
