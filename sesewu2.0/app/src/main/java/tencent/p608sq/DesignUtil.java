package tencent.p608sq;

import com.google.android.material.appbar.AppBarLayout;
import tencent.p546qq.CoordinatorLayoutListener;
import tencent.p639tq.RefreshContentWrapper;

/* renamed from: tencent.sq.a */
/* loaded from: classes.dex */
public final class DesignUtil implements AppBarLayout.AbstractC0343d {

    /* renamed from: a */
    public final /* synthetic */ CoordinatorLayoutListener f20401a;

    public DesignUtil(CoordinatorLayoutListener aVar) {
        this.f20401a = aVar;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.AbstractC0341b
    /* renamed from: a */
    public void mo3445a(AppBarLayout appBarLayout, int i) {
        CoordinatorLayoutListener aVar = this.f20401a;
        boolean z = true;
        boolean z2 = i >= 0;
        if (appBarLayout.getTotalScrollRange() + i > 0) {
            z = false;
        }
        RefreshContentWrapper aVar2 = (RefreshContentWrapper) aVar;
        aVar2.f20882g = z2;
        aVar2.f20883h = z;
    }
}
