package e.r.a.a.c;

import android.graphics.PointF;
import android.view.View;
import e.r.a.a.a.k;

/* compiled from: ScrollBoundaryDeciderAdapter.java */
/* loaded from: classes.dex */
public class b implements k {

    /* renamed from: a  reason: collision with root package name */
    public PointF f11638a;

    /* renamed from: b  reason: collision with root package name */
    public k f11639b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f11640c = true;

    @Override // e.r.a.a.a.k
    public boolean canLoadMore(View view) {
        k kVar = this.f11639b;
        if (kVar != null) {
            return kVar.canLoadMore(view);
        }
        return e.r.a.a.f.b.a(view, this.f11638a, this.f11640c);
    }

    @Override // e.r.a.a.a.k
    public boolean canRefresh(View view) {
        k kVar = this.f11639b;
        if (kVar != null) {
            return kVar.canRefresh(view);
        }
        return e.r.a.a.f.b.a(view, this.f11638a);
    }
}
