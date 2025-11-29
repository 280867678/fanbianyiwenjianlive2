package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Bundle;
import com.amap.api.maps.LocationSource;
import com.amap.api.maps.model.MyLocationStyle;
import com.autonavi.amap.mapcore.Inner_3dMap_location;
import com.autonavi.amap.mapcore.Inner_3dMap_locationListener;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption;

/* renamed from: com.amap.api.a.a.z */
/* loaded from: classes.dex */
public class AMapLocationSource implements LocationSource, Inner_3dMap_locationListener {

    /* renamed from: d */
    private LocationSource.OnLocationChangedListener f10942d;

    /* renamed from: e */
    private AMapLocationClient f10943e;

    /* renamed from: f */
    private Inner_3dMap_locationOption f10944f;

    /* renamed from: g */
    private Context f10945g;

    /* renamed from: c */
    private Bundle f10941c = null;

    /* renamed from: a */
    boolean f10939a = false;

    /* renamed from: b */
    long f10940b = 2000;

    public AMapLocationSource(Context context) {
        this.f10945g = context;
    }

    @Override // com.amap.api.maps.LocationSource
    public void activate(LocationSource.OnLocationChangedListener onLocationChangedListener) {
        this.f10942d = onLocationChangedListener;
        if (this.f10943e == null) {
            this.f10943e = new AMapLocationClient(this.f10945g);
            this.f10944f = new Inner_3dMap_locationOption();
            this.f10943e.m15172a(this);
            this.f10944f.setInterval(this.f10940b);
            this.f10944f.setOnceLocation(this.f10939a);
            this.f10944f.setLocationMode(Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationMode.Hight_Accuracy);
            this.f10943e.m15171a(this.f10944f);
            this.f10943e.m15174a();
        }
    }

    @Override // com.amap.api.maps.LocationSource
    public void deactivate() {
        this.f10942d = null;
        AMapLocationClient feVar = this.f10943e;
        if (feVar != null) {
            feVar.m15170b();
            this.f10943e.m15168c();
        }
        this.f10943e = null;
    }

    @Override // com.autonavi.amap.mapcore.Inner_3dMap_locationListener
    public void onLocationChanged(Inner_3dMap_location inner_3dMap_location) {
        try {
            if (this.f10942d != null && inner_3dMap_location != null) {
                this.f10941c = inner_3dMap_location.getExtras();
                if (this.f10941c == null) {
                    this.f10941c = new Bundle();
                }
                this.f10941c.putInt(MyLocationStyle.ERROR_CODE, inner_3dMap_location.getErrorCode());
                this.f10941c.putString(MyLocationStyle.ERROR_INFO, inner_3dMap_location.getErrorInfo());
                this.f10941c.putInt(MyLocationStyle.LOCATION_TYPE, inner_3dMap_location.getLocationType());
                this.f10941c.putFloat("Accuracy", inner_3dMap_location.getAccuracy());
                this.f10941c.putString("AdCode", inner_3dMap_location.getAdCode());
                this.f10941c.putString("Address", inner_3dMap_location.getAddress());
                this.f10941c.putString("AoiName", inner_3dMap_location.getAoiName());
                this.f10941c.putString("City", inner_3dMap_location.getCity());
                this.f10941c.putString("CityCode", inner_3dMap_location.getCityCode());
                this.f10941c.putString("Country", inner_3dMap_location.getCountry());
                this.f10941c.putString("District", inner_3dMap_location.getDistrict());
                this.f10941c.putString("Street", inner_3dMap_location.getStreet());
                this.f10941c.putString("StreetNum", inner_3dMap_location.getStreetNum());
                this.f10941c.putString("PoiName", inner_3dMap_location.getPoiName());
                this.f10941c.putString("Province", inner_3dMap_location.getProvince());
                this.f10941c.putFloat("Speed", inner_3dMap_location.getSpeed());
                this.f10941c.putString("Floor", inner_3dMap_location.getFloor());
                this.f10941c.putFloat("Bearing", inner_3dMap_location.getBearing());
                this.f10941c.putString("BuildingId", inner_3dMap_location.getBuildingId());
                this.f10941c.putDouble("Altitude", inner_3dMap_location.getAltitude());
                inner_3dMap_location.setExtras(this.f10941c);
                this.f10942d.onLocationChanged(inner_3dMap_location);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m13716a(long j) {
        Inner_3dMap_locationOption inner_3dMap_locationOption = this.f10944f;
        if (!(inner_3dMap_locationOption == null || this.f10943e == null || inner_3dMap_locationOption.getInterval() == j)) {
            this.f10944f.setInterval(j);
            this.f10943e.m15171a(this.f10944f);
        }
        this.f10940b = j;
    }

    /* renamed from: a */
    public void m13717a(int i) {
        if (i == 1 || i == 0) {
            m13715a(true);
        } else {
            m13715a(false);
        }
    }

    /* renamed from: a */
    private void m13715a(boolean z) {
        AMapLocationClient feVar;
        if (!(this.f10944f == null || (feVar = this.f10943e) == null)) {
            feVar.m15168c();
            this.f10943e = new AMapLocationClient(this.f10945g);
            this.f10943e.m15172a(this);
            this.f10944f.setOnceLocation(z);
            if (!z) {
                this.f10944f.setInterval(this.f10940b);
            }
            this.f10943e.m15171a(this.f10944f);
            this.f10943e.m15174a();
        }
        this.f10939a = z;
    }
}
