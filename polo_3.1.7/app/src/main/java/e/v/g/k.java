package e.v.g;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.R$id;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: ViewUtils.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public static final a f14197a;

    /* compiled from: ViewUtils.java */
    @TargetApi(16)
    /* loaded from: classes2.dex */
    public static class b extends a {
        @Override // e.v.g.k.a
        public void b(View view, boolean z) {
            view.setHasTransientState(z);
        }

        @Override // e.v.g.k.a
        public boolean d(View view) {
            return view.hasTransientState();
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(17)
    /* loaded from: classes2.dex */
    public static class c extends b {
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(18)
    /* loaded from: classes2.dex */
    public static class d extends c {
        @Override // e.v.g.k.a
        public void a(View view, Rect rect) {
            view.setClipBounds(rect);
        }

        @Override // e.v.g.k.a
        public Object c(View view) {
            return view.getWindowId();
        }

        @Override // e.v.g.k.a
        public Rect a(View view) {
            return view.getClipBounds();
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(19)
    /* loaded from: classes2.dex */
    public static class e extends d {
        @Override // e.v.g.k.a
        public boolean a(View view, boolean z) {
            return view.isLaidOut();
        }
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 22) {
            f14197a = new m();
        } else if (i2 >= 21) {
            f14197a = new l();
        } else if (i2 >= 19) {
            f14197a = new e();
        } else if (i2 >= 18) {
            f14197a = new d();
        } else if (i2 >= 17) {
            f14197a = new c();
        } else if (i2 >= 16) {
            f14197a = new b();
        } else {
            f14197a = new a();
        }
    }

    public static boolean a(View view, boolean z) {
        return f14197a.a(view, z);
    }

    public static String b(View view) {
        return f14197a.b(view);
    }

    public static Object c(View view) {
        return f14197a.c(view);
    }

    public static boolean d(View view) {
        return f14197a.d(view);
    }

    /* compiled from: ViewUtils.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final Field f14198a = g.a(View.class, "mViewFlags");

        /* renamed from: b  reason: collision with root package name */
        public static final Field f14199b = g.a(View.class, "mLayoutParams");

        /* renamed from: c  reason: collision with root package name */
        public static final Method f14200c;

        static {
            Class cls = Integer.TYPE;
            f14200c = g.b(View.class, "setFrame", cls, cls, cls, cls);
        }

        public Rect a(View view) {
            return null;
        }

        public void a(View view, int i2) {
            g.a(view, f14198a, Integer.valueOf(i2 | (((Integer) g.a((Object) view, (Object) 0, f14198a)).intValue() & (-13))));
        }

        public void a(View view, Matrix matrix) {
        }

        public void a(View view, Rect rect) {
        }

        public boolean a(View view, boolean z) {
            return z;
        }

        public String b(View view) {
            return (String) view.getTag(R$id.transitionName);
        }

        public void b(View view, Matrix matrix) {
        }

        public void b(View view, boolean z) {
        }

        public Object c(View view) {
            return null;
        }

        public boolean d(View view) {
            return false;
        }

        public void a(View view, int i2, int i3, int i4, int i5) {
            g.a(view, null, f14200c, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
        }

        public void a(View view, ViewGroup.LayoutParams layoutParams) {
            g.a(view, f14199b, layoutParams);
        }
    }

    public static void a(View view, Rect rect) {
        f14197a.a(view, rect);
    }

    public static void b(View view, Matrix matrix) {
        f14197a.b(view, matrix);
    }

    public static Rect a(View view) {
        return f14197a.a(view);
    }

    public static void b(View view, boolean z) {
        f14197a.b(view, z);
    }

    public static void a(View view, Matrix matrix) {
        f14197a.a(view, matrix);
    }

    public static void a(View view, int i2) {
        f14197a.a(view, i2);
    }

    public static void a(View view, int i2, int i3, int i4, int i5) {
        if (view != null) {
            f14197a.a(view, i2, i3, i4, i5);
        }
    }

    public static void a(View view, ViewGroup.LayoutParams layoutParams) {
        f14197a.a(view, layoutParams);
    }
}
