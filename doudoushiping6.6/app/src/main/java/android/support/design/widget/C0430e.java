package android.support.design.widget;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.util.Log;
import java.lang.reflect.Method;

/* renamed from: android.support.design.widget.e */
/* loaded from: classes3.dex */
class C0430e {

    /* renamed from: a */
    private static final String f1539a = "DrawableUtils";

    /* renamed from: b */
    private static Method f1540b;

    /* renamed from: c */
    private static boolean f1541c;

    private C0430e() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m71223a(DrawableContainer drawableContainer, Drawable.ConstantState constantState) {
        return m71222b(drawableContainer, constantState);
    }

    /* renamed from: b */
    private static boolean m71222b(DrawableContainer drawableContainer, Drawable.ConstantState constantState) {
        if (!f1541c) {
            try {
                f1540b = DrawableContainer.class.getDeclaredMethod("setConstantState", DrawableContainer.DrawableContainerState.class);
                f1540b.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.e(f1539a, "Could not fetch setConstantState(). Oh well.");
            }
            f1541c = true;
        }
        Method method = f1540b;
        if (method != null) {
            try {
                method.invoke(drawableContainer, constantState);
                return true;
            } catch (Exception unused2) {
                Log.e(f1539a, "Could not invoke setConstantState(). Oh well.");
            }
        }
        return false;
    }
}
