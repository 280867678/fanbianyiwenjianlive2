package com.alipay.sdk.util;

import com.alipay.sdk.interior.Log$ISdkLogCallback;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.alipay.sdk.util.c */
public class C0986c {

    /* renamed from: a */
    private static Log$ISdkLogCallback f1048a;

    /* renamed from: a */
    private static void m1314a(String str) {
        try {
            Log$ISdkLogCallback log$ISdkLogCallback = f1048a;
            if (log$ISdkLogCallback != null) {
                log$ISdkLogCallback.onLogLine(String.format("[AlipaySDK] %s %s", new SimpleDateFormat("hh:mm:ss.SSS", Locale.getDefault()).format(new Date()), str));
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public static void m1315a(String str, String str2) {
        m1314a(m1322e(str, str2));
    }

    /* renamed from: b */
    public static void m1319b(String str, String str2) {
        m1314a(m1322e(str, str2));
    }

    /* renamed from: c */
    public static void m1320c(String str, String str2) {
        m1314a(m1322e(str, str2));
    }

    /* renamed from: d */
    public static void m1321d(String str, String str2) {
        m1314a(m1322e(str, str2));
    }

    /* renamed from: a */
    public static void m1316a(String str, String str2, Throwable th) {
        String e = m1322e(str, str2);
        m1314a(e + ConstantUtils.PLACEHOLDER_STR_ONE + m1318b(th));
    }

    /* renamed from: a */
    public static void m1317a(Throwable th) {
        if (th != null) {
            try {
                m1314a(m1318b(th));
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: e */
    private static String m1322e(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return String.format("[%s][%s]", str, str2);
    }

    /* renamed from: b */
    private static String m1318b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
