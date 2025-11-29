package p063c.p118i.p119a.p166b.p180y;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.C4865s;

/* renamed from: c.i.a.b.y.i */
/* loaded from: classes.dex */
public class C2592i {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C2584d m12894a(int i) {
        return i != 0 ? i != 1 ? m12895b() : new C2585e() : new C2595l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C2584d m12895b() {
        return new C2595l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static C2586f m12896c() {
        return new C2586f();
    }

    /* renamed from: d */
    public static void m12897d(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof C2588h) {
            ((C2588h) background).mo9302Z(f);
        }
    }

    /* renamed from: e */
    public static void m12898e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof C2588h) {
            m12899f(view, (C2588h) background);
        }
    }

    /* renamed from: f */
    public static void m12899f(View view, C2588h c2588h) {
        if (c2588h.mo9297R()) {
            c2588h.mo9307e0(C4865s.m21737g(view));
        }
    }
}
