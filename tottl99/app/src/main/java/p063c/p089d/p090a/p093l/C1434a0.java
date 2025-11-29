package p063c.p089d.p090a.p093l;

import android.view.View;
import p423f.p437x.p439c.C7234l;

/* renamed from: c.d.a.l.a0 */
/* loaded from: classes.dex */
public final class C1434a0 {

    /* renamed from: a */
    public static final C1434a0 f6846a = new C1434a0();

    private C1434a0() {
    }

    /* renamed from: a */
    public final boolean mo6761a(View view, int i, int i2) {
        C7234l.m30617e(view, "view");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        return (i4 <= i2 && i2 <= view.getMeasuredHeight() + i4) && i >= i3 && i <= view.getMeasuredWidth() + i3;
    }
}
