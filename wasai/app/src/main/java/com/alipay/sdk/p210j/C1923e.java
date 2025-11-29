package com.alipay.sdk.p210j;

import android.app.Activity;
import android.content.Intent;
import android.content.ServiceConnection;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.p200a.C1869a;
import com.alipay.sdk.p210j.C1930k;

/* renamed from: com.alipay.sdk.j.e */
/* loaded from: classes.dex */
public class C1923e {

    /* renamed from: a */
    public Activity f8322a;

    /* renamed from: b */
    private IAlixPay f8323b;

    /* renamed from: d */
    private boolean f8325d;

    /* renamed from: e */
    private AbstractC1924a f8326e;

    /* renamed from: c */
    private final Object f8324c = IAlixPay.class;

    /* renamed from: f */
    private ServiceConnection f8327f = new ServiceConnectionC1925f(this);

    /* renamed from: g */
    private IRemoteServiceCallback f8328g = new BinderC1926g(this);

    /* renamed from: com.alipay.sdk.j.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC1924a {
        /* renamed from: a */
        void mo16373a();
    }

    public C1923e(Activity activity, AbstractC1924a aVar) {
        this.f8322a = activity;
        this.f8326e = aVar;
    }

    /* renamed from: a */
    public final String m16377a(String str) {
        C1930k.C1931a a;
        if (C1930k.m16348d(this.f8322a)) {
            return "failed";
        }
        try {
            a = C1930k.m16363a(this.f8322a);
        } catch (Throwable th) {
            C1869a.m16486a("biz", "CheckClientSignEx", th);
        }
        if (a.m16338a()) {
            return "failed";
        }
        if (a != null && a.f8334b > 78) {
            String a2 = C1930k.m16365a();
            Intent intent = new Intent();
            intent.setClassName(a2, "com.alipay.android.app.TransProcessPayActivity");
            this.f8322a.startActivity(intent);
            Thread.sleep(200L);
        }
        return m16375b(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ef, code lost:
        if (r1 != null) goto L_0x00f1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f1, code lost:
        r1.setRequestedOrientation(0);
        r7.f8325d = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0125, code lost:
        if (r1 != null) goto L_0x00f1;
     */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.alipay.android.app.IAlixPay, android.content.ServiceConnection, com.alipay.sdk.j.e$a, com.alipay.android.app.IRemoteServiceCallback] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m16375b(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p210j.C1923e.m16375b(java.lang.String):java.lang.String");
    }
}
