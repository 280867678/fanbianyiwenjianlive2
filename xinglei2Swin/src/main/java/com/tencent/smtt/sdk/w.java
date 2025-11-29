package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

class w {
    private static w a;
    private static FileLock e;
    private x b;
    private boolean c;
    private boolean d;

    private w() {
    }

    public static w a() {
        if (a == null) {
            synchronized (w.class) {
                if (a == null) {
                    a = new w();
                }
            }
        }
        return a;
    }

    public x a(boolean z) {
        return z ? this.b : c();
    }

    public synchronized void a(android.content.Context r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        monitor-enter(r10);
        r0 = "X5CoreEngine";	 Catch:{ all -> 0x01c5 }
        r1 = "init #1";	 Catch:{ all -> 0x01c5 }
        com.tencent.smtt.utils.TbsLog.i(r0, r1);	 Catch:{ all -> 0x01c5 }
        r0 = 1;	 Catch:{ all -> 0x01c5 }
        r1 = com.tencent.smtt.sdk.f.a(r0);	 Catch:{ all -> 0x01c5 }
        r2 = 0;	 Catch:{ all -> 0x01c5 }
        r1.a(r11, r2, r2);	 Catch:{ all -> 0x01c5 }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01c5 }
        r3.<init>();	 Catch:{ all -> 0x01c5 }
        r4 = r1.a();	 Catch:{ all -> 0x01c5 }
        r5 = r1.b();	 Catch:{ all -> 0x01c5 }
        r6 = 0;	 Catch:{ all -> 0x01c5 }
        if (r5 == 0) goto L_0x0076;	 Catch:{ all -> 0x01c5 }
    L_0x0021:
        if (r4 == 0) goto L_0x0076;	 Catch:{ all -> 0x01c5 }
    L_0x0023:
        r5 = r10.d;	 Catch:{ all -> 0x01c5 }
        if (r5 != 0) goto L_0x007d;	 Catch:{ all -> 0x01c5 }
    L_0x0027:
        r5 = new com.tencent.smtt.sdk.x;	 Catch:{ all -> 0x01c5 }
        r7 = r4.b();	 Catch:{ all -> 0x01c5 }
        r5.<init>(r7);	 Catch:{ all -> 0x01c5 }
        r10.b = r5;	 Catch:{ all -> 0x01c5 }
        r5 = r10.b;	 Catch:{ NoSuchMethodException -> 0x0060, all -> 0x0044 }
        r5 = r5.a();	 Catch:{ NoSuchMethodException -> 0x0060, all -> 0x0044 }
        r10.c = r5;	 Catch:{ NoSuchMethodException -> 0x0060, all -> 0x0044 }
        r5 = r10.c;	 Catch:{ NoSuchMethodException -> 0x0060, all -> 0x0044 }
        if (r5 != 0) goto L_0x0062;	 Catch:{ NoSuchMethodException -> 0x0060, all -> 0x0044 }
    L_0x003e:
        r5 = "can not use X5 by x5corewizard return false";	 Catch:{ NoSuchMethodException -> 0x0060, all -> 0x0044 }
        r3.append(r5);	 Catch:{ NoSuchMethodException -> 0x0060, all -> 0x0044 }
        goto L_0x0062;
    L_0x0044:
        r5 = move-exception;
        r10.c = r2;	 Catch:{ all -> 0x01c5 }
        r7 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01c5 }
        r7.<init>();	 Catch:{ all -> 0x01c5 }
        r8 = "can not use x5 by throwable ";	 Catch:{ all -> 0x01c5 }
        r7.append(r8);	 Catch:{ all -> 0x01c5 }
        r8 = android.util.Log.getStackTraceString(r5);	 Catch:{ all -> 0x01c5 }
        r7.append(r8);	 Catch:{ all -> 0x01c5 }
        r7 = r7.toString();	 Catch:{ all -> 0x01c5 }
        r3.append(r7);	 Catch:{ all -> 0x01c5 }
        goto L_0x0063;	 Catch:{ all -> 0x01c5 }
    L_0x0060:
        r10.c = r0;	 Catch:{ all -> 0x01c5 }
    L_0x0062:
        r5 = r6;	 Catch:{ all -> 0x01c5 }
    L_0x0063:
        r7 = r10.c;	 Catch:{ all -> 0x01c5 }
        if (r7 == 0) goto L_0x007e;	 Catch:{ all -> 0x01c5 }
    L_0x0067:
        r7 = com.tencent.smtt.sdk.CookieManager.getInstance();	 Catch:{ all -> 0x01c5 }
        r7.a(r11, r0, r0);	 Catch:{ all -> 0x01c5 }
        r7 = com.tencent.smtt.sdk.CookieManager.getInstance();	 Catch:{ all -> 0x01c5 }
        r7.a();	 Catch:{ all -> 0x01c5 }
        goto L_0x007e;	 Catch:{ all -> 0x01c5 }
    L_0x0076:
        r10.c = r2;	 Catch:{ all -> 0x01c5 }
        r5 = "can not use X5 by !tbs available";	 Catch:{ all -> 0x01c5 }
        r3.append(r5);	 Catch:{ all -> 0x01c5 }
    L_0x007d:
        r5 = r6;	 Catch:{ all -> 0x01c5 }
    L_0x007e:
        r7 = "X5CoreEngine";	 Catch:{ all -> 0x01c5 }
        r8 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01c5 }
        r8.<init>();	 Catch:{ all -> 0x01c5 }
        r9 = "init  mCanUseX5 is ";	 Catch:{ all -> 0x01c5 }
        r8.append(r9);	 Catch:{ all -> 0x01c5 }
        r9 = r10.c;	 Catch:{ all -> 0x01c5 }
        r8.append(r9);	 Catch:{ all -> 0x01c5 }
        r8 = r8.toString();	 Catch:{ all -> 0x01c5 }
        com.tencent.smtt.utils.TbsLog.i(r7, r8);	 Catch:{ all -> 0x01c5 }
        r7 = r10.c;	 Catch:{ all -> 0x01c5 }
        if (r7 != 0) goto L_0x01a2;	 Catch:{ all -> 0x01c5 }
    L_0x009a:
        r7 = "X5CoreEngine";	 Catch:{ all -> 0x01c5 }
        r8 = "mCanUseX5 is false --> report";	 Catch:{ all -> 0x01c5 }
        com.tencent.smtt.utils.TbsLog.e(r7, r8);	 Catch:{ all -> 0x01c5 }
        r7 = r1.b();	 Catch:{ all -> 0x01c5 }
        if (r7 == 0) goto L_0x015f;
    L_0x00a7:
        if (r4 == 0) goto L_0x015f;
    L_0x00a9:
        if (r5 != 0) goto L_0x015f;
    L_0x00ab:
        r1 = r4.b();	 Catch:{ all -> 0x0109 }
        if (r1 == 0) goto L_0x00bd;	 Catch:{ all -> 0x0109 }
    L_0x00b1:
        r4 = "com.tencent.tbs.tbsshell.TBSShell";	 Catch:{ all -> 0x0109 }
        r5 = "getLoadFailureDetails";	 Catch:{ all -> 0x0109 }
        r6 = new java.lang.Class[r2];	 Catch:{ all -> 0x0109 }
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x0109 }
        r6 = r1.invokeStaticMethod(r4, r5, r6, r2);	 Catch:{ all -> 0x0109 }
    L_0x00bd:
        r1 = r6 instanceof java.lang.Throwable;	 Catch:{ all -> 0x0109 }
        if (r1 == 0) goto L_0x00f0;	 Catch:{ all -> 0x0109 }
    L_0x00c1:
        r1 = r6;	 Catch:{ all -> 0x0109 }
        r1 = (java.lang.Throwable) r1;	 Catch:{ all -> 0x0109 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0109 }
        r2.<init>();	 Catch:{ all -> 0x0109 }
        r4 = "#";	 Catch:{ all -> 0x0109 }
        r2.append(r4);	 Catch:{ all -> 0x0109 }
        r4 = r1.getMessage();	 Catch:{ all -> 0x0109 }
        r2.append(r4);	 Catch:{ all -> 0x0109 }
        r4 = "; cause: ";	 Catch:{ all -> 0x0109 }
        r2.append(r4);	 Catch:{ all -> 0x0109 }
        r4 = r1.getCause();	 Catch:{ all -> 0x0109 }
        r2.append(r4);	 Catch:{ all -> 0x0109 }
        r4 = "; th: ";	 Catch:{ all -> 0x0109 }
        r2.append(r4);	 Catch:{ all -> 0x0109 }
        r2.append(r1);	 Catch:{ all -> 0x0109 }
        r1 = r2.toString();	 Catch:{ all -> 0x0109 }
        r3.append(r1);	 Catch:{ all -> 0x0109 }
    L_0x00f0:
        r1 = r6 instanceof java.lang.String;	 Catch:{ all -> 0x0109 }
        if (r1 == 0) goto L_0x010d;	 Catch:{ all -> 0x0109 }
    L_0x00f4:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0109 }
        r1.<init>();	 Catch:{ all -> 0x0109 }
        r2 = "failure detail:";	 Catch:{ all -> 0x0109 }
        r1.append(r2);	 Catch:{ all -> 0x0109 }
        r1.append(r6);	 Catch:{ all -> 0x0109 }
        r1 = r1.toString();	 Catch:{ all -> 0x0109 }
        r3.append(r1);	 Catch:{ all -> 0x0109 }
        goto L_0x010d;
    L_0x0109:
        r1 = move-exception;
        r1.printStackTrace();	 Catch:{ all -> 0x01c5 }
    L_0x010d:
        r1 = r3.toString();	 Catch:{ all -> 0x01c5 }
        r2 = "isPreloadX5Disabled:-10000";	 Catch:{ all -> 0x01c5 }
        r1 = r1.contains(r2);	 Catch:{ all -> 0x01c5 }
        if (r1 == 0) goto L_0x013e;	 Catch:{ all -> 0x01c5 }
    L_0x0119:
        r1 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();	 Catch:{ all -> 0x01c5 }
        r2 = 408; // 0x198 float:5.72E-43 double:2.016E-321;	 Catch:{ all -> 0x01c5 }
        r4 = new java.lang.Throwable;	 Catch:{ all -> 0x01c5 }
        r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01c5 }
        r5.<init>();	 Catch:{ all -> 0x01c5 }
        r6 = "X5CoreEngine::init, mCanUseX5=false, available true, details: ";	 Catch:{ all -> 0x01c5 }
        r5.append(r6);	 Catch:{ all -> 0x01c5 }
        r3 = r3.toString();	 Catch:{ all -> 0x01c5 }
        r5.append(r3);	 Catch:{ all -> 0x01c5 }
        r3 = r5.toString();	 Catch:{ all -> 0x01c5 }
        r4.<init>(r3);	 Catch:{ all -> 0x01c5 }
    L_0x0139:
        r1.a(r11, r2, r4);	 Catch:{ all -> 0x01c5 }
        goto L_0x01c1;	 Catch:{ all -> 0x01c5 }
    L_0x013e:
        r1 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();	 Catch:{ all -> 0x01c5 }
        r2 = 407; // 0x197 float:5.7E-43 double:2.01E-321;	 Catch:{ all -> 0x01c5 }
        r4 = new java.lang.Throwable;	 Catch:{ all -> 0x01c5 }
        r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01c5 }
        r5.<init>();	 Catch:{ all -> 0x01c5 }
        r6 = "X5CoreEngine::init, mCanUseX5=false, available true, details: ";	 Catch:{ all -> 0x01c5 }
        r5.append(r6);	 Catch:{ all -> 0x01c5 }
        r3 = r3.toString();	 Catch:{ all -> 0x01c5 }
        r5.append(r3);	 Catch:{ all -> 0x01c5 }
        r3 = r5.toString();	 Catch:{ all -> 0x01c5 }
        r4.<init>(r3);	 Catch:{ all -> 0x01c5 }
        goto L_0x0139;	 Catch:{ all -> 0x01c5 }
    L_0x015f:
        r1 = r1.b();	 Catch:{ all -> 0x01c5 }
        if (r1 == 0) goto L_0x0185;	 Catch:{ all -> 0x01c5 }
    L_0x0165:
        r1 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();	 Catch:{ all -> 0x01c5 }
        r2 = 409; // 0x199 float:5.73E-43 double:2.02E-321;	 Catch:{ all -> 0x01c5 }
        r3 = new java.lang.Throwable;	 Catch:{ all -> 0x01c5 }
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01c5 }
        r4.<init>();	 Catch:{ all -> 0x01c5 }
        r6 = "mCanUseX5=false, available true, reason: ";	 Catch:{ all -> 0x01c5 }
        r4.append(r6);	 Catch:{ all -> 0x01c5 }
        r4.append(r5);	 Catch:{ all -> 0x01c5 }
        r4 = r4.toString();	 Catch:{ all -> 0x01c5 }
        r3.<init>(r4);	 Catch:{ all -> 0x01c5 }
    L_0x0181:
        r1.a(r11, r2, r3);	 Catch:{ all -> 0x01c5 }
        goto L_0x01c1;	 Catch:{ all -> 0x01c5 }
    L_0x0185:
        r1 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();	 Catch:{ all -> 0x01c5 }
        r2 = 410; // 0x19a float:5.75E-43 double:2.026E-321;	 Catch:{ all -> 0x01c5 }
        r3 = new java.lang.Throwable;	 Catch:{ all -> 0x01c5 }
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01c5 }
        r4.<init>();	 Catch:{ all -> 0x01c5 }
        r6 = "mCanUseX5=false, available false, reason: ";	 Catch:{ all -> 0x01c5 }
        r4.append(r6);	 Catch:{ all -> 0x01c5 }
        r4.append(r5);	 Catch:{ all -> 0x01c5 }
        r4 = r4.toString();	 Catch:{ all -> 0x01c5 }
        r3.<init>(r4);	 Catch:{ all -> 0x01c5 }
        goto L_0x0181;	 Catch:{ all -> 0x01c5 }
    L_0x01a2:
        r1 = "X5CoreEngine";	 Catch:{ all -> 0x01c5 }
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x01c5 }
        r2.<init>();	 Catch:{ all -> 0x01c5 }
        r3 = "init  sTbsCoreLoadFileLock is ";	 Catch:{ all -> 0x01c5 }
        r2.append(r3);	 Catch:{ all -> 0x01c5 }
        r3 = e;	 Catch:{ all -> 0x01c5 }
        r2.append(r3);	 Catch:{ all -> 0x01c5 }
        r2 = r2.toString();	 Catch:{ all -> 0x01c5 }
        com.tencent.smtt.utils.TbsLog.i(r1, r2);	 Catch:{ all -> 0x01c5 }
        r1 = e;	 Catch:{ all -> 0x01c5 }
        if (r1 != 0) goto L_0x01c1;	 Catch:{ all -> 0x01c5 }
    L_0x01be:
        r10.b(r11);	 Catch:{ all -> 0x01c5 }
    L_0x01c1:
        r10.d = r0;	 Catch:{ all -> 0x01c5 }
        monitor-exit(r10);
        return;
    L_0x01c5:
        r11 = move-exception;
        monitor-exit(r10);
        goto L_0x01c9;
    L_0x01c8:
        throw r11;
    L_0x01c9:
        goto L_0x01c8;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.w.a(android.content.Context):void");
    }

    public FileLock b(Context context) {
        TbsLog.i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (w.class) {
            if (e == null) {
                String str;
                String str2;
                e = FileUtil.e(context);
                if (e == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("init -- sTbsCoreLoadFileLock succeeded: ");
                    stringBuilder.append(e);
                    str2 = stringBuilder.toString();
                }
                TbsLog.i(str, str2);
            }
        }
        return e;
    }

    public boolean b() {
        return QbSdk.a ? false : this.c;
    }

    public x c() {
        return QbSdk.a ? null : this.b;
    }

    boolean d() {
        return this.d;
    }
}
