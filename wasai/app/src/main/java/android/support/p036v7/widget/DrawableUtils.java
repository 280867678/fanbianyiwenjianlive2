package android.support.p036v7.widget;

import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.os.Build;
import android.support.p025v4.graphics.drawable.WrappedDrawable;
import android.support.p036v7.p041d.p042a.DrawableWrapper;

/* renamed from: android.support.v7.widget.al */
/* loaded from: classes.dex */
public class DrawableUtils {

    /* renamed from: a */
    public static final Rect f3852a = new Rect();

    /* renamed from: b */
    private static Class<?> f3853b;

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                f3853b = Class.forName("android.graphics.Insets");
            } catch (ClassNotFoundException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m22303a(Drawable drawable) {
        if (Build.VERSION.SDK_INT == 21 && "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName())) {
            m22301c(drawable);
        }
    }

    /* renamed from: b */
    public static boolean m22302b(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 15 && (drawable instanceof InsetDrawable)) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 15 && (drawable instanceof GradientDrawable)) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 17 && (drawable instanceof LayerDrawable)) {
            return false;
        }
        if (drawable instanceof DrawableContainer) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (!(constantState instanceof DrawableContainer.DrawableContainerState)) {
                return true;
            }
            for (Drawable drawable2 : ((DrawableContainer.DrawableContainerState) constantState).getChildren()) {
                if (!m22302b(drawable2)) {
                    return false;
                }
            }
            return true;
        } else if (drawable instanceof WrappedDrawable) {
            return m22302b(((WrappedDrawable) drawable).mo24177a());
        } else {
            if (drawable instanceof DrawableWrapper) {
                return m22302b(((DrawableWrapper) drawable).m23127b());
            }
            if (drawable instanceof ScaleDrawable) {
                return m22302b(((ScaleDrawable) drawable).getDrawable());
            }
            return true;
        }
    }

    /* renamed from: c */
    private static void m22301c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(ThemeUtils.f4116e);
        } else {
            drawable.setState(ThemeUtils.f4119h);
        }
        drawable.setState(state);
    }

    /* renamed from: a */
    public static PorterDuff.Mode m22304a(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
