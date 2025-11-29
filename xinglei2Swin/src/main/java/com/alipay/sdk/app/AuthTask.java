package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.sys.b;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.l;
import com.alipay.sdk.util.n;
import com.alipay.sdk.widget.a;
import java.util.List;
import java.util.Map;

public class AuthTask {
    static final Object a = e.class;
    private Activity b;
    private a c;

    public AuthTask(Activity activity) {
        this.b = activity;
        b.a().a(this.b);
        this.c = new a(activity, a.c);
    }

    private e.a a() {
        return new a(this);
    }

    private void b() {
        a aVar = this.c;
        if (aVar != null) {
            aVar.b();
        }
    }

    private void c() {
        a aVar = this.c;
        if (aVar != null) {
            aVar.c();
        }
    }

    public synchronized Map<String, String> authV2(String str, boolean z) {
        com.alipay.sdk.sys.a aVar;
        aVar = new com.alipay.sdk.sys.a(this.b, str, "authV2");
        return l.a(aVar, innerAuth(aVar, str, z));
    }

    public synchronized String auth(String str, boolean z) {
        return innerAuth(new com.alipay.sdk.sys.a(this.b, str, "auth"), str, z);
    }

    public synchronized String innerAuth(com.alipay.sdk.sys.a aVar, String str, boolean z) {
        String str2;
        StringBuilder stringBuilder;
        String str3;
        Context context;
        if (z) {
            b();
        }
        b.a().a(this.b);
        z = j.c();
        i.a("");
        try {
            z = a(this.b, str, aVar);
            str2 = c.b;
            str3 = c.O;
            stringBuilder = new StringBuilder();
            stringBuilder.append("");
            stringBuilder.append(SystemClock.elapsedRealtime());
            com.alipay.sdk.app.statistic.a.b(aVar, str2, str3, stringBuilder.toString());
            com.alipay.sdk.data.a.j().a(aVar, this.b);
            c();
            context = this.b;
            str3 = aVar.p;
        } catch (Throwable e) {
            try {
                com.alipay.sdk.util.c.a(e);
                str2 = c.b;
                str3 = c.O;
                stringBuilder = new StringBuilder();
                stringBuilder.append("");
                stringBuilder.append(SystemClock.elapsedRealtime());
                com.alipay.sdk.app.statistic.a.b(aVar, str2, str3, stringBuilder.toString());
                com.alipay.sdk.data.a.j().a(aVar, this.b);
                c();
                context = this.b;
                str3 = aVar.p;
            } catch (Throwable th) {
                str2 = c.b;
                str3 = c.O;
                stringBuilder = new StringBuilder();
                stringBuilder.append("");
                stringBuilder.append(SystemClock.elapsedRealtime());
                com.alipay.sdk.app.statistic.a.b(aVar, str2, str3, stringBuilder.toString());
                com.alipay.sdk.data.a.j().a(aVar, this.b);
                c();
                com.alipay.sdk.app.statistic.a.b(this.b, aVar, str, aVar.p);
            }
        }
        com.alipay.sdk.app.statistic.a.b(context, aVar, str, str3);
        return z;
    }

    private String a(Activity activity, String str, com.alipay.sdk.sys.a aVar) {
        str = aVar.a(str);
        List i = com.alipay.sdk.data.a.j().i();
        if (!com.alipay.sdk.data.a.j().a || i == null) {
            i = i.a;
        }
        boolean b = n.b(aVar, this.b, i);
        String str2 = c.b;
        if (b) {
            Object a = new e(activity, aVar, a()).a(str);
            if (!TextUtils.equals(a, e.a)) {
                if (!TextUtils.equals(a, e.b)) {
                    return TextUtils.isEmpty(a) != null ? j.c() : a;
                }
            }
            com.alipay.sdk.app.statistic.a.a(aVar, str2, c.aa);
            return b(activity, str, aVar);
        }
        com.alipay.sdk.app.statistic.a.a(aVar, str2, c.ab);
        return b(activity, str, aVar);
    }

    private String b(Activity activity, String str, com.alipay.sdk.sys.a aVar) {
        b();
        try {
            activity = com.alipay.sdk.protocol.b.a(new com.alipay.sdk.packet.impl.a().a(aVar, (Context) activity, str).c().optJSONObject(com.alipay.sdk.cons.c.c).optJSONObject(com.alipay.sdk.cons.c.d));
            c();
            for (str = null; str < activity.size(); str++) {
                if (((com.alipay.sdk.protocol.b) activity.get(str)).b() == com.alipay.sdk.protocol.a.WapPay) {
                    activity = a(aVar, (com.alipay.sdk.protocol.b) activity.get(str));
                    c();
                    return activity;
                }
            }
        } catch (Throwable e) {
            str = k.b(k.NETWORK_ERROR.a());
            com.alipay.sdk.app.statistic.a.a(aVar, c.a, e);
            c();
            activity = str;
        } catch (Throwable th) {
            c();
        }
        c();
        activity = null;
        if (activity == null) {
            activity = k.b(k.b.a());
        }
        return j.a(activity.a(), activity.b(), "");
    }

    private java.lang.String a(com.alipay.sdk.sys.a r4, com.alipay.sdk.protocol.b r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r5 = r5.c();
        r0 = new android.os.Bundle;
        r0.<init>();
        r1 = 0;
        r5 = r5[r1];
        r1 = "url";
        r0.putString(r1, r5);
        r5 = new android.content.Intent;
        r1 = r3.b;
        r2 = com.alipay.sdk.app.H5AuthActivity.class;
        r5.<init>(r1, r2);
        r5.putExtras(r0);
        com.alipay.sdk.sys.a.a.a(r4, r5);
        r4 = r3.b;
        r4.startActivity(r5);
        r4 = a;
        monitor-enter(r4);
        r5 = a;	 Catch:{ InterruptedException -> 0x003f }
        r5.wait();	 Catch:{ InterruptedException -> 0x003f }
        monitor-exit(r4);	 Catch:{ all -> 0x003d }
        r4 = com.alipay.sdk.app.j.a();
        r5 = android.text.TextUtils.isEmpty(r4);
        if (r5 == 0) goto L_0x003c;
    L_0x0038:
        r4 = com.alipay.sdk.app.j.c();
    L_0x003c:
        return r4;
    L_0x003d:
        r5 = move-exception;
        goto L_0x0045;
    L_0x003f:
        r5 = com.alipay.sdk.app.j.c();	 Catch:{ all -> 0x003d }
        monitor-exit(r4);	 Catch:{ all -> 0x003d }
        return r5;	 Catch:{ all -> 0x003d }
    L_0x0045:
        monitor-exit(r4);	 Catch:{ all -> 0x003d }
        throw r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.app.AuthTask.a(com.alipay.sdk.sys.a, com.alipay.sdk.protocol.b):java.lang.String");
    }
}
