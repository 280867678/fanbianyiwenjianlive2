package com.umeng.commonsdk.internal;

import android.content.Context;

/* renamed from: com.umeng.commonsdk.internal.b */
/* loaded from: classes.dex */
public class C6652b {

    /* renamed from: b */
    private static C6652b f25014b;

    /* renamed from: a */
    private Context f25015a;

    /* renamed from: c */
    private C6653c f25016c;

    private C6652b(Context context) {
        this.f25015a = context;
        this.f25016c = new C6653c(context);
    }

    /* renamed from: a */
    public static synchronized C6652b m28945a(Context context) {
        C6652b c6652b;
        synchronized (C6652b.class) {
            if (f25014b == null) {
                f25014b = new C6652b(context.getApplicationContext());
            }
            c6652b = f25014b;
        }
        return c6652b;
    }

    /* renamed from: a */
    public C6653c mo23951a() {
        return this.f25016c;
    }
}
