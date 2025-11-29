package tencent.p459o1;

import android.annotation.SuppressLint;
import android.view.View;

/* renamed from: tencent.o1.t */
/* loaded from: classes.dex */
public class ViewUtilsApi19 extends ViewUtilsBase {

    /* renamed from: c */
    public static boolean f15407c = true;

    @Override // tencent.p459o1.ViewUtilsBase
    /* renamed from: a */
    public void mo6445a(View view) {
    }

    @Override // tencent.p459o1.ViewUtilsBase
    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public float mo6444b(View view) {
        if (f15407c) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f15407c = false;
            }
        }
        return view.getAlpha();
    }

    @Override // tencent.p459o1.ViewUtilsBase
    /* renamed from: c */
    public void mo6443c(View view) {
    }

    @Override // tencent.p459o1.ViewUtilsBase
    @SuppressLint({"NewApi"})
    /* renamed from: e */
    public void mo6441e(View view, float f) {
        if (f15407c) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                f15407c = false;
            }
        }
        view.setAlpha(f);
    }
}
