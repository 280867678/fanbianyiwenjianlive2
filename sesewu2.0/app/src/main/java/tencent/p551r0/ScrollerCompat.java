package tencent.p551r0;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

@Deprecated
/* renamed from: tencent.r0.d */
/* loaded from: classes.dex */
public final class ScrollerCompat {

    /* renamed from: a */
    public OverScroller f18476a;

    public ScrollerCompat(Context context, Interpolator interpolator) {
        this.f18476a = interpolator != null ? new OverScroller(context, interpolator) : new OverScroller(context);
    }
}
