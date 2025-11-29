package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: ViewUtils.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private static final a f9710a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewUtils.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final Field f9711a = j.a(View.class, "mViewFlags");

        /* renamed from: b  reason: collision with root package name */
        private static final Field f9712b = j.a(View.class, "mLayoutParams");

        /* renamed from: c  reason: collision with root package name */
        private static final int f9713c = 12;

        /* renamed from: d  reason: collision with root package name */
        private static final Method f9714d;

        static {
            Class cls = Integer.TYPE;
            f9714d = j.b(View.class, "setFrame", cls, cls, cls, cls);
        }

        a() {
        }

        public Rect a(View view) {
            return null;
        }

        public View a(View view, ViewGroup viewGroup, Matrix matrix) {
            return null;
        }

        public void a(View view, float f) {
        }

        public void a(View view, Matrix matrix) {
        }

        public void a(View view, Rect rect) {
        }

        public void a(View view, String str) {
            view.setTag(R.id.transitionName, str);
        }

        public boolean a(View view, boolean z) {
            return z;
        }

        public float b(View view) {
            return view.getAlpha();
        }

        public void b(View view, Matrix matrix) {
        }

        public void b(View view, boolean z) {
        }

        public String c(View view) {
            return (String) view.getTag(R.id.transitionName);
        }

        public void c(View view, Matrix matrix) {
        }

        public float d(View view) {
            return 0.0f;
        }

        public Object e(View view) {
            return null;
        }

        public boolean f(View view) {
            return false;
        }

        public boolean g(View view) {
            return false;
        }

        public void h(View view) {
        }

        public void a(View view, int i) {
            j.a(view, f9711a, Integer.valueOf(i | (((Integer) j.a((Object) view, (Object) 0, f9711a)).intValue() & (-13))));
        }

        public void a(View view, int i, int i2, int i3, int i4) {
            j.a(view, null, f9714d, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }

        public void a(View view, ViewGroup.LayoutParams layoutParams) {
            j.a(view, f9712b, layoutParams);
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(16)
    /* loaded from: classes2.dex */
    static class b extends a {
        b() {
        }

        @Override // com.transitionseverywhere.utils.n.a
        public void b(View view, boolean z) {
            view.setHasTransientState(z);
        }

        @Override // com.transitionseverywhere.utils.n.a
        public boolean f(View view) {
            return view.hasTransientState();
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(17)
    /* loaded from: classes2.dex */
    static class c extends b {
        c() {
        }

        @Override // com.transitionseverywhere.utils.n.a
        public boolean g(View view) {
            return view != null && view.getLayoutDirection() == 1;
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(18)
    /* loaded from: classes2.dex */
    static class d extends c {
        d() {
        }

        @Override // com.transitionseverywhere.utils.n.a
        public void a(View view, Rect rect) {
            view.setClipBounds(rect);
        }

        @Override // com.transitionseverywhere.utils.n.a
        public Object e(View view) {
            return view.getWindowId();
        }

        @Override // com.transitionseverywhere.utils.n.a
        public Rect a(View view) {
            return view.getClipBounds();
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(19)
    /* loaded from: classes2.dex */
    static class e extends d {
        @Override // com.transitionseverywhere.utils.n.a
        public boolean a(View view, boolean z) {
            return view.isLaidOut();
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 22) {
            f9710a = new p();
        } else if (i >= 21) {
            f9710a = new o();
        } else if (i >= 19) {
            f9710a = new e();
        } else if (i >= 18) {
            f9710a = new d();
        } else if (i >= 17) {
            f9710a = new c();
        } else if (i >= 16) {
            f9710a = new b();
        } else {
            f9710a = new a();
        }
    }

    public static boolean a(View view, boolean z) {
        return f9710a.a(view, z);
    }

    public static float b(View view) {
        return f9710a.b(view);
    }

    public static String c(View view) {
        return f9710a.c(view);
    }

    public static float d(View view) {
        return f9710a.d(view);
    }

    public static Object e(View view) {
        return f9710a.e(view);
    }

    public static boolean f(View view) {
        return f9710a.f(view);
    }

    public static boolean g(View view) {
        return f9710a.g(view);
    }

    public static void h(View view) {
        f9710a.h(view);
    }

    public static void a(View view, Rect rect) {
        f9710a.a(view, rect);
    }

    public static void b(View view, Matrix matrix) {
        f9710a.b(view, matrix);
    }

    public static void c(View view, Matrix matrix) {
        f9710a.c(view, matrix);
    }

    public static Rect a(View view) {
        return f9710a.a(view);
    }

    public static void b(View view, boolean z) {
        f9710a.b(view, z);
    }

    public static void a(View view, String str) {
        f9710a.a(view, str);
    }

    public static void a(View view, float f) {
        f9710a.a(view, f);
    }

    public static void a(View view, Matrix matrix) {
        f9710a.a(view, matrix);
    }

    public static View a(View view, ViewGroup viewGroup, Matrix matrix) {
        return f9710a.a(view, viewGroup, matrix);
    }

    public static void a(View view, int i) {
        f9710a.a(view, i);
    }

    public static void a(View view, int i, int i2, int i3, int i4) {
        if (view != null) {
            f9710a.a(view, i, i2, i3, i4);
        }
    }

    public static void a(View view, ViewGroup.LayoutParams layoutParams) {
        f9710a.a(view, layoutParams);
    }
}
