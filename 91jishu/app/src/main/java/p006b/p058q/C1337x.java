package p006b.p058q;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;

/* renamed from: b.q.x */
/* loaded from: classes.dex */
class C1337x {

    /* renamed from: a */
    private static boolean f6307a = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC1336w m20954a(ViewGroup viewGroup) {
        return Build.VERSION.SDK_INT >= 18 ? new C1335v(viewGroup) : C1334u.m20957g(viewGroup);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    private static void m20953b(ViewGroup viewGroup, boolean z) {
        if (f6307a) {
            try {
                viewGroup.suppressLayout(z);
            } catch (NoSuchMethodError unused) {
                f6307a = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m20952c(ViewGroup viewGroup, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            viewGroup.suppressLayout(z);
        } else if (i >= 18) {
            m20953b(viewGroup, z);
        } else {
            C1338y.m20950b(viewGroup, z);
        }
    }
}
