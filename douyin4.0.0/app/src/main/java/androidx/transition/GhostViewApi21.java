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
    private static final String f8802a = "GhostViewApi21";

    /* renamed from: b */
    private static Class<?> f8803b;

    /* renamed from: c */
    private static boolean f8804c;

    /* renamed from: d */
    private static Method f8805d;

    /* renamed from: e */
    private static boolean f8806e;

    /* renamed from: f */
    private static Method f8807f;

    /* renamed from: g */
    private static boolean f8808g;

    /* renamed from: h */
    private final View f8809h;

    @Override // androidx.transition.GhostViewImpl
    /* renamed from: a */
    public void mo35434a(ViewGroup viewGroup, View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static GhostViewImpl m35437a(View view, ViewGroup viewGroup, Matrix matrix) {
        m35436b();
        Method method = f8805d;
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
    public static void m35438a(View view) {
        m35435c();
        Method method = f8807f;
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
        this.f8809h = view;
    }

    @Override // androidx.transition.GhostViewImpl
    public void setVisibility(int i) {
        this.f8809h.setVisibility(i);
    }

    /* renamed from: a */
    private static void m35439a() {
        if (!f8804c) {
            try {
                f8803b = Class.forName("android.view.GhostView");
            } catch (ClassNotFoundException e) {
                Log.i(f8802a, "Failed to retrieve GhostView class", e);
            }
            f8804c = true;
        }
    }

    /* renamed from: b */
    private static void m35436b() {
        if (!f8806e) {
            try {
                m35439a();
                f8805d = f8803b.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
                f8805d.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f8802a, "Failed to retrieve addGhost method", e);
            }
            f8806e = true;
        }
    }

    /* renamed from: c */
    private static void m35435c() {
        if (!f8808g) {
            try {
                m35439a();
                f8807f = f8803b.getDeclaredMethod("removeGhost", View.class);
                f8807f.setAccessible(true);
            } catch (NoSuchMethodException e) {
                Log.i(f8802a, "Failed to retrieve removeGhost method", e);
            }
            f8808g = true;
        }
    }
}
