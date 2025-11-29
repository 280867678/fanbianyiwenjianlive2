package com.amap.api.p213a.p214a;

import android.location.Location;
import com.amap.api.maps.LocationSource;

/* renamed from: com.amap.api.a.a.fg */
/* loaded from: classes.dex */
class AMapOnLocationChangedListener implements LocationSource.OnLocationChangedListener {

    /* renamed from: a */
    Location f9637a;

    /* renamed from: b */
    private IAMapDelegate f9638b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AMapOnLocationChangedListener(IAMapDelegate lmVar) {
        this.f9638b = lmVar;
    }

    @Override // com.amap.api.maps.LocationSource.OnLocationChangedListener
    public void onLocationChanged(Location location) {
        this.f9637a = location;
        try {
            if (this.f9638b.isMyLocationEnabled()) {
                this.f9638b.mo13942a(location);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "AMapOnLocationChangedListener", "onLocationChanged");
            th.printStackTrace();
        }
    }
}
