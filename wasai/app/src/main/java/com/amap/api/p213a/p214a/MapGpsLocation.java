package com.amap.api.p213a.p214a;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import com.autonavi.amap.mapcore.Inner_3dMap_location;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import java.lang.reflect.Constructor;

/* renamed from: com.amap.api.a.a.kg */
/* loaded from: classes.dex */
public final class MapGpsLocation {

    /* renamed from: a */
    Context f10401a;

    /* renamed from: b */
    LocationManager f10402b;

    /* renamed from: g */
    Object f10407g;

    /* renamed from: i */
    boolean f10409i;

    /* renamed from: c */
    volatile long f10403c = 0;

    /* renamed from: d */
    volatile boolean f10404d = false;

    /* renamed from: e */
    boolean f10405e = false;

    /* renamed from: f */
    volatile Inner_3dMap_location f10406f = null;

    /* renamed from: h */
    boolean f10408h = false;

    /* renamed from: j */
    LocationListener f10410j = new LocationListener() { // from class: com.amap.api.a.a.kg.1
        @Override // android.location.LocationListener
        public final void onLocationChanged(Location location) {
            if (location != null) {
                try {
                    Inner_3dMap_location inner_3dMap_location = new Inner_3dMap_location(location);
                    inner_3dMap_location.setLocationType(1);
                    Bundle extras = location.getExtras();
                    int i = 0;
                    if (extras != null) {
                        i = extras.getInt("satellites");
                    }
                    inner_3dMap_location.setSatellites(i);
                    MapGpsLocation.this.f10406f = inner_3dMap_location;
                    MapGpsLocation.this.f10403c = C2187le.m14097b();
                    MapGpsLocation.this.f10404d = true;
                } catch (Throwable th) {
                    C2184lb.m14130a(th, "MAPGPSLocation", "onLocationChanged");
                }
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderDisabled(String str) {
            try {
                if ("gps".equals(str)) {
                    MapGpsLocation.this.f10404d = false;
                }
            } catch (Throwable th) {
                C2184lb.m14130a(th, "MAPGPSLocation", "onProviderDisabled");
            }
        }

        @Override // android.location.LocationListener
        public final void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public final void onStatusChanged(String str, int i, Bundle bundle) {
        }
    };

    public MapGpsLocation(Context context) {
        this.f10407g = null;
        this.f10409i = false;
        if (context != null) {
            this.f10401a = context;
            m14299e();
            try {
                if (this.f10407g == null && !this.f10409i) {
                    this.f10407g = this.f10408h ? Class.forName("com.amap.api.maps.CoordinateConverter").getConstructor(Context.class).newInstance(context) : Class.forName("com.amap.api.maps2d.CoordinateConverter").getConstructor(new Class[0]).newInstance(new Object[0]);
                    if (context == null) {
                        this.f10409i = true;
                    }
                }
            } catch (Throwable unused) {
            }
            if (this.f10402b == null) {
                this.f10402b = (LocationManager) this.f10401a.getSystemService("location");
            }
        }
    }

    /* renamed from: e */
    private void m14299e() {
        try {
            if (Class.forName("com.amap.api.maps.CoordinateConverter") != null) {
                this.f10408h = true;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: f */
    private void m14298f() {
        try {
            Looper myLooper = Looper.myLooper();
            if (myLooper == null) {
                myLooper = this.f10401a.getMainLooper();
            }
            try {
                this.f10402b.sendExtraCommand("gps", "force_xtra_injection", new Bundle());
            } catch (Throwable unused) {
            }
            this.f10402b.requestLocationUpdates("gps", 800L, 0.0f, this.f10410j, myLooper);
        } catch (SecurityException unused2) {
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MAPGPSLocation", "requestLocationUpdates");
        }
    }

    /* renamed from: g */
    private void m14297g() {
        this.f10404d = false;
        this.f10403c = 0L;
        this.f10406f = null;
    }

    /* renamed from: a */
    public final void m14303a() {
        if (!this.f10405e) {
            m14298f();
            this.f10405e = true;
        }
    }

    /* renamed from: b */
    public final void m14302b() {
        LocationListener locationListener;
        this.f10405e = false;
        m14297g();
        LocationManager locationManager = this.f10402b;
        if (locationManager != null && (locationListener = this.f10410j) != null) {
            locationManager.removeUpdates(locationListener);
        }
    }

    /* renamed from: c */
    public final boolean m14301c() {
        if (!this.f10404d) {
            return false;
        }
        if (C2187le.m14097b() - this.f10403c <= 10000) {
            return true;
        }
        this.f10406f = null;
        return false;
    }

    /* renamed from: d */
    public final Inner_3dMap_location m14300d() {
        double[] a;
        Object a2;
        Constructor<?> constructor;
        Object[] objArr;
        if (this.f10406f == null) {
            return null;
        }
        Inner_3dMap_location clone = this.f10406f.clone();
        if (clone != null && clone.getErrorCode() == 0) {
            try {
                if (this.f10407g != null) {
                    if (C2184lb.m14131a(clone.getLatitude(), clone.getLongitude())) {
                        Object[] objArr2 = {"GPS"};
                        Class[] clsArr = {String.class};
                        if (this.f10408h) {
                            a2 = Reflect.m14123a("com.amap.api.maps.CoordinateConverter$CoordType", "valueOf", objArr2, clsArr);
                            constructor = Class.forName("com.amap.api.maps.model.LatLng").getConstructor(Double.TYPE, Double.TYPE);
                            objArr = new Object[]{Double.valueOf(clone.getLatitude()), Double.valueOf(clone.getLongitude())};
                        } else {
                            a2 = Reflect.m14123a("com.amap.api.maps2d.CoordinateConverter$CoordType", "valueOf", objArr2, clsArr);
                            constructor = Class.forName("com.amap.api.maps2d.model.LatLng").getConstructor(Double.TYPE, Double.TYPE);
                            objArr = new Object[]{Double.valueOf(clone.getLatitude()), Double.valueOf(clone.getLongitude())};
                        }
                        Reflect.m14125a(this.f10407g, "coord", constructor.newInstance(objArr));
                        Reflect.m14125a(this.f10407g, TUIKitConstants.ProfileType.FROM, a2);
                        Object a3 = Reflect.m14125a(this.f10407g, "convert", new Object[0]);
                        double doubleValue = ((Double) a3.getClass().getDeclaredField("latitude").get(a3)).doubleValue();
                        double doubleValue2 = ((Double) a3.getClass().getDeclaredField("longitude").get(a3)).doubleValue();
                        clone.setLatitude(doubleValue);
                        clone.setLongitude(doubleValue2);
                    }
                } else if (this.f10409i && C2184lb.m14131a(clone.getLatitude(), clone.getLongitude()) && (a = C2173ke.m14307a(clone.getLongitude(), clone.getLatitude())) != null) {
                    clone.setLatitude(a[1]);
                    clone.setLongitude(a[0]);
                }
            } catch (Throwable unused) {
            }
        }
        return clone;
    }
}
