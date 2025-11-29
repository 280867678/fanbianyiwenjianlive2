package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class ViewUtilsApi22 extends ViewUtilsApi21 {

    /* renamed from: j */
    public static boolean f6175j = true;

    @Override // androidx.transition.ViewUtilsBase
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void mo36421a(@NonNull View view, int i, int i2, int i3, int i4) {
        if (f6175j) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                f6175j = false;
            }
        }
    }
}
