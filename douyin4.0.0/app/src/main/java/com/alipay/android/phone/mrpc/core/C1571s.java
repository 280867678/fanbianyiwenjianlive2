package com.alipay.android.phone.mrpc.core;

import android.content.Context;

/* renamed from: com.alipay.android.phone.mrpc.core.s */
/* loaded from: classes.dex */
public final class C1571s {

    /* renamed from: a */
    private static Boolean f10978a;

    /* renamed from: a */
    public static final boolean m33071a(Context context) {
        Boolean bool = f10978a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean valueOf = Boolean.valueOf((context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 2) != 0);
            f10978a = valueOf;
            return valueOf.booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }
}
