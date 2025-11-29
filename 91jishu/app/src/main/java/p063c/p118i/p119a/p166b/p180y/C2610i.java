package p063c.p118i.p119a.p166b.p180y;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.C4889s;

/* renamed from: c.i.a.b.y.i */
/* loaded from: classes.dex */
public class C2610i {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2602d m16544a(int i) {
        return i != 0 ? i != 1 ? m16543b() : new C2603e() : new C2613l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C2602d m16543b() {
        return new C2613l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C2604f m16542c() {
        return new C2604f();
    }

    /* renamed from: d */
    public static void m16541d(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof C2606h) {
            ((C2606h) background).m16586Z(f);
        }
    }

    /* renamed from: e */
    public static void m16540e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof C2606h) {
            m16539f(view, (C2606h) background);
        }
    }

    /* renamed from: f */
    public static void m16539f(View view, C2606h c2606h) {
        if (c2606h.m16594R()) {
            c2606h.m16577e0(C4889s.m9288g(view));
        }
    }
}
