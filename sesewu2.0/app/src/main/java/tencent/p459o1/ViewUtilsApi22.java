package tencent.p459o1;

import android.annotation.SuppressLint;
import android.view.View;

/* renamed from: tencent.o1.v */
/* loaded from: classes.dex */
public class ViewUtilsApi22 extends ViewUtilsApi21 {

    /* renamed from: f */
    public static boolean f15410f = true;

    @Override // tencent.p459o1.ViewUtilsBase
    @SuppressLint({"NewApi"})
    /* renamed from: d */
    public void mo6442d(View view, int i, int i2, int i3, int i4) {
        if (f15410f) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                f15410f = false;
            }
        }
    }
}
