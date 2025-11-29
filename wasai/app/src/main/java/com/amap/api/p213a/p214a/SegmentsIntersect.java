package com.amap.api.p213a.p214a;

import com.amap.api.maps.model.LatLng;

/* renamed from: com.amap.api.a.a.ei */
/* loaded from: classes.dex */
public class SegmentsIntersect {
    /* renamed from: a */
    private static double m15465a(LatLng latLng, LatLng latLng2) {
        return (latLng.longitude * latLng2.latitude) - (latLng2.longitude * latLng.latitude);
    }

    /* renamed from: b */
    private static LatLng m15462b(LatLng latLng, LatLng latLng2) {
        return new LatLng(latLng2.latitude - latLng.latitude, latLng2.longitude - latLng.longitude);
    }

    /* renamed from: a */
    private static double m15464a(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        return m15465a(m15462b(latLng3, latLng), m15462b(latLng2, latLng));
    }

    /* renamed from: b */
    private static boolean m15461b(LatLng latLng, LatLng latLng2, LatLng latLng3) {
        double d = latLng.longitude - latLng2.longitude > 0.0d ? latLng.longitude : latLng2.longitude;
        return (((latLng.longitude - latLng2.longitude) > 0.0d ? 1 : ((latLng.longitude - latLng2.longitude) == 0.0d ? 0 : -1)) < 0 ? latLng.longitude : latLng2.longitude) <= latLng3.longitude && latLng3.longitude <= d && (((latLng.latitude - latLng2.latitude) > 0.0d ? 1 : ((latLng.latitude - latLng2.latitude) == 0.0d ? 0 : -1)) < 0 ? latLng.latitude : latLng2.latitude) <= latLng3.latitude && latLng3.latitude <= (((latLng.latitude - latLng2.latitude) > 0.0d ? 1 : ((latLng.latitude - latLng2.latitude) == 0.0d ? 0 : -1)) > 0 ? latLng.latitude : latLng2.latitude);
    }

    /* renamed from: a */
    public static boolean m15463a(LatLng latLng, LatLng latLng2, LatLng latLng3, LatLng latLng4) {
        double a = m15464a(latLng3, latLng4, latLng);
        double a2 = m15464a(latLng3, latLng4, latLng2);
        double a3 = m15464a(latLng, latLng2, latLng3);
        double a4 = m15464a(latLng, latLng2, latLng4);
        int i = (a > 0.0d ? 1 : (a == 0.0d ? 0 : -1));
        if (((i > 0 && a2 < 0.0d) || (a < 0.0d && a2 > 0.0d)) && ((a3 > 0.0d && a4 < 0.0d) || (a3 < 0.0d && a4 > 0.0d))) {
            return true;
        }
        if (i == 0 && m15461b(latLng3, latLng4, latLng)) {
            return true;
        }
        if (a2 == 0.0d && m15461b(latLng3, latLng4, latLng2)) {
            return true;
        }
        if (a3 != 0.0d || !m15461b(latLng, latLng2, latLng3)) {
            return a4 == 0.0d && m15461b(latLng, latLng2, latLng4);
        }
        return true;
    }
}
