package p063c.p089d.p090a.p093l;

import android.view.View;
import p421f.p435x.p437c.C7261l;

/* renamed from: c.d.a.l.a0 */
/* loaded from: classes.dex */
public final class C1452a0 {

    /* renamed from: a */
    public static final C1452a0 f6852a = new C1452a0();

    private C1452a0() {
    }

    /* renamed from: a */
    public final boolean m20690a(View view, int i, int i2) {
        C7261l.m1863e(view, "view");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        return (i4 <= i2 && i2 <= view.getMeasuredHeight() + i4) && i >= i3 && i <= view.getMeasuredWidth() + i3;
    }
}
