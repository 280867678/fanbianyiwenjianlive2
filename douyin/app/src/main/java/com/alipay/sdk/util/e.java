package com.alipay.sdk.util;

import c.a.b.f.a;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static a.AbstractC0090a f3183a = null;

    /* renamed from: b  reason: collision with root package name */
    private static final String f3184b = "alipaysdk";

    public static void a(a.AbstractC0090a aVar) {
        f3183a = aVar;
    }

    public static void b(String str, String str2) {
        a(e(str, str2));
    }

    public static void c(String str, String str2) {
        a(e(str, str2));
    }

    public static void d(String str, String str2) {
        a(e(str, str2));
    }

    private static String e(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return String.format("[%s][%s]", str, str2);
    }

    private static void a(String str) {
        try {
            a.AbstractC0090a aVar = f3183a;
            if (aVar != null) {
                aVar.a(String.format("[AlipaySDK] %s %s", new SimpleDateFormat("hh:mm:ss.SSS", Locale.getDefault()).format(new Date()), str));
            }
        } catch (Throwable unused) {
        }
    }

    private static String b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static void a(String str, String str2) {
        a(e(str, str2));
    }

    public static void a(String str, String str2, Throwable th) {
        String e = e(str, str2);
        a(e + " " + b(th));
    }

    public static void a(Throwable th) {
        if (th != null) {
            try {
                a(b(th));
            } catch (Throwable unused) {
            }
        }
    }
}
