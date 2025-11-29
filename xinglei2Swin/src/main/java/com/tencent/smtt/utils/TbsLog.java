package com.tencent.smtt.utils;

import android.content.Context;
import android.util.Log;
import android.widget.TextView;
import java.io.File;
import java.util.LinkedList;
import java.util.List;

public class TbsLog {
    public static final int TBSLOG_CODE_SDK_BASE = 1000;
    public static final int TBSLOG_CODE_SDK_CONFLICT_X5CORE = 993;
    public static final int TBSLOG_CODE_SDK_INIT = 999;
    public static final int TBSLOG_CODE_SDK_INVOKE_ERROR = 997;
    public static final int TBSLOG_CODE_SDK_LOAD_ERROR = 998;
    public static final int TBSLOG_CODE_SDK_NO_SHARE_X5CORE = 994;
    public static final int TBSLOG_CODE_SDK_SELF_MODE = 996;
    public static final int TBSLOG_CODE_SDK_THIRD_MODE = 995;
    public static final int TBSLOG_CODE_SDK_UNAVAIL_X5CORE = 992;
    public static final String X5LOGTAG = "x5logtag";
    private static boolean a = false;
    private static boolean b = true;
    private static TbsLogClient c;
    public static int sLogMaxCount = 10;
    public static List<String> sTbsLogList = new LinkedList();

    public static void addLog(int r1, java.lang.String r2, java.lang.Object... r3) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.utils.TbsLog.addLog(int, java.lang.String, java.lang.Object[]):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = sTbsLogList;
        monitor-enter(r0);
        r1 = sTbsLogList;
        r1 = r1.size();
        r2 = sLogMaxCount;
        r3 = 0;
        if (r1 <= r2) goto L_0x002a;
        r1 = sTbsLogList;
        r1 = r1.size();
        r2 = sLogMaxCount;
        r1 = r1 - r2;
        r2 = r1 + -1;
        if (r1 <= 0) goto L_0x002a;
        r1 = sTbsLogList;
        r1 = r1.size();
        if (r1 <= 0) goto L_0x002a;
        r1 = sTbsLogList;
        r1.remove(r3);
        r1 = r2;
        goto L_0x0017;
        r1 = 0;
        if (r7 == 0) goto L_0x0033;
        r1 = java.lang.String.format(r7, r8);
        goto L_0x0033;
        if (r1 != 0) goto L_0x0037;
        r1 = "";
        r7 = "[%d][%d][%c][%d]%s";
        r8 = 5;
        r8 = new java.lang.Object[r8];
        r4 = java.lang.System.currentTimeMillis();
        r2 = java.lang.Long.valueOf(r4);
        r8[r3] = r2;
        r2 = 1;
        r3 = java.lang.Integer.valueOf(r2);
        r8[r2] = r3;
        r2 = 2;
        r3 = 48;
        r3 = java.lang.Character.valueOf(r3);
        r8[r2] = r3;
        r2 = 3;
        r6 = java.lang.Integer.valueOf(r6);
        r8[r2] = r6;
        r6 = 4;
        r8[r6] = r1;
        r6 = java.lang.String.format(r7, r8);
        r7 = sTbsLogList;
        r7.add(r6);
        goto L_0x0070;
        r6 = move-exception;
        goto L_0x0072;
    L_0x006c:
        r6 = move-exception;
        r6.printStackTrace();
        monitor-exit(r0);
        return;
        monitor-exit(r0);
        goto L_0x0075;
        throw r6;
        goto L_0x0074;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.TbsLog.addLog(int, java.lang.String, java.lang.Object[]):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void app_extra(java.lang.String r7, android.content.Context r8) {
        /*
        r8 = r8.getApplicationContext();	 Catch:{ all -> 0x007e }
        r0 = "com.tencent.tbs";
        r1 = "com.tencent.mtt";
        r2 = "com.tencent.mm";
        r3 = "com.tencent.mobileqq";
        r4 = "com.tencent.mtt.sdk.test";
        r5 = "com.qzone";
        r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5};	 Catch:{ all -> 0x007e }
        r1 = "DEMO";
        r2 = "QB";
        r3 = "WX";
        r4 = "QQ";
        r5 = "TEST";
        r6 = "QZ";
        r1 = new java.lang.String[]{r1, r2, r3, r4, r5, r6};	 Catch:{ all -> 0x007e }
        r2 = 0;
    L_0x0025:
        r3 = r0.length;	 Catch:{ all -> 0x007e }
        r4 = "app_extra pid:";
        if (r2 >= r3) goto L_0x005f;
    L_0x002a:
        r3 = r8.getPackageName();	 Catch:{ all -> 0x007e }
        r5 = r0[r2];	 Catch:{ all -> 0x007e }
        r3 = r3.contains(r5);	 Catch:{ all -> 0x007e }
        if (r3 == 0) goto L_0x005c;
    L_0x0036:
        r8 = new java.lang.StringBuilder;	 Catch:{ all -> 0x007e }
        r8.<init>();	 Catch:{ all -> 0x007e }
        r8.append(r4);	 Catch:{ all -> 0x007e }
        r3 = android.os.Process.myPid();	 Catch:{ all -> 0x007e }
        r8.append(r3);	 Catch:{ all -> 0x007e }
        r3 = "; APP_TAG:";
        r8.append(r3);	 Catch:{ all -> 0x007e }
        r1 = r1[r2];	 Catch:{ all -> 0x007e }
        r8.append(r1);	 Catch:{ all -> 0x007e }
        r1 = "!";
        r8.append(r1);	 Catch:{ all -> 0x007e }
        r8 = r8.toString();	 Catch:{ all -> 0x007e }
        i(r7, r8);	 Catch:{ all -> 0x007e }
        goto L_0x005f;
    L_0x005c:
        r2 = r2 + 1;
        goto L_0x0025;
    L_0x005f:
        r8 = r0.length;	 Catch:{ all -> 0x007e }
        if (r2 != r8) goto L_0x0097;
    L_0x0062:
        r8 = new java.lang.StringBuilder;	 Catch:{ all -> 0x007e }
        r8.<init>();	 Catch:{ all -> 0x007e }
        r8.append(r4);	 Catch:{ all -> 0x007e }
        r0 = android.os.Process.myPid();	 Catch:{ all -> 0x007e }
        r8.append(r0);	 Catch:{ all -> 0x007e }
        r0 = "; APP_TAG:OTHER!";
        r8.append(r0);	 Catch:{ all -> 0x007e }
        r8 = r8.toString();	 Catch:{ all -> 0x007e }
        i(r7, r8);	 Catch:{ all -> 0x007e }
        goto L_0x0097;
    L_0x007e:
        r8 = move-exception;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "app_extra exception:";
        r0.append(r1);
        r8 = android.util.Log.getStackTraceString(r8);
        r0.append(r8);
        r8 = r0.toString();
        w(r7, r8);
    L_0x0097:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.TbsLog.app_extra(java.lang.String, android.content.Context):void");
    }

    public static void d(String str, String str2) {
        TbsLogClient tbsLogClient = c;
        if (tbsLogClient != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("TBS:");
            stringBuilder.append(str2);
            tbsLogClient.d(str, stringBuilder.toString());
        }
    }

    public static void d(String str, String str2, boolean z) {
        d(str, str2);
        TbsLogClient tbsLogClient = c;
        if (tbsLogClient != null && a && z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(": ");
            stringBuilder.append(str2);
            tbsLogClient.showLog(stringBuilder.toString());
        }
    }

    public static void e(String str, String str2) {
        TbsLogClient tbsLogClient = c;
        if (tbsLogClient != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("TBS:");
            stringBuilder.append(str2);
            tbsLogClient.e(str, stringBuilder.toString());
            tbsLogClient = c;
            stringBuilder = new StringBuilder();
            stringBuilder.append("(E)-");
            stringBuilder.append(str);
            stringBuilder.append("-TBS:");
            stringBuilder.append(str2);
            tbsLogClient.writeLog(stringBuilder.toString());
        }
    }

    public static void e(String str, String str2, boolean z) {
        e(str, str2);
        TbsLogClient tbsLogClient = c;
        if (tbsLogClient != null && a && z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(": ");
            stringBuilder.append(str2);
            tbsLogClient.showLog(stringBuilder.toString());
        }
    }

    public static String getTbsLogFilePath() {
        File file = TbsLogClient.c;
        return file != null ? file.getAbsolutePath() : null;
    }

    public static void i(String str, String str2) {
        TbsLogClient tbsLogClient = c;
        if (tbsLogClient != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("TBS:");
            stringBuilder.append(str2);
            tbsLogClient.i(str, stringBuilder.toString());
            tbsLogClient = c;
            stringBuilder = new StringBuilder();
            stringBuilder.append("(I)-");
            stringBuilder.append(str);
            stringBuilder.append("-TBS:");
            stringBuilder.append(str2);
            tbsLogClient.writeLog(stringBuilder.toString());
        }
    }

    public static void i(String str, String str2, boolean z) {
        i(str, str2);
        TbsLogClient tbsLogClient = c;
        if (tbsLogClient != null && a && z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(": ");
            stringBuilder.append(str2);
            tbsLogClient.showLog(stringBuilder.toString());
        }
    }

    public static void i(Throwable th) {
        i("handle_throwable", Log.getStackTraceString(th));
    }

    public static synchronized void initIfNeed(Context context) {
        synchronized (TbsLog.class) {
            if (c == null) {
                setTbsLogClient(new TbsLogClient(context));
            }
        }
    }

    public static void setLogView(TextView textView) {
        if (textView != null) {
            TbsLogClient tbsLogClient = c;
            if (tbsLogClient != null) {
                tbsLogClient.setLogView(textView);
            }
        }
    }

    public static boolean setTbsLogClient(TbsLogClient tbsLogClient) {
        if (tbsLogClient == null) {
            return false;
        }
        c = tbsLogClient;
        TbsLogClient.setWriteLogJIT(b);
        return true;
    }

    public static void setWriteLogJIT(boolean z) {
        b = z;
        if (c != null) {
            TbsLogClient.setWriteLogJIT(z);
        }
    }

    public static void v(String str, String str2) {
        TbsLogClient tbsLogClient = c;
        if (tbsLogClient != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("TBS:");
            stringBuilder.append(str2);
            tbsLogClient.v(str, stringBuilder.toString());
        }
    }

    public static void v(String str, String str2, boolean z) {
        v(str, str2);
        TbsLogClient tbsLogClient = c;
        if (tbsLogClient != null && a && z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(": ");
            stringBuilder.append(str2);
            tbsLogClient.showLog(stringBuilder.toString());
        }
    }

    public static void w(String str, String str2) {
        TbsLogClient tbsLogClient = c;
        if (tbsLogClient != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("TBS:");
            stringBuilder.append(str2);
            tbsLogClient.w(str, stringBuilder.toString());
            tbsLogClient = c;
            stringBuilder = new StringBuilder();
            stringBuilder.append("(W)-");
            stringBuilder.append(str);
            stringBuilder.append("-TBS:");
            stringBuilder.append(str2);
            tbsLogClient.writeLog(stringBuilder.toString());
        }
    }

    public static void w(String str, String str2, boolean z) {
        w(str, str2);
        TbsLogClient tbsLogClient = c;
        if (tbsLogClient != null && a && z) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(": ");
            stringBuilder.append(str2);
            tbsLogClient.showLog(stringBuilder.toString());
        }
    }

    public static synchronized void writeLogToDisk() {
        synchronized (TbsLog.class) {
            if (c != null) {
                c.writeLogToDisk();
            }
        }
    }
}
