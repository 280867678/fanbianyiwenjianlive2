package com.one.cucumber.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.p022v7.appcompat.C0865R;

/* renamed from: com.one.cucumber.widget.x */
/* loaded from: classes4.dex */
class C11132x {

    /* renamed from: a */
    private static final int[] f38064a = {C0865R.attr.colorPrimary};

    C11132x() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m34554a(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f38064a);
        boolean z = !obtainStyledAttributes.hasValue(0);
        obtainStyledAttributes.recycle();
        if (z) {
            throw new IllegalArgumentException("You need to use a Theme.AppCompat theme (or descendant) with the design library.");
        }
    }
}
