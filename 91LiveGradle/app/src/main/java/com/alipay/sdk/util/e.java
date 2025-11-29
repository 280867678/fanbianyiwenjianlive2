package com.alipay.sdk.util;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.SystemClock;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.i;
import com.alipay.sdk.app.j;
import com.alipay.sdk.data.a;
import com.alipay.sdk.util.n;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class e {
    private Activity c;
    private volatile IAlixPay d;
    private boolean f;
    private a g;
    private final com.alipay.sdk.sys.a h;
    private final Object e = IAlixPay.class;
    private ServiceConnection i = new f(this);
    private String j = null;
    private IRemoteServiceCallback k = new h(this);

    /* loaded from: classes2.dex */
    public interface a {
        void a();

        void b();
    }

    public e(Activity activity, com.alipay.sdk.sys.a aVar, a aVar2) {
        this.c = activity;
        this.h = aVar;
        this.g = aVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005c A[Catch: all -> 0x0063, TryCatch #0 {all -> 0x0063, blocks: (B:3:0x0004, B:6:0x0016, B:7:0x0018, B:10:0x0025, B:12:0x002d, B:15:0x0034, B:18:0x003d, B:20:0x0041, B:23:0x004f, B:24:0x0054, B:25:0x0058, B:27:0x005c, B:28:0x005e), top: B:34:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String a(String str) {
        n.a a2;
        String str2 = "";
        PackageInfo packageInfo = null;
        try {
            List<a.C0009a> i = com.alipay.sdk.data.a.j().i();
            if (!com.alipay.sdk.data.a.j().f359a || i == null) {
                i = i.f349a;
            }
            a2 = n.a(this.h, this.c, i);
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(this.h, "biz", "CheckClientSignEx", th);
        }
        if (a2 == null || a2.a(this.h) || a2.a() || n.a(a2.f392a)) {
            return "failed";
        }
        if (a2.f392a != null && !"com.eg.android.AlipayGphone".equals(a2.f392a.packageName)) {
            str2 = a2.f392a.packageName;
            if (a2.f392a != null) {
                packageInfo = a2.f392a;
            }
            a(a2);
            return a(str, str2, packageInfo);
        }
        str2 = n.a();
        if (a2.f392a != null) {
        }
        a(a2);
        return a(str, str2, packageInfo);
    }

    private void a(n.a aVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (aVar != null && (packageInfo = aVar.f392a) != null) {
            String str = packageInfo.packageName;
            Intent intent = new Intent();
            intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
            try {
                this.c.startActivity(intent);
            } catch (Throwable th) {
                com.alipay.sdk.app.statistic.a.a(this.h, "biz", "StartLaunchAppTransEx", th);
            }
            Thread.sleep(200L);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:60:0x02af
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    private java.lang.String a(java.lang.String r20, java.lang.String r21, android.content.pm.PackageInfo r22) {
        /*
            Method dump skipped, instructions count: 775
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.e.a(java.lang.String, java.lang.String, android.content.pm.PackageInfo):java.lang.String");
    }

    private static boolean a(String str, Context context, com.alipay.sdk.sys.a aVar) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            com.alipay.sdk.app.statistic.a.a(aVar, "biz", "BSPDetectFail");
            return false;
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, "biz", "BSPDetectFail", th);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x022b, code lost:
        if (r13 != null) goto L_0x022d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x022d, code lost:
        r13.setRequestedOrientation(0);
        r12.f = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0291, code lost:
        if (r13 != null) goto L_0x022d;
     */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.alipay.android.app.IAlixPay, android.content.ServiceConnection, com.alipay.sdk.util.e$a, com.alipay.android.app.IRemoteServiceCallback] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String a(String str, String str2, com.alipay.sdk.sys.a aVar) {
        String str3;
        Activity activity;
        Activity activity2;
        Intent intent = new Intent();
        intent.setPackage(str2);
        intent.setAction(n.a(str2));
        String a2 = n.a(this.c, str2);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(elapsedRealtime);
        sb.append("|");
        sb.append(str != null ? str.length() : 0);
        com.alipay.sdk.app.statistic.a.b(aVar, "biz", "PgBindStarting", sb.toString());
        com.alipay.sdk.app.statistic.a.a(this.c, aVar, str, aVar.p);
        try {
            if (!com.alipay.sdk.data.a.j().h()) {
                ComponentName startService = this.c.getApplication().startService(intent);
                com.alipay.sdk.app.statistic.a.b(aVar, "biz", "stSrv", startService != null ? startService.getPackageName() : "null");
            } else {
                com.alipay.sdk.app.statistic.a.b(aVar, "biz", "stSrv", "skipped");
            }
            if (this.c.getApplicationContext().bindService(intent, this.i, 1)) {
                synchronized (this.e) {
                    if (this.d == null) {
                        try {
                            this.e.wait(com.alipay.sdk.data.a.j().a());
                        } catch (InterruptedException e) {
                            com.alipay.sdk.app.statistic.a.a(aVar, "biz", "BindWaitTimeoutEx", e);
                        }
                    }
                }
                try {
                } catch (Throwable th) {
                    try {
                        com.alipay.sdk.app.statistic.a.a(aVar, "biz", "ClientBindException", th);
                        str3 = j.c();
                        try {
                            this.d.unregisterCallback(this.k);
                        } catch (Throwable th2) {
                            c.a(th2);
                        }
                        try {
                            this.c.getApplicationContext().unbindService(this.i);
                        } catch (Throwable th3) {
                            c.a(th3);
                        }
                        com.alipay.sdk.app.statistic.a.b(aVar, "biz", "PgBindEnd", "" + SystemClock.elapsedRealtime());
                        com.alipay.sdk.app.statistic.a.a(this.c, aVar, str, aVar.p);
                        this.g = null;
                        this.k = null;
                        this.i = null;
                        this.d = null;
                        if (this.f) {
                            activity2 = this.c;
                        }
                    } finally {
                        try {
                            this.d.unregisterCallback(this.k);
                        } catch (Throwable th4) {
                            c.a(th4);
                        }
                        try {
                            this.c.getApplicationContext().unbindService(this.i);
                        } catch (Throwable th5) {
                            c.a(th5);
                        }
                        com.alipay.sdk.app.statistic.a.b(aVar, "biz", "PgBindEnd", "" + SystemClock.elapsedRealtime());
                        com.alipay.sdk.app.statistic.a.a(this.c, aVar, str, aVar.p);
                        this.g = null;
                        this.k = null;
                        this.i = null;
                        this.d = null;
                        if (this.f && (activity = this.c) != null) {
                            activity.setRequestedOrientation(0);
                            this.f = false;
                        }
                    }
                }
                if (this.d == null) {
                    String a3 = n.a(this.c, str2);
                    com.alipay.sdk.app.statistic.a.a(aVar, "biz", "ClientBindFailed", a2 + "|" + a3);
                    return "failed";
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                com.alipay.sdk.app.statistic.a.b(aVar, "biz", "PgBinded", "" + elapsedRealtime2);
                if (this.g != null) {
                    this.g.a();
                }
                if (this.c.getRequestedOrientation() == 0) {
                    this.c.setRequestedOrientation(1);
                    this.f = true;
                }
                int version = this.d.getVersion();
                this.d.registerCallback(this.k);
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                com.alipay.sdk.app.statistic.a.b(aVar, "biz", "PgBindPay", "" + elapsedRealtime3);
                if (version >= 2) {
                    HashMap<String, String> a4 = com.alipay.sdk.sys.a.a(aVar);
                    a4.put("ts_bind", String.valueOf(elapsedRealtime));
                    a4.put("ts_bend", String.valueOf(elapsedRealtime2));
                    a4.put("ts_pay", String.valueOf(elapsedRealtime3));
                    str3 = this.d.pay02(str, a4);
                } else {
                    str3 = this.d.Pay(str);
                }
                try {
                    this.d.unregisterCallback(this.k);
                } catch (Throwable th6) {
                    c.a(th6);
                }
                try {
                    this.c.getApplicationContext().unbindService(this.i);
                } catch (Throwable th7) {
                    c.a(th7);
                }
                com.alipay.sdk.app.statistic.a.b(aVar, "biz", "PgBindEnd", "" + SystemClock.elapsedRealtime());
                com.alipay.sdk.app.statistic.a.a(this.c, aVar, str, aVar.p);
                this.g = null;
                this.k = null;
                this.i = null;
                this.d = null;
                if (this.f) {
                    activity2 = this.c;
                }
                return str3;
            }
            throw new Throwable("bindService fail");
        }
    }

    public void a() {
        this.c = null;
    }
}
