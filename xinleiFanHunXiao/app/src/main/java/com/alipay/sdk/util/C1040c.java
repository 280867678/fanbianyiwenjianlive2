package com.alipay.sdk.util;

import com.alipay.sdk.interior.Log;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.alipay.sdk.util.c */
/* loaded from: classes.dex */
public class C1040c {

    /* renamed from: a */
    private static Log.ISdkLogCallback f613a = null;

    /* renamed from: b */
    private static final String f614b = "alipaysdk";

    /* renamed from: a */
    public static void m2162a(Log.ISdkLogCallback iSdkLogCallback) {
        f613a = iSdkLogCallback;
    }

    /* renamed from: a */
    private static void m2161a(String str) {
        try {
            Log.ISdkLogCallback iSdkLogCallback = f613a;
            if (iSdkLogCallback != null) {
                iSdkLogCallback.onLogLine(String.format("[AlipaySDK] %s %s", new SimpleDateFormat("hh:mm:ss.SSS", Locale.getDefault()).format(new Date()), str));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m2160a(String str, String str2) {
        m2161a(m2153e(str, str2));
    }

    /* renamed from: b */
    public static void m2157b(String str, String str2) {
        m2161a(m2153e(str, str2));
    }

    /* renamed from: c */
    public static void m2155c(String str, String str2) {
        m2161a(m2153e(str, str2));
    }

    /* renamed from: d */
    public static void m2154d(String str, String str2) {
        m2161a(m2153e(str, str2));
    }

    /* renamed from: a */
    public static void m2159a(String str, String str2, Throwable th) {
        String e = m2153e(str, str2);
        m2161a(e + ConstantUtils.PLACEHOLDER_STR_ONE + m2156b(th));
    }

    /* renamed from: a */
    public static void m2158a(Throwable th) {
        if (th != null) {
            try {
                m2161a(m2156b(th));
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: e */
    private static String m2153e(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return String.format("[%s][%s]", str, str2);
    }

    /* renamed from: b */
    private static String m2156b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
