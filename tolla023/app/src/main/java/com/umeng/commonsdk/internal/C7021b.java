package com.umeng.commonsdk.internal;

import android.content.Context;

/* renamed from: com.umeng.commonsdk.internal.b */
/* loaded from: classes2.dex */
public class C7021b {

    /* renamed from: b */
    private static C7021b f28621b;

    /* renamed from: a */
    private Context f28622a;

    /* renamed from: c */
    private C7022c f28623c;

    private C7021b(Context context) {
        this.f28622a = context;
        this.f28623c = new C7022c(context);
    }

    /* renamed from: a */
    public static synchronized C7021b m3449a(Context context) {
        C7021b c7021b;
        synchronized (C7021b.class) {
            if (f28621b == null) {
                f28621b = new C7021b(context.getApplicationContext());
            }
            c7021b = f28621b;
        }
        return c7021b;
    }

    /* renamed from: a */
    public C7022c m3450a() {
        return this.f28623c;
    }
}
