package android.support.transition;

import android.graphics.Matrix;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.support.transition.AbstractC0655h;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@AbstractC0213ak(m72229a = 21)
/* renamed from: android.support.transition.g */
/* loaded from: classes3.dex */
class C0652g implements AbstractC0655h {

    /* renamed from: a */
    private static final String f2702a = "GhostViewApi21";

    /* renamed from: b */
    private static Class<?> f2703b;

    /* renamed from: c */
    private static boolean f2704c;

    /* renamed from: d */
    private static Method f2705d;

    /* renamed from: e */
    private static boolean f2706e;

    /* renamed from: f */
    private static Method f2707f;

    /* renamed from: g */
    private static boolean f2708g;

    /* renamed from: h */
    private final View f2709h;

    @Override // android.support.transition.AbstractC0655h
    /* renamed from: a */
    public void mo70561a(ViewGroup viewGroup, View view) {
    }

    /* renamed from: android.support.transition.g$a */
    /* loaded from: classes3.dex */
    static class C0654a implements AbstractC0655h.AbstractC0656a {
        @Override // android.support.transition.AbstractC0655h.AbstractC0656a
        /* renamed from: a */
        public AbstractC0655h mo70559a(View view, ViewGroup viewGroup, Matrix matrix) {
            C0652g.m70563f();
            if (C0652g.f2705d != null) {
                try {
                    return new C0652g((View) C0652g.f2705d.invoke(null, view, viewGroup, matrix));
                } catch (IllegalAccessException unused) {
                } catch (InvocationTargetException e) {
                    throw new RuntimeException(e.getCause());
                }
            }
            return null;
        }

        @Override // android.support.transition.AbstractC0655h.AbstractC0656a
        /* renamed from: a */
        public void mo70560a(View view) {
            C0652g.m70562g();
            if (C0652g.f2707f != null) {
                try {
                    C0652g.f2707f.invoke(null, view);
                } catch (IllegalAccessException unused) {
                } catch (InvocationTargetException e) {
                    throw new RuntimeException(e.getCause());
                }
            }
        }
    }

    private C0652g(@AbstractC0208af View view) {
        this.f2709h = view;
    }

    @Override // android.support.transition.AbstractC0655h
    public void setVisibility(int i) {
        this.f2709h.setVisibility(i);
    }

    /* renamed from: e */
    private static void m70564e() {
        if (!f2704c) {
            try {
                f2703b = Class.forName("android.view.GhostView");
            } catch (ClassNotFoundException e) {
                Log.i(f2702a, "Failed to retrieve GhostView class", e);
            }
            f2704c = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static void m70563f() {
        if (!f2706e) {
            try {
                m70564e();
                f2705d = f2703b.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
                f2705d.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f2702a, "Failed to retrieve addGhost method", e);
            }
            f2706e = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static void m70562g() {
        if (!f2708g) {
            try {
                m70564e();
                f2707f = f2703b.getDeclaredMethod("removeGhost", View.class);
                f2707f.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f2702a, "Failed to retrieve removeGhost method", e);
            }
            f2708g = true;
        }
    }
}
