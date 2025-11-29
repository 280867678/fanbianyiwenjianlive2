package com.alipay.sdk.util;

import com.alipay.sdk.p082d.C2757a;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.alipay.sdk.util.e */
/* loaded from: classes2.dex */
public class C2788e {

    /* renamed from: a */
    private static C2757a.AbstractC2758a f5746a = null;

    /* renamed from: b */
    private static final String f5747b = "alipaysdk";

    /* renamed from: a */
    public static void m66581a(C2757a.AbstractC2758a aVar) {
        f5746a = aVar;
    }

    /* renamed from: a */
    private static void m66580a(String str) {
        try {
            C2757a.AbstractC2758a aVar = f5746a;
            if (aVar != null) {
                aVar.m66718a(String.format("[AlipaySDK] %s %s", new SimpleDateFormat("hh:mm:ss.SSS", Locale.getDefault()).format(new Date()), str));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m66579a(String str, String str2) {
        m66580a(m66572e(str, str2));
    }

    /* renamed from: b */
    public static void m66576b(String str, String str2) {
        m66580a(m66572e(str, str2));
    }

    /* renamed from: c */
    public static void m66574c(String str, String str2) {
        m66580a(m66572e(str, str2));
    }

    /* renamed from: d */
    public static void m66573d(String str, String str2) {
        m66580a(m66572e(str, str2));
    }

    /* renamed from: a */
    public static void m66578a(String str, String str2, Throwable th) {
        String e = m66572e(str, str2);
        m66580a(e + ConstantUtils.PLACEHOLDER_STR_ONE + m66575b(th));
    }

    /* renamed from: a */
    public static void m66577a(Throwable th) {
        if (th != null) {
            try {
                m66580a(m66575b(th));
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: e */
    private static String m66572e(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return String.format("[%s][%s]", str, str2);
    }

    /* renamed from: b */
    private static String m66575b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
