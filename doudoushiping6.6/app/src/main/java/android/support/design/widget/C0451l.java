package android.support.design.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.p022v7.appcompat.C0865R;

/* renamed from: android.support.design.widget.l */
/* loaded from: classes3.dex */
class C0451l {

    /* renamed from: a */
    private static final int[] f1623a = {C0865R.attr.colorPrimary};

    C0451l() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m71142a(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f1623a);
        boolean z = !obtainStyledAttributes.hasValue(0);
        obtainStyledAttributes.recycle();
        if (z) {
            throw new IllegalArgumentException("You need to use a Theme.AppCompat theme (or descendant) with the design library.");
        }
    }
}
