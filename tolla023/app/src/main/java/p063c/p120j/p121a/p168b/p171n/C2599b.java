package p063c.p120j.p121a.p168b.p171n;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.internal.C4943h;
import p063c.p120j.p121a.p168b.p171n.C2595a;

/* renamed from: c.j.a.b.n.b */
/* loaded from: classes.dex */
public class C2599b {

    /* renamed from: a */
    public static final boolean f11814a;

    static {
        f11814a = Build.VERSION.SDK_INT < 18;
    }

    /* renamed from: a */
    public static void m17692a(C2595a c2595a, View view, FrameLayout frameLayout) {
        m17688e(c2595a, view, frameLayout);
        if (c2595a.m17733i() != null) {
            c2595a.m17733i().setForeground(c2595a);
        } else if (f11814a) {
            throw new IllegalArgumentException("Trying to reference null customBadgeParent");
        } else {
            view.getOverlay().add(c2595a);
        }
    }

    /* renamed from: b */
    public static SparseArray<C2595a> m17691b(Context context, C4943h c4943h) {
        SparseArray<C2595a> sparseArray = new SparseArray<>(c4943h.size());
        for (int i = 0; i < c4943h.size(); i++) {
            int keyAt = c4943h.keyAt(i);
            C2595a.C2597b c2597b = (C2595a.C2597b) c4943h.valueAt(i);
            if (c2597b == null) {
                throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
            }
            sparseArray.put(keyAt, C2595a.m17737e(context, c2597b));
        }
        return sparseArray;
    }

    /* renamed from: c */
    public static C4943h m17690c(SparseArray<C2595a> sparseArray) {
        C4943h c4943h = new C4943h();
        for (int i = 0; i < sparseArray.size(); i++) {
            int keyAt = sparseArray.keyAt(i);
            C2595a valueAt = sparseArray.valueAt(i);
            if (valueAt == null) {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
            c4943h.put(keyAt, valueAt.m17730l());
        }
        return c4943h;
    }

    /* renamed from: d */
    public static void m17689d(C2595a c2595a, View view) {
        if (c2595a == null) {
            return;
        }
        if (f11814a || c2595a.m17733i() != null) {
            c2595a.m17733i().setForeground(null);
        } else {
            view.getOverlay().remove(c2595a);
        }
    }

    /* renamed from: e */
    public static void m17688e(C2595a c2595a, View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        c2595a.setBounds(rect);
        c2595a.m17743C(view, frameLayout);
    }

    /* renamed from: f */
    public static void m17687f(Rect rect, float f, float f2, float f3, float f4) {
        rect.set((int) (f - f3), (int) (f2 - f4), (int) (f + f3), (int) (f2 + f4));
    }
}
