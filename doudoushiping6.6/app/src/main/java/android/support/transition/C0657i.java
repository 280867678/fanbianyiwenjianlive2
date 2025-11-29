package android.support.transition;

import android.graphics.Matrix;
import android.os.Build;
import android.support.transition.AbstractC0655h;
import android.support.transition.C0652g;
import android.support.transition.GhostViewApi14;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: android.support.transition.i */
/* loaded from: classes3.dex */
class C0657i {

    /* renamed from: a */
    private static final AbstractC0655h.AbstractC0656a f2710a;

    C0657i() {
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f2710a = new C0652g.C0654a();
        } else {
            f2710a = new GhostViewApi14.C0567a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC0655h m70557a(View view, ViewGroup viewGroup, Matrix matrix) {
        return f2710a.mo70559a(view, viewGroup, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m70558a(View view) {
        f2710a.mo70560a(view);
    }
}
