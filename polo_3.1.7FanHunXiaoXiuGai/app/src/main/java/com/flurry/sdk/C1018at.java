package com.flurry.sdk;

import android.annotation.SuppressLint;
import android.location.Location;
import android.location.LocationManager;

/* renamed from: com.flurry.sdk.at */
/* loaded from: classes.dex */
public final class C1018at extends C1409m<C1017as> {

    /* renamed from: e */
    public Location f2282e;

    /* renamed from: f */
    public C1418q f2283f;

    /* renamed from: a */
    public boolean f2279a = true;

    /* renamed from: d */
    public boolean f2281d = false;

    /* renamed from: b */
    public AbstractC1416o<C1422r> f2280b = new AbstractC1416o<C1422r>() { // from class: com.flurry.sdk.at.1
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* synthetic */ void mo19294a(C1422r rVar) {
            if (rVar.f3214b == EnumC1417p.FOREGROUND) {
                C1018at.this.refresh();
            }
        }
    };

    public C1018at(C1418q qVar) {
        super("LocationProvider");
        this.f2283f = qVar;
        this.f2283f.subscribe(this.f2280b);
    }

    @Override // com.flurry.sdk.C1409m
    public final void destroy() {
        super.destroy();
        this.f2283f.unsubscribe(this.f2280b);
    }

    @Override // com.flurry.sdk.C1409m
    public final void refresh() {
        Location a = m19849a();
        if (a != null) {
            this.f2282e = a;
        }
        notifyObservers(new C1017as(this.f2279a, this.f2281d, this.f2282e));
    }

    @Override // com.flurry.sdk.C1409m
    public final void subscribe(final AbstractC1416o<C1017as> oVar) {
        super.subscribe(oVar);
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.at.2
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() {
                Location a = C1018at.this.m19849a();
                if (a != null) {
                    C1018at.this.f2282e = a;
                }
                oVar.mo19294a(new C1017as(C1018at.this.f2279a, C1018at.this.f2281d, C1018at.this.f2282e));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public Location m19849a() {
        if (!this.f2279a) {
            return null;
        }
        if (C1240fd.m19460a() || C1240fd.m19458b()) {
            String str = C1240fd.m19460a() ? "passive" : "network";
            this.f2281d = true;
            LocationManager locationManager = (LocationManager) C1038b.m19815a().getSystemService("location");
            if (locationManager != null) {
                return locationManager.getLastKnownLocation(str);
            }
            return null;
        }
        this.f2281d = false;
        return null;
    }
}
