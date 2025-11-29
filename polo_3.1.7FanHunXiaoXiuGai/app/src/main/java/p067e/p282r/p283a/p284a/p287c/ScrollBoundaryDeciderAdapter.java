package p067e.p282r.p283a.p284a.p287c;

import android.graphics.PointF;
import android.view.View;
import p067e.p282r.p283a.p284a.p285a.ScrollBoundaryDecider;
import p067e.p282r.p283a.p284a.p290f.SmartUtil;

/* renamed from: e.r.a.a.c.b */
/* loaded from: classes.dex */
public class ScrollBoundaryDeciderAdapter implements ScrollBoundaryDecider {

    /* renamed from: a */
    public PointF f17393a;

    /* renamed from: b */
    public ScrollBoundaryDecider f17394b;

    /* renamed from: c */
    public boolean f17395c = true;

    @Override // p067e.p282r.p283a.p284a.p285a.ScrollBoundaryDecider
    public boolean canLoadMore(View view) {
        ScrollBoundaryDecider kVar = this.f17394b;
        if (kVar != null) {
            return kVar.canLoadMore(view);
        }
        return SmartUtil.m4713a(view, this.f17393a, this.f17395c);
    }

    @Override // p067e.p282r.p283a.p284a.p285a.ScrollBoundaryDecider
    public boolean canRefresh(View view) {
        ScrollBoundaryDecider kVar = this.f17394b;
        if (kVar != null) {
            return kVar.canRefresh(view);
        }
        return SmartUtil.m4714a(view, this.f17393a);
    }
}
