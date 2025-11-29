package p063c.p118i.p119a.p166b.p169n;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.internal.C4846h;
import p063c.p118i.p119a.p166b.p169n.C2553a;

/* renamed from: c.i.a.b.n.b */
/* loaded from: classes.dex */
public class C2557b {

    /* renamed from: a */
    public static final boolean f11780a;

    static {
        f11780a = Build.VERSION.SDK_INT < 18;
    }

    /* renamed from: a */
    public static void m12731a(C2553a c2553a, View view, FrameLayout frameLayout) {
        m12735e(c2553a, view, frameLayout);
        if (c2553a.mo9210i() != null) {
            c2553a.mo9210i().setForeground(c2553a);
        } else if (f11780a) {
            throw new IllegalArgumentException("Trying to reference null customBadgeParent");
        } else {
            view.getOverlay().add(c2553a);
        }
    }

    /* renamed from: b */
    public static SparseArray<C2553a> m12732b(Context context, C4846h c4846h) {
        SparseArray<C2553a> sparseArray = new SparseArray<>(c4846h.size());
        for (int i = 0; i < c4846h.size(); i++) {
            int keyAt = c4846h.keyAt(i);
            C2553a.C2555b c2555b = (C2553a.C2555b) c4846h.valueAt(i);
            if (c2555b == null) {
                throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
            }
            sparseArray.put(keyAt, C2553a.m12684e(context, c2555b));
        }
        return sparseArray;
    }

    /* renamed from: c */
    public static C4846h m12733c(SparseArray<C2553a> sparseArray) {
        C4846h c4846h = new C4846h();
        for (int i = 0; i < sparseArray.size(); i++) {
            int keyAt = sparseArray.keyAt(i);
            C2553a valueAt = sparseArray.valueAt(i);
            if (valueAt == null) {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
            c4846h.put(keyAt, valueAt.mo9214l());
        }
        return c4846h;
    }

    /* renamed from: d */
    public static void m12734d(C2553a c2553a, View view) {
        if (c2553a == null) {
            return;
        }
        if (f11780a || c2553a.mo9210i() != null) {
            c2553a.mo9210i().setForeground(null);
        } else {
            view.getOverlay().remove(c2553a);
        }
    }

    /* renamed from: e */
    public static void m12735e(C2553a c2553a, View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        c2553a.setBounds(rect);
        c2553a.mo9203C(view, frameLayout);
    }

    /* renamed from: f */
    public static void m12736f(Rect rect, float f, float f2, float f3, float f4) {
        rect.set((int) (f - f3), (int) (f2 - f4), (int) (f + f3), (int) (f2 + f4));
    }
}
