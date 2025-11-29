package com.alipay.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.net.Uri;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2799o;

/* renamed from: com.alipay.sdk.util.f */
/* loaded from: classes2.dex */
public class C2789f {

    /* renamed from: a */
    public static final String f5748a = "failed";

    /* renamed from: b */
    public static final String f5749b = "scheme_failed";

    /* renamed from: c */
    private Activity f5750c;

    /* renamed from: d */
    private volatile IAlixPay f5751d;

    /* renamed from: f */
    private boolean f5753f;

    /* renamed from: g */
    private AbstractC2790a f5754g;

    /* renamed from: h */
    private final C2773a f5755h;

    /* renamed from: e */
    private final Object f5752e = IAlixPay.class;

    /* renamed from: i */
    private ServiceConnection f5756i = new ServiceConnectionC2791g(this);

    /* renamed from: j */
    private String f5757j = null;

    /* renamed from: k */
    private IRemoteServiceCallback f5758k = new BinderC2793i(this);

    /* renamed from: com.alipay.sdk.util.f$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2790a {
        /* renamed from: a */
        void mo66559a();

        /* renamed from: b */
        void mo66558b();
    }

    public C2789f(Activity activity, C2773a aVar, AbstractC2790a aVar2) {
        this.f5750c = activity;
        this.f5755h = aVar;
        this.f5754g = aVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0059 A[Catch: Throwable -> 0x0060, TryCatch #0 {Throwable -> 0x0060, blocks: (B:3:0x0003, B:6:0x0015, B:7:0x0017, B:10:0x0023, B:12:0x002b, B:15:0x0032, B:18:0x003b, B:20:0x003f, B:23:0x004c, B:24:0x0051, B:25:0x0055, B:27:0x0059, B:28:0x005b), top: B:34:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m66566a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            r1 = 0
            com.alipay.sdk.b.a r2 = com.alipay.sdk.p080b.C2746a.m66762j()     // Catch: java.lang.Throwable -> L60
            java.util.List r2 = r2.m66763i()     // Catch: java.lang.Throwable -> L60
            com.alipay.sdk.b.a r3 = com.alipay.sdk.p080b.C2746a.m66762j()     // Catch: java.lang.Throwable -> L60
            boolean r3 = r3.f5594a     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L15
            if (r2 != 0) goto L17
        L15:
            java.util.List<com.alipay.sdk.b.a$a> r2 = com.alipay.sdk.app.C2742i.f5542a     // Catch: java.lang.Throwable -> L60
        L17:
            com.alipay.sdk.g.a r3 = r6.f5755h     // Catch: java.lang.Throwable -> L60
            android.app.Activity r4 = r6.f5750c     // Catch: java.lang.Throwable -> L60
            com.alipay.sdk.util.o$a r2 = com.alipay.sdk.util.C2799o.m66530a(r3, r4, r2)     // Catch: java.lang.Throwable -> L60
            java.lang.String r3 = "failed"
            if (r2 == 0) goto L5f
            com.alipay.sdk.g.a r4 = r6.f5755h     // Catch: java.lang.Throwable -> L60
            boolean r4 = r2.m66503a(r4)     // Catch: java.lang.Throwable -> L60
            if (r4 != 0) goto L5f
            boolean r4 = r2.m66504a()     // Catch: java.lang.Throwable -> L60
            if (r4 == 0) goto L32
            goto L5f
        L32:
            android.content.pm.PackageInfo r4 = r2.f5784a     // Catch: java.lang.Throwable -> L60
            boolean r4 = com.alipay.sdk.util.C2799o.m66535a(r4)     // Catch: java.lang.Throwable -> L60
            if (r4 == 0) goto L3b
            return r3
        L3b:
            android.content.pm.PackageInfo r3 = r2.f5784a     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L51
            java.lang.String r3 = "com.eg.android.AlipayGphone"
            android.content.pm.PackageInfo r4 = r2.f5784a     // Catch: java.lang.Throwable -> L60
            java.lang.String r4 = r4.packageName     // Catch: java.lang.Throwable -> L60
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L4c
            goto L51
        L4c:
            android.content.pm.PackageInfo r3 = r2.f5784a     // Catch: java.lang.Throwable -> L60
            java.lang.String r0 = r3.packageName     // Catch: java.lang.Throwable -> L60
            goto L55
        L51:
            java.lang.String r0 = com.alipay.sdk.util.C2799o.m66539a()     // Catch: java.lang.Throwable -> L60
        L55:
            android.content.pm.PackageInfo r3 = r2.f5784a     // Catch: java.lang.Throwable -> L60
            if (r3 == 0) goto L5b
            android.content.pm.PackageInfo r1 = r2.f5784a     // Catch: java.lang.Throwable -> L60
        L5b:
            r6.m66567a(r2)     // Catch: java.lang.Throwable -> L60
            goto L6a
        L5f:
            return r3
        L60:
            r2 = move-exception
            com.alipay.sdk.g.a r3 = r6.f5755h
            java.lang.String r4 = "biz"
            java.lang.String r5 = "CheckClientSignEx"
            com.alipay.sdk.app.p079a.C2728a.m66835a(r3, r4, r5, r2)
        L6a:
            java.lang.String r7 = r6.m66564a(r7, r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C2789f.m66566a(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private void m66567a(C2799o.C2800a aVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (aVar != null && (packageInfo = aVar.f5784a) != null) {
            String str = packageInfo.packageName;
            Intent intent = new Intent();
            intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
            try {
                this.f5750c.startActivity(intent);
            } catch (Throwable th) {
                C2728a.m66835a(this.f5755h, C2734c.f5493b, C2734c.f5469V, th);
            }
            Thread.sleep(200L);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:61:0x0289
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private java.lang.String m66564a(java.lang.String r20, java.lang.String r21, android.content.pm.PackageInfo r22) {
        /*
            Method dump skipped, instructions count: 731
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C2789f.m66564a(java.lang.String, java.lang.String, android.content.pm.PackageInfo):java.lang.String");
    }

    /* renamed from: a */
    private static boolean m66565a(String str, Context context, C2773a aVar) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            C2728a.m66837a(aVar, C2734c.f5493b, "BSPDetectFail");
            return false;
        } catch (Throwable th) {
            C2728a.m66835a(aVar, C2734c.f5493b, "BSPDetectFail", th);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x020a, code lost:
        if (r13 != null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x020c, code lost:
        r13.setRequestedOrientation(0);
        r12.f5753f = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x026d, code lost:
        if (r13 != null) goto L62;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m66563a(java.lang.String r13, java.lang.String r14, com.alipay.sdk.p086g.C2773a r15) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C2789f.m66563a(java.lang.String, java.lang.String, com.alipay.sdk.g.a):java.lang.String");
    }

    /* renamed from: a */
    public void m66571a() {
        this.f5750c = null;
    }
}
