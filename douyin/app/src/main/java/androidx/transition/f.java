package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: GhostViewApi21.java */
@RequiresApi(21)
/* loaded from: classes.dex */
class f implements g {
    private static final String p0 = "GhostViewApi21";
    private static Class<?> q0;
    private static boolean r0;
    private static Method s0;
    private static boolean t0;
    private static Method u0;
    private static boolean v0;
    private final View o0;

    private f(@NonNull View view) {
        this.o0 = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g a(View view, ViewGroup viewGroup, Matrix matrix) {
        a();
        Method method = s0;
        if (method != null) {
            try {
                return new f((View) method.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return null;
    }

    private static void b() {
        if (!r0) {
            try {
                q0 = Class.forName("android.view.GhostView");
            } catch (ClassNotFoundException e) {
                Log.i(p0, "Failed to retrieve GhostView class", e);
            }
            r0 = true;
        }
    }

    private static void c() {
        if (!v0) {
            try {
                b();
                u0 = q0.getDeclaredMethod("removeGhost", View.class);
                u0.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(p0, "Failed to retrieve removeGhost method", e);
            }
            v0 = true;
        }
    }

    @Override // androidx.transition.g
    public void a(ViewGroup viewGroup, View view) {
    }

    @Override // androidx.transition.g
    public void setVisibility(int i) {
        this.o0.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(View view) {
        c();
        Method method = u0;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    private static void a() {
        if (!t0) {
            try {
                b();
                s0 = q0.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
                s0.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(p0, "Failed to retrieve addGhost method", e);
            }
            t0 = true;
        }
    }
}
