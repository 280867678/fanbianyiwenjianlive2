package com.flurry.sdk;

import android.annotation.SuppressLint;
import android.location.Location;
import android.location.LocationManager;

/* loaded from: classes.dex */
public final class at extends m<as> {

    /* renamed from: e  reason: collision with root package name */
    public Location f1521e;

    /* renamed from: f  reason: collision with root package name */
    public q f1522f;

    /* renamed from: a  reason: collision with root package name */
    public boolean f1518a = true;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1520d = false;

    /* renamed from: b  reason: collision with root package name */
    public o<r> f1519b = new o<r>() { // from class: com.flurry.sdk.at.1
        @Override // com.flurry.sdk.o
        public final /* synthetic */ void a(r rVar) {
            if (rVar.f2346b == p.FOREGROUND) {
                at.this.refresh();
            }
        }
    };

    public at(q qVar) {
        super("LocationProvider");
        this.f1522f = qVar;
        this.f1522f.subscribe(this.f1519b);
    }

    @Override // com.flurry.sdk.m
    public final void destroy() {
        super.destroy();
        this.f1522f.unsubscribe(this.f1519b);
    }

    @Override // com.flurry.sdk.m
    public final void refresh() {
        Location a2 = a();
        if (a2 != null) {
            this.f1521e = a2;
        }
        notifyObservers(new as(this.f1518a, this.f1520d, this.f1521e));
    }

    @Override // com.flurry.sdk.m
    public final void subscribe(final o<as> oVar) {
        super.subscribe(oVar);
        runAsync(new eb() { // from class: com.flurry.sdk.at.2
            @Override // com.flurry.sdk.eb
            public final void a() {
                Location a2 = at.this.a();
                if (a2 != null) {
                    at.this.f1521e = a2;
                }
                oVar.a(new as(at.this.f1518a, at.this.f1520d, at.this.f1521e));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public Location a() {
        if (!this.f1518a) {
            return null;
        }
        if (fd.a() || fd.b()) {
            String str = fd.a() ? "passive" : "network";
            this.f1520d = true;
            LocationManager locationManager = (LocationManager) b.a().getSystemService("location");
            if (locationManager != null) {
                return locationManager.getLastKnownLocation(str);
            }
            return null;
        }
        this.f1520d = false;
        return null;
    }
}
