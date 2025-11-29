package com.umeng.commonsdk.internal;

import android.content.Context;

/* compiled from: UMInternalData.java */
/* loaded from: classes6.dex */
public class b {

    /* renamed from: b */
    private static b f5168b;

    /* renamed from: a */
    private Context f5169a;
    private c c;

    private b(Context context) {
        this.f5169a = context;
        this.c = new c(context);
    }

    public static synchronized b a(Context context) {
        b bVar;
        synchronized (b.class) {
            if (f5168b == null) {
                f5168b = new b(context.getApplicationContext());
            }
            bVar = f5168b;
        }
        return bVar;
    }

    public c a() {
        return this.c;
    }
}
