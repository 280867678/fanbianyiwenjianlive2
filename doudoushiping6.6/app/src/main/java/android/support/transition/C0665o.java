package android.support.transition;

import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.graphics.PointF;
import android.os.Build;
import android.util.Property;

/* renamed from: android.support.transition.o */
/* loaded from: classes3.dex */
class C0665o {

    /* renamed from: a */
    private static final AbstractC0668s f2718a;

    C0665o() {
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f2718a = new C0667q();
        } else {
            f2718a = new C0666p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> ObjectAnimator m70548a(T t, Property<T, PointF> property, Path path) {
        return f2718a.mo70547a(t, property, path);
    }
}
