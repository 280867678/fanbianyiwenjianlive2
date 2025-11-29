package com.umeng.commonsdk.internal;

import android.content.Context;

/* renamed from: com.umeng.commonsdk.internal.b */
/* loaded from: classes.dex */
public class C6679b {

    /* renamed from: b */
    private static C6679b f27863b;

    /* renamed from: a */
    private Context f27864a;

    /* renamed from: c */
    private C6680c f27865c;

    private C6679b(Context context) {
        this.f27864a = context;
        this.f27865c = new C6680c(context);
    }

    /* renamed from: a */
    public static synchronized C6679b m3320a(Context context) {
        C6679b c6679b;
        synchronized (C6679b.class) {
            if (f27863b == null) {
                f27863b = new C6679b(context.getApplicationContext());
            }
            c6679b = f27863b;
        }
        return c6679b;
    }

    /* renamed from: a */
    public C6680c m3321a() {
        return this.f27865c;
    }
}
