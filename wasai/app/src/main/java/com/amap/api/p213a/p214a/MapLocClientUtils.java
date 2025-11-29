package com.amap.api.p213a.p214a;

import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.autonavi.amap.mapcore.Inner_3dMap_locationListener;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption;

/* renamed from: com.amap.api.a.a.kh */
/* loaded from: classes.dex */
public final class MapLocClientUtils {

    /* renamed from: a */
    LocationListener f10412a = null;

    /* renamed from: a */
    private static AMapLocationClientOption m14296a(Inner_3dMap_locationOption inner_3dMap_locationOption) {
        AMapLocationClientOption.AMapLocationMode aMapLocationMode;
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        aMapLocationClientOption.setInterval(inner_3dMap_locationOption.getInterval());
        AMapLocationClientOption.AMapLocationMode aMapLocationMode2 = AMapLocationClientOption.AMapLocationMode.Hight_Accuracy;
        switch (inner_3dMap_locationOption.getLocationMode()) {
            case Battery_Saving:
                aMapLocationMode = AMapLocationClientOption.AMapLocationMode.Battery_Saving;
                break;
            case Device_Sensors:
                aMapLocationMode = AMapLocationClientOption.AMapLocationMode.Device_Sensors;
                break;
            case Hight_Accuracy:
            default:
                aMapLocationMode = AMapLocationClientOption.AMapLocationMode.Hight_Accuracy;
                break;
        }
        aMapLocationClientOption.setLocationMode(aMapLocationMode);
        aMapLocationClientOption.setOnceLocation(inner_3dMap_locationOption.isOnceLocation());
        aMapLocationClientOption.setNeedAddress(inner_3dMap_locationOption.isNeedAddress());
        return aMapLocationClientOption;
    }

    /* renamed from: a */
    public static void m14294a(Object obj, Inner_3dMap_locationOption inner_3dMap_locationOption) {
        if (obj != null) {
            ((AMapLocationClient) obj).setLocationOption(m14296a(inner_3dMap_locationOption));
        }
    }

    /* renamed from: a */
    public final void m14295a(Object obj, Inner_3dMap_locationListener inner_3dMap_locationListener) {
        if (this.f10412a == null) {
            this.f10412a = new LocationListener();
        }
        this.f10412a.m14304a(inner_3dMap_locationListener);
        ((AMapLocationClient) obj).setLocationListener(this.f10412a);
    }
}
