package android.support.transition;

import android.animation.PropertyValuesHolder;
import android.graphics.Path;
import android.graphics.PointF;
import android.os.Build;
import android.util.Property;

/* renamed from: android.support.transition.u */
/* loaded from: classes3.dex */
class C0670u {

    /* renamed from: a */
    private static final AbstractC0673x f2725a;

    C0670u() {
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f2725a = new C0672w();
        } else {
            f2725a = new C0671v();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static PropertyValuesHolder m70544a(Property<?, PointF> property, Path path) {
        return f2725a.mo70543a(property, path);
    }
}
