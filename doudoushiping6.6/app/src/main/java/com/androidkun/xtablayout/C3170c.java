package com.androidkun.xtablayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.design.C0318R;

/* renamed from: com.androidkun.xtablayout.c */
/* loaded from: classes2.dex */
class C3170c {

    /* renamed from: a */
    private static final int[] f9554a = {C0318R.attr.colorPrimary};

    C3170c() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m61465a(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f9554a);
        boolean z = !obtainStyledAttributes.hasValue(0);
        if (obtainStyledAttributes != null) {
            obtainStyledAttributes.recycle();
        }
        if (z) {
            throw new IllegalArgumentException("You need to use a Theme.AppCompat theme (or descendant) with the design library.");
        }
    }
}
