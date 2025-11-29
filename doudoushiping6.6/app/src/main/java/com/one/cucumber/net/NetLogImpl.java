package com.one.cucumber.net;

import android.util.Log;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParser;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;

/* loaded from: classes4.dex */
public class NetLogImpl implements NetLog {
    private static final int DEBUG = 2;
    private static final int ERROR = 5;
    private static final int INFO = 3;
    private static final String TAG = "NetLog";
    private static final int VERBOSE = 1;
    private static final int WARN = 4;
    private static boolean isOpen;
    private long currentTime = System.currentTimeMillis();

    @Override // com.one.cucumber.net.NetLog
    /* renamed from: v */
    public void mo40650v(Object... objArr) {
        log(1, null, handleInfo(objArr));
    }

    @Override // com.one.cucumber.net.NetLog
    /* renamed from: d */
    public void mo40653d(Object... objArr) {
        log(2, null, handleInfo(objArr));
    }

    @Override // com.one.cucumber.net.NetLog
    /* renamed from: i */
    public void mo40651i(Object... objArr) {
        log(3, null, handleInfo(objArr));
    }

    @Override // com.one.cucumber.net.NetLog
    /* renamed from: w */
    public void mo40649w(Object... objArr) {
        log(4, null, handleInfo(objArr));
    }

    @Override // com.one.cucumber.net.NetLog
    /* renamed from: e */
    public void mo40652e(Object... objArr) {
        log(5, null, handleInfo(objArr));
    }

    @Override // com.one.cucumber.net.NetLog
    public void json(String str) {
        String str2 = ("--------------------------- JSON ↓ ----------------------\n" + formatJson(str)) + "\n--------------------------- JSON ↑ ----------------------\n";
        while (str2.length() > 1995) {
            mo40651i(str2.substring(0, 1995));
            str2 = str2.substring(1995);
        }
        mo40651i(str2);
    }

    private String formatJson(String str) {
        try {
            return new GsonBuilder().setPrettyPrinting().create().toJson(new JsonParser().parse(str));
        } catch (Exception e) {
            return "json格式有误：" + e.getMessage();
        }
    }

    public static String getStackTraceString(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            if (th2 instanceof UnknownHostException) {
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    private String handleInfo(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return "空数据";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.currentTime);
        sb.append("\n ");
        for (Object obj : objArr) {
            if (obj instanceof Throwable) {
                Throwable th = (Throwable) obj;
                sb.append(th.getMessage());
                sb.append("\n");
                sb.append(getStackTraceString(th));
                sb.append("\n");
            } else {
                sb.append(obj);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    private static void log(int i, String str, Object obj) {
        if (isOpen) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String fileName = stackTrace[4].getFileName();
            String methodName = stackTrace[4].getMethodName();
            int lineNumber = stackTrace[4].getLineNumber();
            if (str == null) {
                str = fileName + C16737c.f52603s + TAG;
            }
            String str2 = methodName.substring(0, 1).toUpperCase() + methodName.substring(1);
            StringBuilder sb = new StringBuilder();
            String obj2 = obj == null ? "Log with null Object" : obj.toString();
            if (obj2 != null) {
                sb.append("(");
                sb.append(fileName);
                sb.append(C16737c.f52579I);
                sb.append(lineNumber);
                sb.append(")  #");
                sb.append(str2);
                sb.append("\n");
                sb.append(obj2);
            }
            String sb2 = sb.toString();
            if (i == 1) {
                Log.v(str, sb2);
            } else if (i == 2) {
                Log.d(str, sb2);
            } else if (i == 3) {
                Log.i(str, sb2);
            } else if (i == 4) {
                Log.w(str, sb2);
            } else if (i == 5) {
                Log.e(str, sb2);
            }
        }
    }
}
