package android.support.transition;

import android.animation.Animator;
import android.graphics.Matrix;
import android.os.Build;
import android.widget.ImageView;

/* renamed from: android.support.transition.j */
/* loaded from: classes3.dex */
class C0658j {

    /* renamed from: a */
    private static final AbstractC0662m f2711a;

    C0658j() {
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f2711a = new C0661l();
        } else {
            f2711a = new C0659k();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m70556a(ImageView imageView) {
        f2711a.mo70552a(imageView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m70554a(ImageView imageView, Matrix matrix) {
        f2711a.mo70550a(imageView, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m70555a(ImageView imageView, Animator animator) {
        f2711a.mo70551a(imageView, animator);
    }
}
