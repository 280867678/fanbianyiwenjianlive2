package com.amap.api.p213a.p214a;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ServiceInfo;
import com.autonavi.amap.mapcore.Inner_3dMap_locationListener;
import com.autonavi.amap.mapcore.Inner_3dMap_locationManagerBase;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption;

/* renamed from: com.amap.api.a.a.fe */
/* loaded from: classes.dex */
public class AMapLocationClient {

    /* renamed from: a */
    Context f9620a;

    /* renamed from: b */
    Inner_3dMap_locationManagerBase f9621b = null;

    /* renamed from: c */
    Object f9622c = null;

    /* renamed from: d */
    boolean f9623d = false;

    /* renamed from: e */
    MapLocClientUtils f9624e;

    /* renamed from: f */
    SDKInfo f9625f;

    public AMapLocationClient(Context context) {
        this.f9624e = null;
        this.f9625f = null;
        try {
            this.f9625f = C2180kr.m14244a();
        } catch (Throwable unused) {
        }
        this.f9624e = new MapLocClientUtils();
        m15173a(context);
    }

    /* renamed from: a */
    private void m15173a(Context context) {
        try {
            if (context != null) {
                this.f9620a = context.getApplicationContext();
                Class<?> cls = Class.forName("com.amap.api.location.AMapLocationClient");
                ServiceInfo serviceInfo = null;
                try {
                    serviceInfo = this.f9620a.getPackageManager().getServiceInfo(new ComponentName(this.f9620a, "com.amap.api.location.APSService"), 128);
                } catch (Throwable unused) {
                }
                if (!(cls == null || serviceInfo == null)) {
                    this.f9623d = true;
                }
                if (this.f9623d) {
                    this.f9622c = new com.amap.api.location.AMapLocationClient(this.f9620a);
                } else {
                    this.f9621b = m15169b(this.f9620a);
                }
            } else {
                throw new IllegalArgumentException("Context参数不能为null");
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "AMapLocationClient", "AMapLocationClient 1");
        }
    }

    /* renamed from: b */
    private Inner_3dMap_locationManagerBase m15169b(Context context) {
        Inner_3dMap_locationManagerBase inner_3dMap_locationManagerBase;
        try {
            inner_3dMap_locationManagerBase = (Inner_3dMap_locationManagerBase) InstanceFactory.m14702a(context, this.f9625f, C2109gm.m14871c("YY29tLmFtYXAuYXBpLndyYXBwZXIuSW5uZXJfM2RNYXBfbG9jYXRpb25NYW5hZ2VyV3JhcHBlcg=="), MapLocationManager.class, new Class[]{Context.class}, new Object[]{context});
        } catch (Throwable unused) {
            inner_3dMap_locationManagerBase = new MapLocationManager(context);
        }
        return inner_3dMap_locationManagerBase == null ? new MapLocationManager(context) : inner_3dMap_locationManagerBase;
    }

    /* renamed from: a */
    public void m15174a() {
        try {
            if (this.f9623d) {
                ((com.amap.api.location.AMapLocationClient) this.f9622c).startLocation();
            } else {
                this.f9621b.startLocation();
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "AMapLocationClient", "startLocation");
        }
    }

    /* renamed from: a */
    public void m15172a(Inner_3dMap_locationListener inner_3dMap_locationListener) {
        try {
            if (inner_3dMap_locationListener == null) {
                throw new IllegalArgumentException("listener参数不能为null");
            } else if (this.f9623d) {
                this.f9624e.m14295a(this.f9622c, inner_3dMap_locationListener);
            } else {
                this.f9621b.setLocationListener(inner_3dMap_locationListener);
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "AMapLocationClient", "setLocationListener");
        }
    }

    /* renamed from: a */
    public void m15171a(Inner_3dMap_locationOption inner_3dMap_locationOption) {
        try {
            if (inner_3dMap_locationOption == null) {
                throw new IllegalArgumentException("LocationManagerOption参数不能为null");
            } else if (this.f9623d) {
                MapLocClientUtils khVar = this.f9624e;
                MapLocClientUtils.m14294a(this.f9622c, inner_3dMap_locationOption);
            } else {
                this.f9621b.setLocationOption(inner_3dMap_locationOption);
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "AMapLocationClient", "setLocationOption");
        }
    }

    /* renamed from: b */
    public void m15170b() {
        try {
            if (this.f9623d) {
                ((com.amap.api.location.AMapLocationClient) this.f9622c).stopLocation();
            } else {
                this.f9621b.stopLocation();
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "AMapLocationClient", "stopLocation");
        }
    }

    /* renamed from: c */
    public void m15168c() {
        try {
            if (this.f9623d) {
                ((com.amap.api.location.AMapLocationClient) this.f9622c).onDestroy();
            } else {
                this.f9621b.destroy();
            }
            if (this.f9624e != null) {
                this.f9624e = null;
            }
        } catch (Throwable th) {
            C2184lb.m14130a(th, "AMapLocationClient", "onDestroy");
        }
    }
}
