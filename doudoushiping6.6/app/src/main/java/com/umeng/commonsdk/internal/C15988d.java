package com.umeng.commonsdk.internal;

import android.content.Context;

/* renamed from: com.umeng.commonsdk.internal.d */
/* loaded from: classes3.dex */
public class C15988d {

    /* renamed from: b */
    private static C15988d f49633b;

    /* renamed from: a */
    private Context f49634a;

    /* renamed from: c */
    private C15989e f49635c;

    private C15988d(Context context) {
        this.f49634a = context;
        this.f49635c = new C15989e(context);
    }

    /* renamed from: a */
    public static synchronized C15988d m24619a(Context context) {
        C15988d dVar;
        synchronized (C15988d.class) {
            if (f49633b == null) {
                f49633b = new C15988d(context.getApplicationContext());
            }
            dVar = f49633b;
        }
        return dVar;
    }

    /* renamed from: a */
    public C15989e m24620a() {
        return this.f49635c;
    }
}
