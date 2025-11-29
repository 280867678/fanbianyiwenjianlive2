package p006b.p058q;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.q.g0 */
/* loaded from: classes.dex */
public class C1301g0 extends C1299f0 {

    /* renamed from: i */
    private static boolean f6199i = true;

    @Override // p006b.p058q.C1305i0
    @SuppressLint({"NewApi"})
    /* renamed from: g */
    public void mo21051g(View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo21051g(view, i);
        } else if (!f6199i) {
        } else {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                f6199i = false;
            }
        }
    }
}
