package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class ViewUtilsApi23 extends ViewUtilsApi22 {

    /* renamed from: k */
    public static boolean f6176k = true;

    @Override // androidx.transition.ViewUtilsBase
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void mo36422a(@NonNull View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo36422a(view, i);
        } else if (f6176k) {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                f6176k = false;
            }
        }
    }
}
