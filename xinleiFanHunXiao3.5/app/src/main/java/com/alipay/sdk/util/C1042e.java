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
import com.alipay.sdk.app.C0991i;
import com.alipay.sdk.app.C0992j;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.data.C1004a;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1052n;
import com.amazonaws.services.p025s3.internal.Constants;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.alipay.sdk.util.e */
/* loaded from: classes.dex */
public class C1042e {

    /* renamed from: a */
    public static final String f633a = "failed";

    /* renamed from: b */
    public static final String f634b = "scheme_failed";

    /* renamed from: c */
    private Activity f635c;

    /* renamed from: d */
    private volatile IAlixPay f636d;

    /* renamed from: f */
    private boolean f638f;

    /* renamed from: g */
    private AbstractC1043a f639g;

    /* renamed from: h */
    private final C1031a f640h;

    /* renamed from: e */
    private final Object f637e = IAlixPay.class;

    /* renamed from: i */
    private ServiceConnection f641i = new ServiceConnectionC1044f(this);

    /* renamed from: j */
    private String f642j = null;

    /* renamed from: k */
    private IRemoteServiceCallback f643k = new BinderC1046h(this);

    /* renamed from: com.alipay.sdk.util.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC1043a {
        /* renamed from: a */
        void mo2010a();

        /* renamed from: b */
        void mo2009b();
    }

    public C1042e(Activity activity, C1031a aVar, AbstractC1043a aVar2) {
        this.f635c = activity;
        this.f640h = aVar;
        this.f639g = aVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0059 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:3:0x0003, B:6:0x0015, B:7:0x0017, B:10:0x0023, B:12:0x002b, B:15:0x0032, B:18:0x003b, B:20:0x003f, B:23:0x004c, B:24:0x0051, B:25:0x0055, B:27:0x0059, B:28:0x005b), top: B:34:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m2017a(String str) {
        C1052n.C1053a a;
        String str2 = "";
        PackageInfo packageInfo = null;
        try {
            List<C1004a.C1005a> i = C1004a.m2192j().m2193i();
            if (!C1004a.m2192j().f484a || i == null) {
                i = C0991i.f306a;
            }
            a = C1052n.m1981a(this.f640h, this.f635c, i);
        } catch (Throwable th) {
            C0994a.m2246a(this.f640h, C1000c.f373b, C1000c.f334G, th);
        }
        if (a == null || a.m1954a(this.f640h) || a.m1955a() || C1052n.m1986a(a.f669a)) {
            return f633a;
        }
        if (a.f669a != null && !"com.eg.android.AlipayGphone".equals(a.f669a.packageName)) {
            str2 = a.f669a.packageName;
            if (a.f669a != null) {
                packageInfo = a.f669a;
            }
            m2018a(a);
            return m2015a(str, str2, packageInfo);
        }
        str2 = C1052n.m1990a();
        if (a.f669a != null) {
        }
        m2018a(a);
        return m2015a(str, str2, packageInfo);
    }

    /* renamed from: a */
    private void m2018a(C1052n.C1053a aVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (aVar != null && (packageInfo = aVar.f669a) != null) {
            String str = packageInfo.packageName;
            Intent intent = new Intent();
            intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
            try {
                this.f635c.startActivity(intent);
            } catch (Throwable th) {
                C0994a.m2246a(this.f640h, C1000c.f373b, C1000c.f349V, th);
            }
            Thread.sleep(200L);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:60:0x0289
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private java.lang.String m2015a(java.lang.String r20, java.lang.String r21, android.content.pm.PackageInfo r22) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C1042e.m2015a(java.lang.String, java.lang.String, android.content.pm.PackageInfo):java.lang.String");
    }

    /* renamed from: a */
    private static boolean m2016a(String str, Context context, C1031a aVar) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            C0994a.m2248a(aVar, C1000c.f373b, "BSPDetectFail");
            return false;
        } catch (Throwable th) {
            C0994a.m2246a(aVar, C1000c.f373b, "BSPDetectFail", th);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x020c, code lost:
        if (r13 != null) goto L_0x020e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x020e, code lost:
        r13.setRequestedOrientation(0);
        r12.f638f = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x026d, code lost:
        if (r13 != null) goto L_0x020e;
     */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.alipay.android.app.IAlixPay, android.content.ServiceConnection, com.alipay.sdk.util.e$a, com.alipay.android.app.IRemoteServiceCallback] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m2014a(String str, String str2, C1031a aVar) {
        String str3;
        Activity activity;
        Activity activity2;
        Intent intent = new Intent();
        intent.setPackage(str2);
        intent.setAction(C1052n.m1976a(str2));
        String a = C1052n.m1987a(this.f635c, str2);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(elapsedRealtime);
        sb.append("|");
        sb.append(str != null ? str.length() : 0);
        C0994a.m2242b(aVar, C1000c.f373b, C1000c.f338K, sb.toString());
        C0994a.m2249a(this.f635c, aVar, str, aVar.f579p);
        try {
            if (!C1004a.m2192j().m2194h()) {
                ComponentName startService = this.f635c.getApplication().startService(intent);
                C0994a.m2242b(aVar, C1000c.f373b, "stSrv", startService != null ? startService.getPackageName() : Constants.NULL_VERSION_ID);
            } else {
                C0994a.m2242b(aVar, C1000c.f373b, "stSrv", "skipped");
            }
            if (this.f635c.getApplicationContext().bindService(intent, this.f641i, 1)) {
                synchronized (this.f637e) {
                    if (this.f636d == null) {
                        try {
                            this.f637e.wait(C1004a.m2192j().m2209a());
                        } catch (InterruptedException e) {
                            C0994a.m2246a(aVar, C1000c.f373b, C1000c.f332E, e);
                        }
                    }
                }
                try {
                } catch (Throwable th) {
                    try {
                        C0994a.m2246a(aVar, C1000c.f373b, C1000c.f328A, th);
                        str3 = C0992j.m2258c();
                        try {
                            this.f636d.unregisterCallback(this.f643k);
                        } catch (Throwable th2) {
                            C1040c.m2031a(th2);
                        }
                        try {
                            this.f635c.getApplicationContext().unbindService(this.f641i);
                        } catch (Throwable th3) {
                            C1040c.m2031a(th3);
                        }
                        C0994a.m2242b(aVar, C1000c.f373b, C1000c.f340M, "" + SystemClock.elapsedRealtime());
                        C0994a.m2249a(this.f635c, aVar, str, aVar.f579p);
                        this.f639g = null;
                        this.f643k = null;
                        this.f641i = null;
                        this.f636d = null;
                        if (this.f638f) {
                            activity2 = this.f635c;
                        }
                    } finally {
                        try {
                            this.f636d.unregisterCallback(this.f643k);
                        } catch (Throwable th4) {
                            C1040c.m2031a(th4);
                        }
                        try {
                            this.f635c.getApplicationContext().unbindService(this.f641i);
                        } catch (Throwable th5) {
                            C1040c.m2031a(th5);
                        }
                        C0994a.m2242b(aVar, C1000c.f373b, C1000c.f340M, "" + SystemClock.elapsedRealtime());
                        C0994a.m2249a(this.f635c, aVar, str, aVar.f579p);
                        this.f639g = null;
                        this.f643k = null;
                        this.f641i = null;
                        this.f636d = null;
                        if (this.f638f && (activity = this.f635c) != null) {
                            activity.setRequestedOrientation(0);
                            this.f638f = false;
                        }
                    }
                }
                if (this.f636d == null) {
                    String a2 = C1052n.m1987a(this.f635c, str2);
                    C0994a.m2247a(aVar, C1000c.f373b, C1000c.f395x, a + "|" + a2);
                    return f633a;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                C0994a.m2242b(aVar, C1000c.f373b, C1000c.f339L, "" + elapsedRealtime2);
                if (this.f639g != null) {
                    this.f639g.mo2010a();
                }
                if (this.f635c.getRequestedOrientation() == 0) {
                    this.f635c.setRequestedOrientation(1);
                    this.f638f = true;
                }
                int version = this.f636d.getVersion();
                this.f636d.registerCallback(this.f643k);
                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                C0994a.m2242b(aVar, C1000c.f373b, C1000c.f341N, "" + elapsedRealtime3);
                if (version >= 2) {
                    HashMap<String, String> a3 = C1031a.m2103a(aVar);
                    a3.put("ts_bind", String.valueOf(elapsedRealtime));
                    a3.put("ts_bend", String.valueOf(elapsedRealtime2));
                    a3.put("ts_pay", String.valueOf(elapsedRealtime3));
                    str3 = this.f636d.pay02(str, a3);
                } else {
                    str3 = this.f636d.Pay(str);
                }
                try {
                    this.f636d.unregisterCallback(this.f643k);
                } catch (Throwable th6) {
                    C1040c.m2031a(th6);
                }
                try {
                    this.f635c.getApplicationContext().unbindService(this.f641i);
                } catch (Throwable th7) {
                    C1040c.m2031a(th7);
                }
                C0994a.m2242b(aVar, C1000c.f373b, C1000c.f340M, "" + SystemClock.elapsedRealtime());
                C0994a.m2249a(this.f635c, aVar, str, aVar.f579p);
                this.f639g = null;
                this.f643k = null;
                this.f641i = null;
                this.f636d = null;
                if (this.f638f) {
                    activity2 = this.f635c;
                }
                return str3;
            }
            throw new Throwable("bindService fail");
        }
    }

    /* renamed from: a */
    public void m2022a() {
        this.f635c = null;
    }
}
