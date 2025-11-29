package p006b.p058q;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.q.g0 */
/* loaded from: classes.dex */
public class C1283g0 extends C1281f0 {

    /* renamed from: i */
    private static boolean f6193i = true;

    @Override // p006b.p058q.C1287i0
    @SuppressLint({"NewApi"})
    /* renamed from: g */
    public void mo6428g(View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo6428g(view, i);
        } else if (!f6193i) {
        } else {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                f6193i = false;
            }
        }
    }
}
