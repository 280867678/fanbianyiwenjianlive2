package p067e.p471v.p472g;

import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.transitionseverywhere.R$id;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

@TargetApi(14)
/* renamed from: e.v.g.k */
/* loaded from: classes2.dex */
public class ViewUtils {

    /* renamed from: a */
    public static final C6097a f20460a;

    /* compiled from: ViewUtils.java */
    @TargetApi(16)
    /* renamed from: e.v.g.k$b */
    /* loaded from: classes2.dex */
    public static class C6098b extends C6097a {
        @Override // p067e.p471v.p472g.ViewUtils.C6097a
        /* renamed from: b */
        public void mo850b(View view, boolean z) {
            view.setHasTransientState(z);
        }

        @Override // p067e.p471v.p472g.ViewUtils.C6097a
        /* renamed from: d */
        public boolean mo849d(View view) {
            return view.hasTransientState();
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(17)
    /* renamed from: e.v.g.k$c */
    /* loaded from: classes2.dex */
    public static class C6099c extends C6098b {
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(18)
    /* renamed from: e.v.g.k$d */
    /* loaded from: classes2.dex */
    public static class C6100d extends C6099c {
        @Override // p067e.p471v.p472g.ViewUtils.C6097a
        /* renamed from: a */
        public void mo847a(View view, Rect rect) {
            view.setClipBounds(rect);
        }

        @Override // p067e.p471v.p472g.ViewUtils.C6097a
        /* renamed from: c */
        public Object mo846c(View view) {
            return view.getWindowId();
        }

        @Override // p067e.p471v.p472g.ViewUtils.C6097a
        /* renamed from: a */
        public Rect mo848a(View view) {
            return view.getClipBounds();
        }
    }

    /* compiled from: ViewUtils.java */
    @TargetApi(19)
    /* renamed from: e.v.g.k$e */
    /* loaded from: classes2.dex */
    public static class C6101e extends C6100d {
        @Override // p067e.p471v.p472g.ViewUtils.C6097a
        /* renamed from: a */
        public boolean mo845a(View view, boolean z) {
            return view.isLaidOut();
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 22) {
            f20460a = new ViewUtilsLollipopMr1();
        } else if (i >= 21) {
            f20460a = new ViewUtilsLollipop();
        } else if (i >= 19) {
            f20460a = new C6101e();
        } else if (i >= 18) {
            f20460a = new C6100d();
        } else if (i >= 17) {
            f20460a = new C6099c();
        } else if (i >= 16) {
            f20460a = new C6098b();
        } else {
            f20460a = new C6097a();
        }
    }

    /* renamed from: a */
    public static boolean m858a(View view, boolean z) {
        return f20460a.mo845a(view, z);
    }

    /* renamed from: b */
    public static String m857b(View view) {
        return f20460a.mo843b(view);
    }

    /* renamed from: c */
    public static Object m854c(View view) {
        return f20460a.mo846c(view);
    }

    /* renamed from: d */
    public static boolean m853d(View view) {
        return f20460a.mo849d(view);
    }

    /* compiled from: ViewUtils.java */
    /* renamed from: e.v.g.k$a */
    /* loaded from: classes2.dex */
    public static class C6097a {

        /* renamed from: a */
        public static final Field f20461a = ReflectionUtils.m889a(View.class, "mViewFlags");

        /* renamed from: b */
        public static final Field f20462b = ReflectionUtils.m889a(View.class, "mLayoutParams");

        /* renamed from: c */
        public static final Method f20463c;

        static {
            Class cls = Integer.TYPE;
            f20463c = ReflectionUtils.m880b(View.class, "setFrame", cls, cls, cls, cls);
        }

        /* renamed from: a */
        public Rect mo848a(View view) {
            return null;
        }

        /* renamed from: a */
        public void m852a(View view, int i) {
            ReflectionUtils.m882a(view, f20461a, Integer.valueOf(i | (((Integer) ReflectionUtils.m887a((Object) view, (Object) 0, f20461a)).intValue() & (-13))));
        }

        /* renamed from: a */
        public void mo844a(View view, Matrix matrix) {
        }

        /* renamed from: a */
        public void mo847a(View view, Rect rect) {
        }

        /* renamed from: a */
        public boolean mo845a(View view, boolean z) {
            return z;
        }

        /* renamed from: b */
        public String mo843b(View view) {
            return (String) view.getTag(R$id.transitionName);
        }

        /* renamed from: b */
        public void mo842b(View view, Matrix matrix) {
        }

        /* renamed from: b */
        public void mo850b(View view, boolean z) {
        }

        /* renamed from: c */
        public Object mo846c(View view) {
            return null;
        }

        /* renamed from: d */
        public boolean mo849d(View view) {
            return false;
        }

        /* renamed from: a */
        public void mo841a(View view, int i, int i2, int i3, int i4) {
            ReflectionUtils.m884a(view, null, f20463c, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        }

        /* renamed from: a */
        public void m851a(View view, ViewGroup.LayoutParams layoutParams) {
            ReflectionUtils.m882a(view, f20462b, layoutParams);
        }
    }

    /* renamed from: a */
    public static void m860a(View view, Rect rect) {
        f20460a.mo847a(view, rect);
    }

    /* renamed from: b */
    public static void m856b(View view, Matrix matrix) {
        f20460a.mo842b(view, matrix);
    }

    /* renamed from: a */
    public static Rect m864a(View view) {
        return f20460a.mo848a(view);
    }

    /* renamed from: b */
    public static void m855b(View view, boolean z) {
        f20460a.mo850b(view, z);
    }

    /* renamed from: a */
    public static void m861a(View view, Matrix matrix) {
        f20460a.mo844a(view, matrix);
    }

    /* renamed from: a */
    public static void m863a(View view, int i) {
        f20460a.m852a(view, i);
    }

    /* renamed from: a */
    public static void m862a(View view, int i, int i2, int i3, int i4) {
        if (view != null) {
            f20460a.mo841a(view, i, i2, i3, i4);
        }
    }

    /* renamed from: a */
    public static void m859a(View view, ViewGroup.LayoutParams layoutParams) {
        f20460a.m851a(view, layoutParams);
    }
}
