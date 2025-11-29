package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.C6833R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: ViewUtils.java */
@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.n */
/* loaded from: classes2.dex */
public class C6912n {

    /* renamed from: a */
    private static final C6913a f34783a;

    /* compiled from: ViewUtils.java */
    /* renamed from: com.transitionseverywhere.utils.n$a */
    /* loaded from: classes2.dex */
    static class C6913a {

        /* renamed from: c */
        private static final int f34786c = 12;

        /* renamed from: a */
        private static final Field f34784a = ReflectionUtils.m4447a(View.class, "mViewFlags");

        /* renamed from: b */
        private static final Field f34785b = ReflectionUtils.m4447a(View.class, "mLayoutParams");

        /* renamed from: d */
        private static final Method f34787d = ReflectionUtils.m4436b(View.class, "setFrame", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);

        /* renamed from: a */
        public View mo4380a(View view, ViewGroup viewGroup, Matrix matrix) {
            return null;
        }

        /* renamed from: a */
        public void mo4382a(View view, float f) {
        }

        /* renamed from: a */
        public void mo4381a(View view, Matrix matrix) {
        }

        /* renamed from: a */
        public void mo4386a(View view, Rect rect) {
        }

        /* renamed from: a */
        public boolean mo4383a(View view, boolean z) {
            return z;
        }

        /* renamed from: b */
        public Rect mo4385b(View view) {
            return null;
        }

        /* renamed from: b */
        public void mo4378b(View view, Matrix matrix) {
        }

        /* renamed from: b */
        public void mo4389b(View view, boolean z) {
        }

        /* renamed from: c */
        public void mo4376c(View view, Matrix matrix) {
        }

        /* renamed from: d */
        public float mo4375d(View view) {
            return 0.0f;
        }

        /* renamed from: e */
        public void mo4374e(View view) {
        }

        /* renamed from: f */
        public Object mo4384f(View view) {
            return null;
        }

        /* renamed from: g */
        public boolean mo4387g(View view) {
            return false;
        }

        /* renamed from: h */
        public boolean mo4388h(View view) {
            return false;
        }

        C6913a() {
        }

        /* renamed from: a */
        public float m4392a(View view) {
            return view.getAlpha();
        }

        /* renamed from: a */
        public void mo4379a(View view, String str) {
            view.setTag(C6833R.C6834id.transitionName, str);
        }

        /* renamed from: c */
        public String mo4377c(View view) {
            return (String) view.getTag(C6833R.C6834id.transitionName);
        }

        /* renamed from: a */
        public void m4391a(View view, int i) {
            ReflectionUtils.m4438a(view, f34784a, Integer.valueOf(i | (((Integer) ReflectionUtils.m4445a((Object) view, (Object) 0, f34784a)).intValue() & (-13))));
        }

        /* renamed from: a */
        public void mo4373a(View view, int i, int i2, int i3, int i4) {
            ReflectionUtils.m4440a(view, null, f34787d, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }

        /* renamed from: a */
        public void m4390a(View view, ViewGroup.LayoutParams layoutParams) {
            ReflectionUtils.m4438a(view, f34785b, layoutParams);
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(16)
    /* renamed from: com.transitionseverywhere.utils.n$b */
    /* loaded from: classes2.dex */
    static class C6914b extends C6913a {
        C6914b() {
        }

        @Override // com.transitionseverywhere.utils.C6912n.C6913a
        /* renamed from: b */
        public void mo4389b(View view, boolean z) {
            view.setHasTransientState(z);
        }

        @Override // com.transitionseverywhere.utils.C6912n.C6913a
        /* renamed from: h */
        public boolean mo4388h(View view) {
            return view.hasTransientState();
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(17)
    /* renamed from: com.transitionseverywhere.utils.n$c */
    /* loaded from: classes2.dex */
    static class C6915c extends C6914b {
        C6915c() {
        }

        @Override // com.transitionseverywhere.utils.C6912n.C6913a
        /* renamed from: g */
        public boolean mo4387g(View view) {
            return view != null && view.getLayoutDirection() == 1;
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(18)
    /* renamed from: com.transitionseverywhere.utils.n$d */
    /* loaded from: classes2.dex */
    static class C6916d extends C6915c {
        C6916d() {
        }

        @Override // com.transitionseverywhere.utils.C6912n.C6913a
        /* renamed from: a */
        public void mo4386a(View view, Rect rect) {
            view.setClipBounds(rect);
        }

        @Override // com.transitionseverywhere.utils.C6912n.C6913a
        /* renamed from: b */
        public Rect mo4385b(View view) {
            return view.getClipBounds();
        }

        @Override // com.transitionseverywhere.utils.C6912n.C6913a
        /* renamed from: f */
        public Object mo4384f(View view) {
            return view.getWindowId();
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(19)
    /* renamed from: com.transitionseverywhere.utils.n$e */
    /* loaded from: classes2.dex */
    static class C6917e extends C6916d {
        @Override // com.transitionseverywhere.utils.C6912n.C6913a
        /* renamed from: a */
        public boolean mo4383a(View view, boolean z) {
            return view.isLaidOut();
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 22) {
            f34783a = new ViewUtilsLollipopMr1();
        } else if (i >= 21) {
            f34783a = new C6918o();
        } else if (i >= 19) {
            f34783a = new C6917e();
        } else if (i >= 18) {
            f34783a = new C6916d();
        } else if (i >= 17) {
            f34783a = new C6915c();
        } else if (i >= 16) {
            f34783a = new C6914b();
        } else {
            f34783a = new C6913a();
        }
    }

    /* renamed from: a */
    public static float m4412a(View view) {
        return f34783a.m4392a(view);
    }

    /* renamed from: a */
    public static boolean m4403a(View view, boolean z) {
        return f34783a.mo4383a(view, z);
    }

    /* renamed from: a */
    public static void m4407a(View view, Rect rect) {
        f34783a.mo4386a(view, rect);
    }

    /* renamed from: b */
    public static Rect m4402b(View view) {
        return f34783a.mo4385b(view);
    }

    /* renamed from: a */
    public static void m4404a(View view, String str) {
        f34783a.mo4379a(view, str);
    }

    /* renamed from: c */
    public static String m4399c(View view) {
        return f34783a.mo4377c(view);
    }

    /* renamed from: d */
    public static float m4397d(View view) {
        return f34783a.mo4375d(view);
    }

    /* renamed from: a */
    public static void m4411a(View view, float f) {
        f34783a.mo4382a(view, f);
    }

    /* renamed from: a */
    public static void m4408a(View view, Matrix matrix) {
        f34783a.mo4381a(view, matrix);
    }

    /* renamed from: b */
    public static void m4401b(View view, Matrix matrix) {
        f34783a.mo4378b(view, matrix);
    }

    /* renamed from: c */
    public static void m4398c(View view, Matrix matrix) {
        f34783a.mo4376c(view, matrix);
    }

    /* renamed from: a */
    public static View m4405a(View view, ViewGroup viewGroup, Matrix matrix) {
        return f34783a.mo4380a(view, viewGroup, matrix);
    }

    /* renamed from: e */
    public static void m4396e(View view) {
        f34783a.mo4374e(view);
    }

    /* renamed from: f */
    public static Object m4395f(View view) {
        return f34783a.mo4384f(view);
    }

    /* renamed from: g */
    public static boolean m4394g(View view) {
        return f34783a.mo4387g(view);
    }

    /* renamed from: h */
    public static boolean m4393h(View view) {
        return f34783a.mo4388h(view);
    }

    /* renamed from: b */
    public static void m4400b(View view, boolean z) {
        f34783a.mo4389b(view, z);
    }

    /* renamed from: a */
    public static void m4410a(View view, int i) {
        f34783a.m4391a(view, i);
    }

    /* renamed from: a */
    public static void m4409a(View view, int i, int i2, int i3, int i4) {
        if (view != null) {
            f34783a.mo4373a(view, i, i2, i3, i4);
        }
    }

    /* renamed from: a */
    public static void m4406a(View view, ViewGroup.LayoutParams layoutParams) {
        f34783a.m4390a(view, layoutParams);
    }
}
