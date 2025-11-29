package com.umeng.socialize.utils;

import android.content.Context;

/* renamed from: com.umeng.socialize.utils.a */
/* loaded from: classes5.dex */
public class C16502a {

    /* renamed from: a */
    private static Context f51699a;

    /* renamed from: a */
    public static Context m22599a() {
        if (f51699a == null) {
            C16504c.m22575c(C16508g.f51781n);
        }
        return f51699a;
    }

    /* renamed from: a */
    public static void m22598a(Context context) {
        f51699a = context;
    }

    /* renamed from: b */
    public static final String m22597b() {
        Context context = f51699a;
        return context == null ? "" : context.getPackageName();
    }
}
