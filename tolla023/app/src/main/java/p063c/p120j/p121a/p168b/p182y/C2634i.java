package p063c.p120j.p121a.p168b.p182y;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.C4962s;

/* renamed from: c.j.a.b.y.i */
/* loaded from: classes.dex */
public class C2634i {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2626d m17551a(int i) {
        return i != 0 ? i != 1 ? m17550b() : new C2627e() : new C2637l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C2626d m17550b() {
        return new C2637l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C2628f m17549c() {
        return new C2628f();
    }

    /* renamed from: d */
    public static void m17548d(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof C2630h) {
            ((C2630h) background).m17593Z(f);
        }
    }

    /* renamed from: e */
    public static void m17547e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof C2630h) {
            m17546f(view, (C2630h) background);
        }
    }

    /* renamed from: f */
    public static void m17546f(View view, C2630h c2630h) {
        if (c2630h.m17601R()) {
            c2630h.m17584e0(C4962s.m10198g(view));
        }
    }
}
