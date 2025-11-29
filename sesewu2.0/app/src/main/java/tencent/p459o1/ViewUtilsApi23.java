package tencent.p459o1;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* renamed from: tencent.o1.w */
/* loaded from: classes.dex */
public class ViewUtilsApi23 extends ViewUtilsApi22 {

    /* renamed from: g */
    public static boolean f15411g = true;

    @Override // tencent.p459o1.ViewUtilsBase
    @SuppressLint({"NewApi"})
    /* renamed from: f */
    public void mo6440f(View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo6440f(view, i);
        } else if (f15411g) {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                f15411g = false;
            }
        }
    }
}
