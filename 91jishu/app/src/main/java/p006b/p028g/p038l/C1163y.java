package p006b.p028g.p038l;

import android.os.Build;
import android.view.ViewGroup;
import p006b.p028g.C1015b;

/* renamed from: b.g.l.y */
/* loaded from: classes.dex */
public final class C1163y {
    /* renamed from: a */
    public static boolean m21469a(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 21) {
            return viewGroup.isTransitionGroup();
        }
        Boolean bool = (Boolean) viewGroup.getTag(C1015b.f5438M);
        return ((bool == null || !bool.booleanValue()) && viewGroup.getBackground() == null && C1150w.m21583J(viewGroup) == null) ? false : true;
    }
}
