package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class ViewUtilsApi21 extends ViewUtilsApi19 {

    /* renamed from: g */
    public static boolean f6172g = true;

    /* renamed from: h */
    public static boolean f6173h = true;

    /* renamed from: i */
    public static boolean f6174i = true;

    @Override // androidx.transition.ViewUtilsBase
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public void mo36420a(@NonNull View view, @Nullable Matrix matrix) {
        if (f6172g) {
            try {
                view.setAnimationMatrix(matrix);
            } catch (NoSuchMethodError unused) {
                f6172g = false;
            }
        }
    }

    @Override // androidx.transition.ViewUtilsBase
    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public void mo36418b(@NonNull View view, @NonNull Matrix matrix) {
        if (f6173h) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f6173h = false;
            }
        }
    }

    @Override // androidx.transition.ViewUtilsBase
    @SuppressLint({"NewApi"})
    /* renamed from: c */
    public void mo36416c(@NonNull View view, @NonNull Matrix matrix) {
        if (f6174i) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f6174i = false;
            }
        }
    }
}
