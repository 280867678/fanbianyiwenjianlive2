package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RequiresApi(21)
/* renamed from: androidx.transition.f */
/* loaded from: classes.dex */
class GhostViewApi21 implements GhostViewImpl {

    /* renamed from: a */
    private static final String f7416a = "GhostViewApi21";

    /* renamed from: b */
    private static Class<?> f7417b;

    /* renamed from: c */
    private static boolean f7418c;

    /* renamed from: d */
    private static Method f7419d;

    /* renamed from: e */
    private static boolean f7420e;

    /* renamed from: f */
    private static Method f7421f;

    /* renamed from: g */
    private static boolean f7422g;

    /* renamed from: h */
    private final View f7423h;

    @Override // androidx.transition.GhostViewImpl
    /* renamed from: a */
    public void mo31448a(ViewGroup viewGroup, View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static GhostViewImpl m31451a(View view, ViewGroup viewGroup, Matrix matrix) {
        m31450b();
        Method method = f7419d;
        if (method != null) {
            try {
                return new GhostViewApi21((View) method.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m31452a(View view) {
        m31449c();
        Method method = f7421f;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    private GhostViewApi21(@NonNull View view) {
        this.f7423h = view;
    }

    @Override // androidx.transition.GhostViewImpl
    public void setVisibility(int i) {
        this.f7423h.setVisibility(i);
    }

    /* renamed from: a */
    private static void m31453a() {
        if (!f7418c) {
            try {
                f7417b = Class.forName("android.view.GhostView");
            } catch (ClassNotFoundException e) {
                Log.i(f7416a, "Failed to retrieve GhostView class", e);
            }
            f7418c = true;
        }
    }

    /* renamed from: b */
    private static void m31450b() {
        if (!f7420e) {
            try {
                m31453a();
                f7419d = f7417b.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
                f7419d.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f7416a, "Failed to retrieve addGhost method", e);
            }
            f7420e = true;
        }
    }

    /* renamed from: c */
    private static void m31449c() {
        if (!f7422g) {
            try {
                m31453a();
                f7421f = f7417b.getDeclaredMethod("removeGhost", View.class);
                f7421f.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f7416a, "Failed to retrieve removeGhost method", e);
            }
            f7422g = true;
        }
    }
}
