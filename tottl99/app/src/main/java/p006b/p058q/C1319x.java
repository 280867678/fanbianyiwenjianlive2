package p006b.p058q;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;

/* renamed from: b.q.x */
/* loaded from: classes.dex */
class C1319x {

    /* renamed from: a */
    private static boolean f6301a = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC1318w m7070a(ViewGroup viewGroup) {
        return Build.VERSION.SDK_INT >= 18 ? new C1317v(viewGroup) : C1316u.m7061g(viewGroup);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    private static void m7071b(ViewGroup viewGroup, boolean z) {
        if (f6301a) {
            try {
                viewGroup.suppressLayout(z);
            } catch (NoSuchMethodError unused) {
                f6301a = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m7072c(ViewGroup viewGroup, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            viewGroup.suppressLayout(z);
        } else if (i >= 18) {
            m7071b(viewGroup, z);
        } else {
            C1320y.m7074b(viewGroup, z);
        }
    }
}
