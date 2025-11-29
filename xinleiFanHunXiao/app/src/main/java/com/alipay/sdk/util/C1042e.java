package com.alipay.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.net.Uri;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1052n;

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
        void mo2137a();

        /* renamed from: b */
        void mo2136b();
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m2144a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            r1 = 0
            com.alipay.sdk.data.a r2 = com.alipay.sdk.data.C1004a.m2319j()     // Catch: java.lang.Throwable -> L60
            java.util.List r2 = r2.m2320i()     // Catch: java.lang.Throwable -> L60
            com.alipay.sdk.data.a r3 = com.alipay.sdk.data.C1004a.m2319j()     // Catch: java.lang.Throwable -> L60
            boolean r3 = r3.f484a     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L15
            if (r2 != 0) goto L17
        L15:
            java.util.List<com.alipay.sdk.data.a$a> r2 = com.alipay.sdk.app.C0991i.f306a     // Catch: java.lang.Throwable -> L60
        L17:
            com.alipay.sdk.sys.a r3 = r6.f640h     // Catch: java.lang.Throwable -> L60
            android.app.Activity r4 = r6.f635c     // Catch: java.lang.Throwable -> L60
            com.alipay.sdk.util.n$a r2 = com.alipay.sdk.util.C1052n.m2108a(r3, r4, r2)     // Catch: java.lang.Throwable -> L60
            java.lang.String r3 = "failed"
            if (r2 == 0) goto L5f
            com.alipay.sdk.sys.a r4 = r6.f640h     // Catch: java.lang.Throwable -> L60
            boolean r4 = r2.m2081a(r4)     // Catch: java.lang.Throwable -> L60
            if (r4 != 0) goto L5f
            boolean r4 = r2.m2082a()     // Catch: java.lang.Throwable -> L60
            if (r4 == 0) goto L32
            goto L5f
        L32:
            android.content.pm.PackageInfo r4 = r2.f669a     // Catch: java.lang.Throwable -> L60
            boolean r4 = com.alipay.sdk.util.C1052n.m2113a(r4)     // Catch: java.lang.Throwable -> L60
            if (r4 == 0) goto L3b
            return r3
        L3b:
            android.content.pm.PackageInfo r3 = r2.f669a     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L51
            java.lang.String r3 = "com.eg.android.AlipayGphone"
            android.content.pm.PackageInfo r4 = r2.f669a     // Catch: java.lang.Throwable -> L60
            java.lang.String r4 = r4.packageName     // Catch: java.lang.Throwable -> L60
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L4c
            goto L51
        L4c:
            android.content.pm.PackageInfo r3 = r2.f669a     // Catch: java.lang.Throwable -> L60
            java.lang.String r0 = r3.packageName     // Catch: java.lang.Throwable -> L60
            goto L55
        L51:
            java.lang.String r0 = com.alipay.sdk.util.C1052n.m2117a()     // Catch: java.lang.Throwable -> L60
        L55:
            android.content.pm.PackageInfo r3 = r2.f669a     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L5b
            android.content.pm.PackageInfo r1 = r2.f669a     // Catch: java.lang.Throwable -> L60
        L5b:
            r6.m2145a(r2)     // Catch: java.lang.Throwable -> L60
            goto L6a
        L5f:
            return r3
        L60:
            r2 = move-exception
            com.alipay.sdk.sys.a r3 = r6.f640h
            java.lang.String r4 = "biz"
            java.lang.String r5 = "CheckClientSignEx"
            com.alipay.sdk.app.statistic.C0994a.m2373a(r3, r4, r5, r2)
        L6a:
            java.lang.String r7 = r6.m2142a(r7, r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C1042e.m2144a(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private void m2145a(C1052n.C1053a aVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (aVar != null && (packageInfo = aVar.f669a) != null) {
            String str = packageInfo.packageName;
            Intent intent = new Intent();
            intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
            try {
                this.f635c.startActivity(intent);
            } catch (Throwable th) {
                C0994a.m2373a(this.f640h, C1000c.f373b, C1000c.f349V, th);
            }
            Thread.sleep(200L);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:60:0x0289
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private java.lang.String m2142a(java.lang.String r20, java.lang.String r21, android.content.pm.PackageInfo r22) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C1042e.m2142a(java.lang.String, java.lang.String, android.content.pm.PackageInfo):java.lang.String");
    }

    /* renamed from: a */
    private static boolean m2143a(String str, Context context, C1031a aVar) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            C0994a.m2375a(aVar, C1000c.f373b, "BSPDetectFail");
            return false;
        } catch (Throwable th) {
            C0994a.m2373a(aVar, C1000c.f373b, "BSPDetectFail", th);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x020c, code lost:
        if (r13 != null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x020e, code lost:
        r13.setRequestedOrientation(0);
        r12.f638f = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x026d, code lost:
        if (r13 != null) goto L62;
     */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.alipay.android.app.IAlixPay, android.content.ServiceConnection, com.alipay.sdk.util.e$a, com.alipay.android.app.IRemoteServiceCallback] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m2141a(java.lang.String r13, java.lang.String r14, com.alipay.sdk.sys.C1031a r15) {
        /*
            Method dump skipped, instructions count: 733
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C1042e.m2141a(java.lang.String, java.lang.String, com.alipay.sdk.sys.a):java.lang.String");
    }

    /* renamed from: a */
    public void m2149a() {
        this.f635c = null;
    }
}
