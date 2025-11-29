package com.alipay.sdk.util;

import com.alipay.sdk.p110d.C1457a;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.alipay.sdk.util.e */
/* loaded from: classes.dex */
public class C1487e {

    /* renamed from: a */
    private static C1457a.AbstractC1458a f9990a = null;

    /* renamed from: b */
    private static final String f9991b = "alipaysdk";

    /* renamed from: a */
    public static void m28693a(C1457a.AbstractC1458a aVar) {
        f9990a = aVar;
    }

    /* renamed from: a */
    private static void m28692a(String str) {
        try {
            C1457a.AbstractC1458a aVar = f9990a;
            if (aVar != null) {
                aVar.m28826a(String.format("[AlipaySDK] %s %s", new SimpleDateFormat("hh:mm:ss.SSS", Locale.getDefault()).format(new Date()), str));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m28691a(String str, String str2) {
        m28692a(m28684e(str, str2));
    }

    /* renamed from: b */
    public static void m28688b(String str, String str2) {
        m28692a(m28684e(str, str2));
    }

    /* renamed from: c */
    public static void m28686c(String str, String str2) {
        m28692a(m28684e(str, str2));
    }

    /* renamed from: d */
    public static void m28685d(String str, String str2) {
        m28692a(m28684e(str, str2));
    }

    /* renamed from: a */
    public static void m28690a(String str, String str2, Throwable th) {
        String e = m28684e(str, str2);
        m28692a(e + " " + m28687b(th));
    }

    /* renamed from: a */
    public static void m28689a(Throwable th) {
        if (th != null) {
            try {
                m28692a(m28687b(th));
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: e */
    private static String m28684e(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return String.format("[%s][%s]", str, str2);
    }

    /* renamed from: b */
    private static String m28687b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
