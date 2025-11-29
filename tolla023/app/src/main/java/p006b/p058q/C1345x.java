package p006b.p058q;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;

/* renamed from: b.q.x */
/* loaded from: classes.dex */
class C1345x {

    /* renamed from: a */
    private static boolean f6294a = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC1344w m21999a(ViewGroup viewGroup) {
        return Build.VERSION.SDK_INT >= 18 ? new C1343v(viewGroup) : C1342u.m22002g(viewGroup);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    private static void m21998b(ViewGroup viewGroup, boolean z) {
        if (f6294a) {
            try {
                viewGroup.suppressLayout(z);
            } catch (NoSuchMethodError unused) {
                f6294a = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m21997c(ViewGroup viewGroup, boolean z) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            viewGroup.suppressLayout(z);
        } else if (i >= 18) {
            m21998b(viewGroup, z);
        } else {
            C1346y.m21995b(viewGroup, z);
        }
    }
}
