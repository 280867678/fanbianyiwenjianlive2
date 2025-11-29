package com.amap.api.maps;

import android.content.Context;
import com.amap.api.maps.model.LatLng;
import com.amap.api.p213a.p214a.OffsetUtil;
import com.amap.api.p213a.p214a.RegionUtil;
import com.amap.api.p213a.p214a.SDKLogHandler;

/* loaded from: classes.dex */
public class CoordinateConverter {

    /* renamed from: a */
    private Context f11912a;

    /* renamed from: b */
    private CoordType f11913b = null;

    /* renamed from: c */
    private LatLng f11914c = null;

    /* loaded from: classes.dex */
    public enum CoordType {
        BAIDU,
        MAPBAR,
        GPS,
        MAPABC,
        SOSOMAP,
        ALIYUN,
        GOOGLE
    }

    public CoordinateConverter(Context context) {
        this.f11912a = context;
    }

    public CoordinateConverter from(CoordType coordType) {
        this.f11913b = coordType;
        return this;
    }

    public CoordinateConverter coord(LatLng latLng) {
        this.f11914c = latLng;
        return this;
    }

    public LatLng convert() {
        LatLng latLng = null;
        if (this.f11913b == null || this.f11914c == null) {
            return null;
        }
        try {
            switch (this.f11913b) {
                case BAIDU:
                    latLng = OffsetUtil.m13809a(this.f11914c);
                    break;
                case MAPBAR:
                    latLng = OffsetUtil.m13805b(this.f11912a, this.f11914c);
                    break;
                case MAPABC:
                case SOSOMAP:
                case ALIYUN:
                case GOOGLE:
                    latLng = this.f11914c;
                    break;
                case GPS:
                    latLng = OffsetUtil.m13810a(this.f11912a, this.f11914c);
                    break;
            }
            return latLng;
        } catch (Throwable th) {
            th.printStackTrace();
            SDKLogHandler.m14807c(th, "CoordinateConverter", "convert");
            return this.f11914c;
        }
    }

    public static boolean isAMapDataAvailable(double d, double d2) {
        return RegionUtil.m15471a(d, d2);
    }
}
