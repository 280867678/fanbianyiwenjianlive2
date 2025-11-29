package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class GhostViewPlatform implements GhostView {

    /* renamed from: a */
    public static Class<?> f6018a;

    /* renamed from: b */
    public static boolean f6019b;

    /* renamed from: c */
    public static Method f6020c;

    /* renamed from: d */
    public static boolean f6021d;

    /* renamed from: e */
    public static Method f6022e;

    /* renamed from: f */
    public static boolean f6023f;

    /* renamed from: g */
    public final View f6024g;

    public GhostViewPlatform(@NonNull View view) {
        this.f6024g = view;
    }

    /* renamed from: a */
    public static GhostView m36563a(View view, ViewGroup viewGroup, Matrix matrix) {
        m36565a();
        Method method = f6020c;
        if (method != null) {
            try {
                return new GhostViewPlatform((View) method.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return null;
    }

    /* renamed from: b */
    public static void m36562b() {
        if (!f6019b) {
            try {
                f6018a = Class.forName("android.view.GhostView");
            } catch (ClassNotFoundException e) {
                Log.i("GhostViewApi21", "Failed to retrieve GhostView class", e);
            }
            f6019b = true;
        }
    }

    /* renamed from: c */
    public static void m36561c() {
        if (!f6023f) {
            try {
                m36562b();
                f6022e = f6018a.getDeclaredMethod("removeGhost", View.class);
                f6022e.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i("GhostViewApi21", "Failed to retrieve removeGhost method", e);
            }
            f6023f = true;
        }
    }

    @Override // androidx.transition.GhostView
    /* renamed from: a */
    public void mo36555a(ViewGroup viewGroup, View view) {
    }

    @Override // androidx.transition.GhostView
    public void setVisibility(int i) {
        this.f6024g.setVisibility(i);
    }

    /* renamed from: a */
    public static void m36564a(View view) {
        m36561c();
        Method method = f6022e;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    /* renamed from: a */
    public static void m36565a() {
        if (!f6021d) {
            try {
                m36562b();
                f6020c = f6018a.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
                f6020c.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i("GhostViewApi21", "Failed to retrieve addGhost method", e);
            }
            f6021d = true;
        }
    }
}
