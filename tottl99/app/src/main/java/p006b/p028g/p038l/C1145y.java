package p006b.p028g.p038l;

import android.os.Build;
import android.view.ViewGroup;
import p006b.p028g.C0997b;

/* renamed from: b.g.l.y */
/* loaded from: classes.dex */
public final class C1145y {
    /* renamed from: a */
    public static boolean m6388a(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 21) {
            return viewGroup.isTransitionGroup();
        }
        Boolean bool = (Boolean) viewGroup.getTag(C0997b.f5432M);
        return ((bool == null || !bool.booleanValue()) && viewGroup.getBackground() == null && C1132w.m6265J(viewGroup) == null) ? false : true;
    }
}
