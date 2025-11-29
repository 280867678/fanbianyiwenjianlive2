package com.huawei.p290a.p291a.p292a.p297b.p298a;

import android.content.Context;

/* renamed from: com.huawei.a.a.a.b.a.c */
/* loaded from: classes.dex */
public class C3165c {

    /* renamed from: a */
    private static Context f15210a;

    /* renamed from: a */
    public static Context m9518a() {
        return f15210a;
    }

    /* renamed from: a */
    public static void m9517a(Context context) {
        if (context != null && f15210a == null) {
            f15210a = context.getApplicationContext();
        }
    }
}
