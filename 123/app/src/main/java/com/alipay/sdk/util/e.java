package com.alipay.sdk.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.net.Uri;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.util.n;

/* loaded from: classes.dex */
public class e {
    public static final String a = "failed";
    public static final String b = "scheme_failed";
    private Activity c;
    private volatile IAlixPay d;
    private boolean f;
    private a g;
    private final com.alipay.sdk.sys.a h;
    private final Object e = IAlixPay.class;
    private ServiceConnection i = new f(this);
    private String j = null;
    private IRemoteServiceCallback k = new h(this);

    /* loaded from: classes.dex */
    public interface a {
        void a();

        void b();
    }

    public e(Activity activity, com.alipay.sdk.sys.a aVar, a aVar2) {
        this.c = activity;
        this.h = aVar;
        this.g = aVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0059 A[Catch: all -> 0x0060, TryCatch #0 {all -> 0x0060, blocks: (B:3:0x0003, B:6:0x0015, B:7:0x0017, B:10:0x0023, B:12:0x002b, B:15:0x0032, B:18:0x003b, B:20:0x003f, B:23:0x004c, B:24:0x0051, B:25:0x0055, B:27:0x0059, B:28:0x005b), top: B:34:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            r1 = 0
            com.alipay.sdk.data.a r2 = com.alipay.sdk.data.a.j()     // Catch: all -> 0x0060
            java.util.List r2 = r2.i()     // Catch: all -> 0x0060
            com.alipay.sdk.data.a r3 = com.alipay.sdk.data.a.j()     // Catch: all -> 0x0060
            boolean r3 = r3.a     // Catch: all -> 0x0060
            if (r3 == 0) goto L_0x0015
            if (r2 != 0) goto L_0x0017
        L_0x0015:
            java.util.List<com.alipay.sdk.data.a$a> r2 = com.alipay.sdk.app.i.a     // Catch: all -> 0x0060
        L_0x0017:
            com.alipay.sdk.sys.a r3 = r6.h     // Catch: all -> 0x0060
            android.app.Activity r4 = r6.c     // Catch: all -> 0x0060
            com.alipay.sdk.util.n$a r2 = com.alipay.sdk.util.n.a(r3, r4, r2)     // Catch: all -> 0x0060
            java.lang.String r3 = "failed"
            if (r2 == 0) goto L_0x005f
            com.alipay.sdk.sys.a r4 = r6.h     // Catch: all -> 0x0060
            boolean r4 = r2.a(r4)     // Catch: all -> 0x0060
            if (r4 != 0) goto L_0x005f
            boolean r4 = r2.a()     // Catch: all -> 0x0060
            if (r4 == 0) goto L_0x0032
            goto L_0x005f
        L_0x0032:
            android.content.pm.PackageInfo r4 = r2.a     // Catch: all -> 0x0060
            boolean r4 = com.alipay.sdk.util.n.a(r4)     // Catch: all -> 0x0060
            if (r4 == 0) goto L_0x003b
            return r3
        L_0x003b:
            android.content.pm.PackageInfo r3 = r2.a     // Catch: all -> 0x0060
            if (r3 == 0) goto L_0x0051
            java.lang.String r3 = "com.eg.android.AlipayGphone"
            android.content.pm.PackageInfo r4 = r2.a     // Catch: all -> 0x0060
            java.lang.String r4 = r4.packageName     // Catch: all -> 0x0060
            boolean r3 = r3.equals(r4)     // Catch: all -> 0x0060
            if (r3 == 0) goto L_0x004c
            goto L_0x0051
        L_0x004c:
            android.content.pm.PackageInfo r3 = r2.a     // Catch: all -> 0x0060
            java.lang.String r0 = r3.packageName     // Catch: all -> 0x0060
            goto L_0x0055
        L_0x0051:
            java.lang.String r0 = com.alipay.sdk.util.n.a()     // Catch: all -> 0x0060
        L_0x0055:
            android.content.pm.PackageInfo r3 = r2.a     // Catch: all -> 0x0060
            if (r3 == 0) goto L_0x005b
            android.content.pm.PackageInfo r1 = r2.a     // Catch: all -> 0x0060
        L_0x005b:
            r6.a(r2)     // Catch: all -> 0x0060
            goto L_0x006a
        L_0x005f:
            return r3
        L_0x0060:
            r2 = move-exception
            com.alipay.sdk.sys.a r3 = r6.h
            java.lang.String r4 = "biz"
            java.lang.String r5 = "CheckClientSignEx"
            com.alipay.sdk.app.statistic.a.a(r3, r4, r5, r2)
        L_0x006a:
            java.lang.String r7 = r6.a(r7, r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.e.a(java.lang.String):java.lang.String");
    }

    private void a(n.a aVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (aVar != null && (packageInfo = aVar.a) != null) {
            String str = packageInfo.packageName;
            Intent intent = new Intent();
            intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
            try {
                this.c.startActivity(intent);
            } catch (Throwable th) {
                com.alipay.sdk.app.statistic.a.a(this.h, c.b, c.V, th);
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
    private java.lang.String a(java.lang.String r20, java.lang.String r21, android.content.pm.PackageInfo r22) {
        /*
            Method dump skipped, instructions count: 732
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
            com.alipay.sdk.app.statistic.a.a(aVar, c.b, "BSPDetectFail");
            return false;
        } catch (Throwable th) {
            com.alipay.sdk.app.statistic.a.a(aVar, c.b, "BSPDetectFail", th);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x020c, code lost:
        if (r13 != null) goto L_0x020e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x020e, code lost:
        r13.setRequestedOrientation(0);
        r12.f = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x026d, code lost:
        if (r13 != null) goto L_0x020e;
     */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.alipay.android.app.IAlixPay, android.content.ServiceConnection, com.alipay.sdk.util.e$a, com.alipay.android.app.IRemoteServiceCallback] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String a(java.lang.String r13, java.lang.String r14, com.alipay.sdk.sys.a r15) {
        /*
            Method dump skipped, instructions count: 733
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.e.a(java.lang.String, java.lang.String, com.alipay.sdk.sys.a):java.lang.String");
    }

    public void a() {
        this.c = null;
    }
}
