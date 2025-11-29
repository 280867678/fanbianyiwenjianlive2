package androidx.transition;

import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: ViewUtilsApi19.java */
@RequiresApi(19)
/* loaded from: classes.dex */
class j0 extends m0 {

    /* renamed from: b  reason: collision with root package name */
    private static final String f2010b = "ViewUtilsApi19";

    /* renamed from: c  reason: collision with root package name */
    private static Method f2011c;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f2012d;
    private static Method e;
    private static boolean f;

    @Override // androidx.transition.m0
    public void a(@NonNull View view) {
    }

    @Override // androidx.transition.m0
    public void a(@NonNull View view, float f2) {
        b();
        Method method = f2011c;
        if (method != null) {
            try {
                method.invoke(view, Float.valueOf(f2));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e2) {
                throw new RuntimeException(e2.getCause());
            }
        } else {
            view.setAlpha(f2);
        }
    }

    @Override // androidx.transition.m0
    public float b(@NonNull View view) {
        a();
        Method method = e;
        if (method != null) {
            try {
                return ((Float) method.invoke(view, new Object[0])).floatValue();
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e2) {
                throw new RuntimeException(e2.getCause());
            }
        }
        return super.b(view);
    }

    @Override // androidx.transition.m0
    public void c(@NonNull View view) {
    }

    private void a() {
        if (!f) {
            try {
                e = View.class.getDeclaredMethod("getTransitionAlpha", new Class[0]);
                e.setAccessible(true);
            } catch (NoSuchMethodException e2) {
                Log.i(f2010b, "Failed to retrieve getTransitionAlpha method", e2);
            }
            f = true;
        }
    }

    private void b() {
        if (!f2012d) {
            try {
                f2011c = View.class.getDeclaredMethod("setTransitionAlpha", Float.TYPE);
                f2011c.setAccessible(true);
            } catch (NoSuchMethodException e2) {
                Log.i(f2010b, "Failed to retrieve setTransitionAlpha method", e2);
            }
            f2012d = true;
        }
    }
}
