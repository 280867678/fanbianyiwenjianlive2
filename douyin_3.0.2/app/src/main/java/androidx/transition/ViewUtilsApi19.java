package androidx.transition;

import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(19)
/* renamed from: androidx.transition.ak */
/* loaded from: classes.dex */
class ViewUtilsApi19 extends ViewUtilsBase {

    /* renamed from: a */
    private static final String f7369a = "ViewUtilsApi19";

    /* renamed from: b */
    private static Method f7370b;

    /* renamed from: c */
    private static boolean f7371c;

    /* renamed from: d */
    private static Method f7372d;

    /* renamed from: e */
    private static boolean f7373e;

    @Override // androidx.transition.ViewUtilsBase
    /* renamed from: b */
    public void mo31487b(@NonNull View view) {
    }

    @Override // androidx.transition.ViewUtilsBase
    /* renamed from: c */
    public void mo31485c(@NonNull View view) {
    }

    @Override // androidx.transition.ViewUtilsBase
    /* renamed from: a */
    public void mo31490a(@NonNull View view, float f) {
        m31497a();
        Method method = f7370b;
        if (method != null) {
            try {
                method.invoke(view, Float.valueOf(f));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        } else {
            view.setAlpha(f);
        }
    }

    @Override // androidx.transition.ViewUtilsBase
    /* renamed from: a */
    public float mo31491a(@NonNull View view) {
        m31496b();
        Method method = f7372d;
        if (method != null) {
            try {
                return ((Float) method.invoke(view, new Object[0])).floatValue();
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return super.mo31491a(view);
    }

    /* renamed from: a */
    private void m31497a() {
        if (!f7371c) {
            try {
                f7370b = View.class.getDeclaredMethod("setTransitionAlpha", Float.TYPE);
                f7370b.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f7369a, "Failed to retrieve setTransitionAlpha method", e);
            }
            f7371c = true;
        }
    }

    /* renamed from: b */
    private void m31496b() {
        if (!f7373e) {
            try {
                f7372d = View.class.getDeclaredMethod("getTransitionAlpha", new Class[0]);
                f7372d.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f7369a, "Failed to retrieve getTransitionAlpha method", e);
            }
            f7373e = true;
        }
    }
}
