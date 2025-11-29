package p063c.p089d.p090a.p093l;

import android.view.View;
import p426f.p440x.p442c.C7603l;

/* renamed from: c.d.a.l.c0 */
/* loaded from: classes.dex */
public final class C1469c0 {

    /* renamed from: a */
    public static final C1469c0 f6858a = new C1469c0();

    private C1469c0() {
    }

    /* renamed from: a */
    public final boolean m21711a(View view, int i, int i2) {
        C7603l.m1980e(view, "view");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        return (i4 <= i2 && i2 <= view.getMeasuredHeight() + i4) && i >= i3 && i <= view.getMeasuredWidth() + i3;
    }
}
