package p006b.p058q;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.q.f0 */
/* loaded from: classes.dex */
public class C1281f0 extends C1279e0 {

    /* renamed from: h */
    private static boolean f6192h = true;

    @Override // p006b.p058q.C1287i0
    @SuppressLint({"NewApi"})
    /* renamed from: e */
    public void mo6426e(View view, int i, int i2, int i3, int i4) {
        if (f6192h) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                f6192h = false;
            }
        }
    }
}
