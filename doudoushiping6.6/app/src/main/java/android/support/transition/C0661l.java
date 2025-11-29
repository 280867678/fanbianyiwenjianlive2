package android.support.transition;

import android.animation.Animator;
import android.graphics.Matrix;
import android.support.annotation.AbstractC0213ak;
import android.util.Log;
import android.widget.ImageView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@AbstractC0213ak(m72229a = 21)
/* renamed from: android.support.transition.l */
/* loaded from: classes3.dex */
class C0661l implements AbstractC0662m {

    /* renamed from: a */
    private static final String f2714a = "ImageViewUtilsApi21";

    /* renamed from: b */
    private static Method f2715b;

    /* renamed from: c */
    private static boolean f2716c;

    @Override // android.support.transition.AbstractC0662m
    /* renamed from: a */
    public void mo70552a(ImageView imageView) {
    }

    @Override // android.support.transition.AbstractC0662m
    /* renamed from: a */
    public void mo70551a(ImageView imageView, Animator animator) {
    }

    @Override // android.support.transition.AbstractC0662m
    /* renamed from: a */
    public void mo70550a(ImageView imageView, Matrix matrix) {
        m70553a();
        Method method = f2715b;
        if (method != null) {
            try {
                method.invoke(imageView, matrix);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    /* renamed from: a */
    private void m70553a() {
        if (!f2716c) {
            try {
                f2715b = ImageView.class.getDeclaredMethod("animateTransform", Matrix.class);
                f2715b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f2714a, "Failed to retrieve animateTransform method", e);
            }
            f2716c = true;
        }
    }
}
