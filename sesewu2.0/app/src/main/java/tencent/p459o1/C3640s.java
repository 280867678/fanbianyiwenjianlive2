package tencent.p459o1;

import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;

/* compiled from: ViewUtils.java */
/* renamed from: tencent.o1.s */
/* loaded from: classes.dex */
public class C3640s {

    /* renamed from: a */
    public static final ViewUtilsBase f15405a;

    /* renamed from: b */
    public static final Property<View, Float> f15406b;

    /* compiled from: ViewUtils.java */
    /* renamed from: tencent.o1.s$a */
    /* loaded from: classes.dex */
    public static class C3641a extends Property<View, Float> {
        public C3641a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(View view) {
            return Float.valueOf(C3640s.m6447a(view));
        }

        @Override // android.util.Property
        public void set(View view, Float f) {
            float floatValue = f.floatValue();
            C3640s.f15405a.mo6441e(view, floatValue);
        }
    }

    /* compiled from: ViewUtils.java */
    /* renamed from: tencent.o1.s$b */
    /* loaded from: classes.dex */
    public static class C3642b extends Property<View, Rect> {
        public C3642b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Rect get(View view) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            return view.getClipBounds();
        }

        @Override // android.util.Property
        public void set(View view, Rect rect) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            view.setClipBounds(rect);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f15405a = new ViewUtilsApi29();
        } else {
            f15405a = new ViewUtilsApi23();
        }
        f15406b = new C3641a(Float.class, "translationAlpha");
        new C3642b(Rect.class, "clipBounds");
    }

    /* renamed from: a */
    public static float m6447a(View view) {
        return f15405a.mo6444b(view);
    }

    /* renamed from: b */
    public static void m6446b(View view, int i, int i2, int i3, int i4) {
        f15405a.mo6442d(view, i, i2, i3, i4);
    }
}
