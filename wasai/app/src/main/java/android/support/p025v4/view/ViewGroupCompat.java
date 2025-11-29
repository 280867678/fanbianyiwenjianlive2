package android.support.p025v4.view;

import android.os.Build;
import android.support.p008a.R;
import android.view.ViewGroup;

/* renamed from: android.support.v4.view.x */
/* loaded from: classes.dex */
public final class ViewGroupCompat {
    /* renamed from: a */
    public static boolean m23634a(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT >= 21) {
            return viewGroup.isTransitionGroup();
        }
        Boolean bool = (Boolean) viewGroup.getTag(R.C0022c.tag_transition_group);
        return ((bool == null || !bool.booleanValue()) && viewGroup.getBackground() == null && ViewCompat.m23661m(viewGroup) == null) ? false : true;
    }
}
