package android.support.transition;

import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.view.ViewGroup;

/* renamed from: android.support.transition.an */
/* loaded from: classes3.dex */
class C0626an {

    /* renamed from: a */
    private static final AbstractC0630aq f2659a;

    C0626an() {
    }

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            f2659a = new C0629ap();
        } else {
            f2659a = new C0627ao();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC0625am m70622a(@AbstractC0208af ViewGroup viewGroup) {
        return f2659a.mo70618a(viewGroup);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m70621a(@AbstractC0208af ViewGroup viewGroup, boolean z) {
        f2659a.mo70617a(viewGroup, z);
    }
}
