package p006b.p058q;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.q.g0 */
/* loaded from: classes.dex */
public class C1309g0 extends C1307f0 {

    /* renamed from: i */
    private static boolean f6186i = true;

    @Override // p006b.p058q.C1313i0
    @SuppressLint({"NewApi"})
    /* renamed from: g */
    public void mo22096g(View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo22096g(view, i);
        } else if (!f6186i) {
        } else {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                f6186i = false;
            }
        }
    }
}
