package p006b.p058q;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.q.f0 */
/* loaded from: classes.dex */
public class C1299f0 extends C1297e0 {

    /* renamed from: h */
    private static boolean f6198h = true;

    @Override // p006b.p058q.C1305i0
    @SuppressLint({"NewApi"})
    /* renamed from: e */
    public void mo21053e(View view, int i, int i2, int i3, int i4) {
        if (f6198h) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                f6198h = false;
            }
        }
    }
}
