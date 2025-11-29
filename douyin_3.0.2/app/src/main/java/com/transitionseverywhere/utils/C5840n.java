package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.C5761R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: ViewUtils.java */
@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.n */
/* loaded from: classes2.dex */
public class C5840n {

    /* renamed from: a */
    private static final C5841a f31150a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ViewUtils.java */
    /* renamed from: com.transitionseverywhere.utils.n$a */
    /* loaded from: classes2.dex */
    public static class C5841a {

        /* renamed from: c */
        private static final int f31153c = 12;

        /* renamed from: a */
        private static final Field f31151a = ReflectionUtils.m4531a(View.class, "mViewFlags");

        /* renamed from: b */
        private static final Field f31152b = ReflectionUtils.m4531a(View.class, "mLayoutParams");

        /* renamed from: d */
        private static final Method f31154d = ReflectionUtils.m4520b(View.class, "setFrame", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);

        /* renamed from: a */
        public View mo4464a(View view, ViewGroup viewGroup, Matrix matrix) {
            return null;
        }

        /* renamed from: a */
        public void mo4466a(View view, float f) {
        }

        /* renamed from: a */
        public void mo4465a(View view, Matrix matrix) {
        }

        /* renamed from: a */
        public void mo4470a(View view, Rect rect) {
        }

        /* renamed from: a */
        public boolean mo4467a(View view, boolean z) {
            return z;
        }

        /* renamed from: b */
        public Rect mo4469b(View view) {
            return null;
        }

        /* renamed from: b */
        public void mo4462b(View view, Matrix matrix) {
        }

        /* renamed from: b */
        public void mo4473b(View view, boolean z) {
        }

        /* renamed from: c */
        public void mo4460c(View view, Matrix matrix) {
        }

        /* renamed from: d */
        public float mo4459d(View view) {
            return 0.0f;
        }

        /* renamed from: e */
        public void mo4458e(View view) {
        }

        /* renamed from: f */
        public Object mo4468f(View view) {
            return null;
        }

        /* renamed from: g */
        public boolean mo4471g(View view) {
            return false;
        }

        /* renamed from: h */
        public boolean mo4472h(View view) {
            return false;
        }

        C5841a() {
        }

        /* renamed from: a */
        public float m4476a(View view) {
            return view.getAlpha();
        }

        /* renamed from: a */
        public void mo4463a(View view, String str) {
            view.setTag(C5761R.C5762id.transitionName, str);
        }

        /* renamed from: c */
        public String mo4461c(View view) {
            return (String) view.getTag(C5761R.C5762id.transitionName);
        }

        /* renamed from: a */
        public void m4475a(View view, int i) {
            ReflectionUtils.m4522a(view, f31151a, Integer.valueOf(i | (((Integer) ReflectionUtils.m4529a((Object) view, (Object) 0, f31151a)).intValue() & (-13))));
        }

        /* renamed from: a */
        public void mo4457a(View view, int i, int i2, int i3, int i4) {
            ReflectionUtils.m4524a(view, null, f31154d, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }

        /* renamed from: a */
        public void m4474a(View view, ViewGroup.LayoutParams layoutParams) {
            ReflectionUtils.m4522a(view, f31152b, layoutParams);
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(16)
    /* renamed from: com.transitionseverywhere.utils.n$b */
    /* loaded from: classes2.dex */
    static class C5842b extends C5841a {
        C5842b() {
        }

        @Override // com.transitionseverywhere.utils.C5840n.C5841a
        /* renamed from: b */
        public void mo4473b(View view, boolean z) {
            view.setHasTransientState(z);
        }

        @Override // com.transitionseverywhere.utils.C5840n.C5841a
        /* renamed from: h */
        public boolean mo4472h(View view) {
            return view.hasTransientState();
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(17)
    /* renamed from: com.transitionseverywhere.utils.n$c */
    /* loaded from: classes2.dex */
    static class C5843c extends C5842b {
        C5843c() {
        }

        @Override // com.transitionseverywhere.utils.C5840n.C5841a
        /* renamed from: g */
        public boolean mo4471g(View view) {
            return view != null && view.getLayoutDirection() == 1;
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(18)
    /* renamed from: com.transitionseverywhere.utils.n$d */
    /* loaded from: classes2.dex */
    static class C5844d extends C5843c {
        C5844d() {
        }

        @Override // com.transitionseverywhere.utils.C5840n.C5841a
        /* renamed from: a */
        public void mo4470a(View view, Rect rect) {
            view.setClipBounds(rect);
        }

        @Override // com.transitionseverywhere.utils.C5840n.C5841a
        /* renamed from: b */
        public Rect mo4469b(View view) {
            return view.getClipBounds();
        }

        @Override // com.transitionseverywhere.utils.C5840n.C5841a
        /* renamed from: f */
        public Object mo4468f(View view) {
            return view.getWindowId();
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(19)
    /* renamed from: com.transitionseverywhere.utils.n$e */
    /* loaded from: classes2.dex */
    static class C5845e extends C5844d {
        @Override // com.transitionseverywhere.utils.C5840n.C5841a
        /* renamed from: a */
        public boolean mo4467a(View view, boolean z) {
            return view.isLaidOut();
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 22) {
            f31150a = new ViewUtilsLollipopMr1();
        } else if (i >= 21) {
            f31150a = new C5846o();
        } else if (i >= 19) {
            f31150a = new C5845e();
        } else if (i >= 18) {
            f31150a = new C5844d();
        } else if (i >= 17) {
            f31150a = new C5843c();
        } else if (i >= 16) {
            f31150a = new C5842b();
        } else {
            f31150a = new C5841a();
        }
    }

    /* renamed from: a */
    public static float m4496a(View view) {
        return f31150a.m4476a(view);
    }

    /* renamed from: a */
    public static boolean m4487a(View view, boolean z) {
        return f31150a.mo4467a(view, z);
    }

    /* renamed from: a */
    public static void m4491a(View view, Rect rect) {
        f31150a.mo4470a(view, rect);
    }

    /* renamed from: b */
    public static Rect m4486b(View view) {
        return f31150a.mo4469b(view);
    }

    /* renamed from: a */
    public static void m4488a(View view, String str) {
        f31150a.mo4463a(view, str);
    }

    /* renamed from: c */
    public static String m4483c(View view) {
        return f31150a.mo4461c(view);
    }

    /* renamed from: d */
    public static float m4481d(View view) {
        return f31150a.mo4459d(view);
    }

    /* renamed from: a */
    public static void m4495a(View view, float f) {
        f31150a.mo4466a(view, f);
    }

    /* renamed from: a */
    public static void m4492a(View view, Matrix matrix) {
        f31150a.mo4465a(view, matrix);
    }

    /* renamed from: b */
    public static void m4485b(View view, Matrix matrix) {
        f31150a.mo4462b(view, matrix);
    }

    /* renamed from: c */
    public static void m4482c(View view, Matrix matrix) {
        f31150a.mo4460c(view, matrix);
    }

    /* renamed from: a */
    public static View m4489a(View view, ViewGroup viewGroup, Matrix matrix) {
        return f31150a.mo4464a(view, viewGroup, matrix);
    }

    /* renamed from: e */
    public static void m4480e(View view) {
        f31150a.mo4458e(view);
    }

    /* renamed from: f */
    public static Object m4479f(View view) {
        return f31150a.mo4468f(view);
    }

    /* renamed from: g */
    public static boolean m4478g(View view) {
        return f31150a.mo4471g(view);
    }

    /* renamed from: h */
    public static boolean m4477h(View view) {
        return f31150a.mo4472h(view);
    }

    /* renamed from: b */
    public static void m4484b(View view, boolean z) {
        f31150a.mo4473b(view, z);
    }

    /* renamed from: a */
    public static void m4494a(View view, int i) {
        f31150a.m4475a(view, i);
    }

    /* renamed from: a */
    public static void m4493a(View view, int i, int i2, int i3, int i4) {
        if (view != null) {
            f31150a.mo4457a(view, i, i2, i3, i4);
        }
    }

    /* renamed from: a */
    public static void m4490a(View view, ViewGroup.LayoutParams layoutParams) {
        f31150a.m4474a(view, layoutParams);
    }
}
