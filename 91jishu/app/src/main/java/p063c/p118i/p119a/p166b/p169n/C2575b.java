package p063c.p118i.p119a.p166b.p169n;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.internal.C4870h;
import p063c.p118i.p119a.p166b.p169n.C2571a;

/* renamed from: c.i.a.b.n.b */
/* loaded from: classes.dex */
public class C2575b {

    /* renamed from: a */
    public static final boolean f11786a;

    static {
        f11786a = Build.VERSION.SDK_INT < 18;
    }

    /* renamed from: a */
    public static void m16685a(C2571a c2571a, View view, FrameLayout frameLayout) {
        m16681e(c2571a, view, frameLayout);
        if (c2571a.m16726i() != null) {
            c2571a.m16726i().setForeground(c2571a);
        } else if (f11786a) {
            throw new IllegalArgumentException("Trying to reference null customBadgeParent");
        } else {
            view.getOverlay().add(c2571a);
        }
    }

    /* renamed from: b */
    public static SparseArray<C2571a> m16684b(Context context, C4870h c4870h) {
        SparseArray<C2571a> sparseArray = new SparseArray<>(c4870h.size());
        for (int i = 0; i < c4870h.size(); i++) {
            int keyAt = c4870h.keyAt(i);
            C2571a.C2573b c2573b = (C2571a.C2573b) c4870h.valueAt(i);
            if (c2573b == null) {
                throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
            }
            sparseArray.put(keyAt, C2571a.m16730e(context, c2573b));
        }
        return sparseArray;
    }

    /* renamed from: c */
    public static C4870h m16683c(SparseArray<C2571a> sparseArray) {
        C4870h c4870h = new C4870h();
        for (int i = 0; i < sparseArray.size(); i++) {
            int keyAt = sparseArray.keyAt(i);
            C2571a valueAt = sparseArray.valueAt(i);
            if (valueAt == null) {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
            c4870h.put(keyAt, valueAt.m16723l());
        }
        return c4870h;
    }

    /* renamed from: d */
    public static void m16682d(C2571a c2571a, View view) {
        if (c2571a == null) {
            return;
        }
        if (f11786a || c2571a.m16726i() != null) {
            c2571a.m16726i().setForeground(null);
        } else {
            view.getOverlay().remove(c2571a);
        }
    }

    /* renamed from: e */
    public static void m16681e(C2571a c2571a, View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        c2571a.setBounds(rect);
        c2571a.m16736C(view, frameLayout);
    }

    /* renamed from: f */
    public static void m16680f(Rect rect, float f, float f2, float f3, float f4) {
        rect.set((int) (f - f3), (int) (f2 - f4), (int) (f + f3), (int) (f2 + f4));
    }
}
