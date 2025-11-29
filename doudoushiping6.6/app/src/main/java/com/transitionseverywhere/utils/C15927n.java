package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.C15837R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.n */
/* loaded from: classes5.dex */
public class C15927n {

    /* renamed from: a */
    private static final C15928a f49454a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.transitionseverywhere.utils.n$a */
    /* loaded from: classes5.dex */
    public static class C15928a {

        /* renamed from: c */
        private static final int f49457c = 12;

        /* renamed from: a */
        private static final Field f49455a = C15915j.m24849a(View.class, "mViewFlags");

        /* renamed from: b */
        private static final Field f49456b = C15915j.m24849a(View.class, "mLayoutParams");

        /* renamed from: d */
        private static final Method f49458d = C15915j.m24838b(View.class, "setFrame", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);

        /* renamed from: a */
        public View mo24782a(View view, ViewGroup viewGroup, Matrix matrix) {
            return null;
        }

        /* renamed from: a */
        public void mo24784a(View view, float f) {
        }

        /* renamed from: a */
        public void mo24783a(View view, Matrix matrix) {
        }

        /* renamed from: a */
        public void mo24788a(View view, Rect rect) {
        }

        /* renamed from: a */
        public boolean mo24785a(View view, boolean z) {
            return z;
        }

        /* renamed from: b */
        public Rect mo24787b(View view) {
            return null;
        }

        /* renamed from: b */
        public void mo24780b(View view, Matrix matrix) {
        }

        /* renamed from: b */
        public void mo24791b(View view, boolean z) {
        }

        /* renamed from: c */
        public void mo24778c(View view, Matrix matrix) {
        }

        /* renamed from: d */
        public float mo24777d(View view) {
            return 0.0f;
        }

        /* renamed from: e */
        public void mo24776e(View view) {
        }

        /* renamed from: f */
        public Object mo24786f(View view) {
            return null;
        }

        /* renamed from: g */
        public boolean mo24789g(View view) {
            return false;
        }

        /* renamed from: h */
        public boolean mo24790h(View view) {
            return false;
        }

        C15928a() {
        }

        /* renamed from: a */
        public float m24794a(View view) {
            return view.getAlpha();
        }

        /* renamed from: a */
        public void mo24781a(View view, String str) {
            view.setTag(C15837R.C15838id.transitionName, str);
        }

        /* renamed from: c */
        public String mo24779c(View view) {
            return (String) view.getTag(C15837R.C15838id.transitionName);
        }

        /* renamed from: a */
        public void m24793a(View view, int i) {
            C15915j.m24840a(view, f49455a, Integer.valueOf(i | (((Integer) C15915j.m24847a((Object) view, (Object) 0, f49455a)).intValue() & (-13))));
        }

        /* renamed from: a */
        public void mo24775a(View view, int i, int i2, int i3, int i4) {
            C15915j.m24842a(view, null, f49458d, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }

        /* renamed from: a */
        public void m24792a(View view, ViewGroup.LayoutParams layoutParams) {
            C15915j.m24840a(view, f49456b, layoutParams);
        }
    }

    @TargetApi(16)
    /* renamed from: com.transitionseverywhere.utils.n$b */
    /* loaded from: classes5.dex */
    static class C15929b extends C15928a {
        C15929b() {
        }

        @Override // com.transitionseverywhere.utils.C15927n.C15928a
        /* renamed from: b */
        public void mo24791b(View view, boolean z) {
            view.setHasTransientState(z);
        }

        @Override // com.transitionseverywhere.utils.C15927n.C15928a
        /* renamed from: h */
        public boolean mo24790h(View view) {
            return view.hasTransientState();
        }
    }

    @TargetApi(17)
    /* renamed from: com.transitionseverywhere.utils.n$c */
    /* loaded from: classes5.dex */
    static class C15930c extends C15929b {
        C15930c() {
        }

        @Override // com.transitionseverywhere.utils.C15927n.C15928a
        /* renamed from: g */
        public boolean mo24789g(View view) {
            return view != null && view.getLayoutDirection() == 1;
        }
    }

    @TargetApi(18)
    /* renamed from: com.transitionseverywhere.utils.n$d */
    /* loaded from: classes5.dex */
    static class C15931d extends C15930c {
        C15931d() {
        }

        @Override // com.transitionseverywhere.utils.C15927n.C15928a
        /* renamed from: a */
        public void mo24788a(View view, Rect rect) {
            view.setClipBounds(rect);
        }

        @Override // com.transitionseverywhere.utils.C15927n.C15928a
        /* renamed from: b */
        public Rect mo24787b(View view) {
            return view.getClipBounds();
        }

        @Override // com.transitionseverywhere.utils.C15927n.C15928a
        /* renamed from: f */
        public Object mo24786f(View view) {
            return view.getWindowId();
        }
    }

    @TargetApi(19)
    /* renamed from: com.transitionseverywhere.utils.n$e */
    /* loaded from: classes5.dex */
    static class C15932e extends C15931d {
        @Override // com.transitionseverywhere.utils.C15927n.C15928a
        /* renamed from: a */
        public boolean mo24785a(View view, boolean z) {
            return view.isLaidOut();
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 22) {
            f49454a = new C15934p();
        } else if (i >= 21) {
            f49454a = new C15933o();
        } else if (i >= 19) {
            f49454a = new C15932e();
        } else if (i >= 18) {
            f49454a = new C15931d();
        } else if (i >= 17) {
            f49454a = new C15930c();
        } else if (i >= 16) {
            f49454a = new C15929b();
        } else {
            f49454a = new C15928a();
        }
    }

    /* renamed from: a */
    public static float m24814a(View view) {
        return f49454a.m24794a(view);
    }

    /* renamed from: a */
    public static boolean m24805a(View view, boolean z) {
        return f49454a.mo24785a(view, z);
    }

    /* renamed from: a */
    public static void m24809a(View view, Rect rect) {
        f49454a.mo24788a(view, rect);
    }

    /* renamed from: b */
    public static Rect m24804b(View view) {
        return f49454a.mo24787b(view);
    }

    /* renamed from: a */
    public static void m24806a(View view, String str) {
        f49454a.mo24781a(view, str);
    }

    /* renamed from: c */
    public static String m24801c(View view) {
        return f49454a.mo24779c(view);
    }

    /* renamed from: d */
    public static float m24799d(View view) {
        return f49454a.mo24777d(view);
    }

    /* renamed from: a */
    public static void m24813a(View view, float f) {
        f49454a.mo24784a(view, f);
    }

    /* renamed from: a */
    public static void m24810a(View view, Matrix matrix) {
        f49454a.mo24783a(view, matrix);
    }

    /* renamed from: b */
    public static void m24803b(View view, Matrix matrix) {
        f49454a.mo24780b(view, matrix);
    }

    /* renamed from: c */
    public static void m24800c(View view, Matrix matrix) {
        f49454a.mo24778c(view, matrix);
    }

    /* renamed from: a */
    public static View m24807a(View view, ViewGroup viewGroup, Matrix matrix) {
        return f49454a.mo24782a(view, viewGroup, matrix);
    }

    /* renamed from: e */
    public static void m24798e(View view) {
        f49454a.mo24776e(view);
    }

    /* renamed from: f */
    public static Object m24797f(View view) {
        return f49454a.mo24786f(view);
    }

    /* renamed from: g */
    public static boolean m24796g(View view) {
        return f49454a.mo24789g(view);
    }

    /* renamed from: h */
    public static boolean m24795h(View view) {
        return f49454a.mo24790h(view);
    }

    /* renamed from: b */
    public static void m24802b(View view, boolean z) {
        f49454a.mo24791b(view, z);
    }

    /* renamed from: a */
    public static void m24812a(View view, int i) {
        f49454a.m24793a(view, i);
    }

    /* renamed from: a */
    public static void m24811a(View view, int i, int i2, int i3, int i4) {
        if (view != null) {
            f49454a.mo24775a(view, i, i2, i3, i4);
        }
    }

    /* renamed from: a */
    public static void m24808a(View view, ViewGroup.LayoutParams layoutParams) {
        f49454a.m24792a(view, layoutParams);
    }
}
