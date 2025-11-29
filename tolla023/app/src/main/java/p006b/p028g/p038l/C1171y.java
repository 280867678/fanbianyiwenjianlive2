package p006b.p028g.p038l;

import android.os.Build;
import android.view.ViewGroup;
import p006b.p028g.C1023b;

/* renamed from: b.g.l.y */
/* loaded from: classes.dex */
public final class C1171y {
    /* renamed from: a */
    public static boolean m22514a(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 21) {
            return viewGroup.isTransitionGroup();
        }
        Boolean bool = (Boolean) viewGroup.getTag(C1023b.f5423M);
        return ((bool == null || !bool.booleanValue()) && viewGroup.getBackground() == null && C1158w.m22628J(viewGroup) == null) ? false : true;
    }
}
