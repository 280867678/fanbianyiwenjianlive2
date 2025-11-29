package com.umeng.commonsdk.debug;

import android.util.Log;

/* loaded from: classes2.dex */
public class UMRTLog {
    /* renamed from: a */
    public static boolean m7108a() {
        return "1".equals(m7105b("debug.umeng.rtlog", "0"));
    }

    /* renamed from: b */
    public static String m7105b(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* renamed from: c */
    public static void m7104c(String str, String str2) {
        if (m7108a()) {
            Log.i(str, m7106a(str2, false));
        }
    }

    /* renamed from: a */
    public static void m7107a(String str, String str2) {
        if (m7108a()) {
            Log.e(str, m7106a(str2, false));
        }
    }

    /* renamed from: a */
    public static String m7106a(String str, boolean z) {
        if (!z) {
            return str;
        }
        StringBuffer stringBuffer = null;
        try {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length >= 3) {
                String fileName = stackTrace[2].getFileName();
                String methodName = stackTrace[2].getMethodName();
                int lineNumber = stackTrace[2].getLineNumber();
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("<");
                stringBuffer2.append(fileName);
                stringBuffer2.append(":");
                stringBuffer2.append(methodName);
                stringBuffer2.append(":");
                stringBuffer2.append(lineNumber);
                stringBuffer2.append("> ");
                stringBuffer2.append(str);
                stringBuffer = stringBuffer2;
            }
            return stringBuffer.toString();
        } catch (Throwable unused) {
            return str;
        }
    }
}
