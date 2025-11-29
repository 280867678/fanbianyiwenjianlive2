package com.alipay.sdk.util;

import com.alipay.sdk.p117d.C1669a;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.alipay.sdk.util.e */
/* loaded from: classes.dex */
public class C1699e {

    /* renamed from: a */
    private static C1669a.AbstractC1670a f11520a = null;

    /* renamed from: b */
    private static final String f11521b = "alipaysdk";

    /* renamed from: a */
    public static void m32537a(C1669a.AbstractC1670a aVar) {
        f11520a = aVar;
    }

    /* renamed from: a */
    private static void m32536a(String str) {
        try {
            C1669a.AbstractC1670a aVar = f11520a;
            if (aVar != null) {
                aVar.m32670a(String.format("[AlipaySDK] %s %s", new SimpleDateFormat("hh:mm:ss.SSS", Locale.getDefault()).format(new Date()), str));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m32535a(String str, String str2) {
        m32536a(m32528e(str, str2));
    }

    /* renamed from: b */
    public static void m32532b(String str, String str2) {
        m32536a(m32528e(str, str2));
    }

    /* renamed from: c */
    public static void m32530c(String str, String str2) {
        m32536a(m32528e(str, str2));
    }

    /* renamed from: d */
    public static void m32529d(String str, String str2) {
        m32536a(m32528e(str, str2));
    }

    /* renamed from: a */
    public static void m32534a(String str, String str2, Throwable th) {
        String e = m32528e(str, str2);
        m32536a(e + " " + m32531b(th));
    }

    /* renamed from: a */
    public static void m32533a(Throwable th) {
        if (th != null) {
            try {
                m32536a(m32531b(th));
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: e */
    private static String m32528e(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return String.format("[%s][%s]", str, str2);
    }

    /* renamed from: b */
    private static String m32531b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
