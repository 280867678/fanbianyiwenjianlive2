package com.amap.api.p213a.p214a;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.maps.model.LatLng;
import com.autonavi.amap.mapcore.CoordUtil;
import com.autonavi.amap.mapcore.DPoint;
import java.io.File;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.amap.api.a.a.o */
/* loaded from: classes.dex */
public class OffsetUtil {

    /* renamed from: a */
    static double f10845a = 3.141592653589793d;

    /* renamed from: d */
    private static boolean f10848d = false;

    /* renamed from: e */
    private static final double[] f10849e = {25.575374d, 120.391111d};

    /* renamed from: f */
    private static final double[] f10850f = {21.405235d, 121.649046d};

    /* renamed from: g */
    private static final List<LatLng> f10851g = new ArrayList(Arrays.asList(new LatLng(23.379947d, 119.757001d), new LatLng(24.983296d, 120.474496d), new LatLng(25.518722d, 121.359866d), new LatLng(25.41329d, 122.443582d), new LatLng(24.862708d, 122.288354d), new LatLng(24.461292d, 122.188319d), new LatLng(21.584761d, 120.968923d), new LatLng(21.830837d, 120.654445d)));

    /* renamed from: b */
    public static double f10846b = 6378245.0d;

    /* renamed from: c */
    public static double f10847c = 0.006693421622965943d;

    /* renamed from: a */
    public static LatLng m13810a(Context context, LatLng latLng) {
        if (context == null) {
            return null;
        }
        if (!RegionUtil.m15471a(latLng.latitude, latLng.longitude)) {
            return latLng;
        }
        String a = CoordinatorSoDownloader.m14916a(context, "libwgs2gcj.so");
        if (!TextUtils.isEmpty(a) && new File(a).exists() && !f10848d) {
            try {
                System.load(a);
                f10848d = true;
            } catch (Throwable unused) {
            }
        }
        DPoint a2 = m13808a(DPoint.obtain(latLng.longitude, latLng.latitude), f10848d);
        LatLng latLng2 = new LatLng(a2.f12348y, a2.f12347x, false);
        a2.recycle();
        return latLng2;
    }

    /* renamed from: a */
    private static DPoint m13808a(DPoint dPoint, boolean z) {
        try {
            if (!RegionUtil.m15471a(dPoint.f12348y, dPoint.f12347x)) {
                return dPoint;
            }
            double[] dArr = new double[2];
            if (!z) {
                dArr = C2173ke.m14307a(dPoint.f12347x, dPoint.f12348y);
            } else if (CoordUtil.convertToGcj(new double[]{dPoint.f12347x, dPoint.f12348y}, dArr) != 0) {
                dArr = C2173ke.m14307a(dPoint.f12347x, dPoint.f12348y);
            }
            dPoint.recycle();
            return DPoint.obtain(dArr[0], dArr[1]);
        } catch (Throwable unused) {
            return dPoint;
        }
    }

    /* renamed from: b */
    public static LatLng m13805b(Context context, LatLng latLng) {
        try {
            if (!RegionUtil.m15471a(latLng.latitude, latLng.longitude)) {
                return latLng;
            }
            DPoint f = m13801f(latLng.longitude, latLng.latitude);
            LatLng a = m13810a(context, new LatLng(f.f12348y, f.f12347x, false));
            f.recycle();
            return a;
        } catch (Throwable th) {
            th.printStackTrace();
            return latLng;
        }
    }

    /* renamed from: a */
    public static double m13814a(double d, double d2) {
        return (Math.cos(d2 / 100000.0d) * (d / 18000.0d)) + (Math.sin(d / 100000.0d) * (d2 / 9000.0d));
    }

    /* renamed from: b */
    public static double m13806b(double d, double d2) {
        return (Math.sin(d2 / 100000.0d) * (d / 18000.0d)) + (Math.cos(d / 100000.0d) * (d2 / 9000.0d));
    }

    /* renamed from: f */
    private static DPoint m13801f(double d, double d2) {
        double d3 = ((long) (d * 100000.0d)) % 36000000;
        double d4 = ((long) (d2 * 100000.0d)) % 36000000;
        double d5 = (int) ((-m13814a(d3, d4)) + d3);
        double d6 = (int) ((-m13806b(d3, d4)) + d4);
        int i = 1;
        double d7 = (int) ((-m13814a(d5, d6)) + d3 + (d3 > 0.0d ? 1 : -1));
        double d8 = (-m13806b(d7, d6)) + d4;
        if (d4 <= 0.0d) {
            i = -1;
        }
        return DPoint.obtain(d7 / 100000.0d, ((int) (d8 + i)) / 100000.0d);
    }

    /* renamed from: a */
    public static LatLng m13809a(LatLng latLng) {
        if (latLng != null) {
            try {
                if (RegionUtil.m15471a(latLng.latitude, latLng.longitude)) {
                    DPoint a = m13812a(latLng.longitude, latLng.latitude, 2);
                    LatLng latLng2 = new LatLng(a.f12348y, a.f12347x, false);
                    a.recycle();
                    return latLng2;
                } else if (!m13804c(latLng.latitude, latLng.longitude)) {
                    return latLng;
                } else {
                    DPoint a2 = m13812a(latLng.longitude, latLng.latitude, 2);
                    return m13799h(a2.f12348y, a2.f12347x);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return latLng;
    }

    /* renamed from: a */
    private static double m13815a(double d) {
        return Math.sin(d * 3000.0d * (f10845a / 180.0d)) * 2.0E-5d;
    }

    /* renamed from: b */
    private static double m13807b(double d) {
        return Math.cos(d * 3000.0d * (f10845a / 180.0d)) * 3.0E-6d;
    }

    /* renamed from: g */
    private static DPoint m13800g(double d, double d2) {
        DPoint obtain = DPoint.obtain();
        double d3 = (d * d) + (d2 * d2);
        obtain.f12347x = m13811a((Math.cos(m13807b(d) + Math.atan2(d2, d)) * (m13815a(d2) + Math.sqrt(d3))) + 0.0065d, 8);
        obtain.f12348y = m13811a((Math.sin(m13807b(d) + Math.atan2(d2, d)) * (m13815a(d2) + Math.sqrt(d3))) + 0.006d, 8);
        return obtain;
    }

    /* renamed from: a */
    private static double m13811a(double d, int i) {
        return new BigDecimal(d).setScale(i, 4).doubleValue();
    }

    /* renamed from: a */
    private static DPoint m13812a(double d, double d2, int i) {
        double d3 = 0.0060424805d;
        DPoint dPoint = null;
        double d4 = 0.006401062d;
        for (int i2 = 0; i2 < i; i2++) {
            dPoint = m13813a(d, d2, d4, d3);
            d4 = d - dPoint.f12347x;
            d3 = d2 - dPoint.f12348y;
        }
        return dPoint;
    }

    /* renamed from: a */
    private static DPoint m13813a(double d, double d2, double d3, double d4) {
        DPoint obtain = DPoint.obtain();
        double d5 = d - d3;
        double d6 = d2 - d4;
        DPoint g = m13800g(d5, d6);
        obtain.f12347x = m13811a((d + d5) - g.f12347x, 8);
        obtain.f12348y = m13811a((d2 + d6) - g.f12348y, 8);
        return obtain;
    }

    /* renamed from: c */
    public static boolean m13804c(double d, double d2) {
        return C2044en.m15421a(new LatLng(d, d2), f10851g);
    }

    /* renamed from: h */
    private static LatLng m13799h(double d, double d2) {
        LatLng i = m13798i(d, d2);
        return new LatLng((d * 2.0d) - i.latitude, (d2 * 2.0d) - i.longitude);
    }

    /* renamed from: i */
    private static LatLng m13798i(double d, double d2) {
        double d3 = d2 - 105.0d;
        double d4 = d - 35.0d;
        double d5 = m13803d(d3, d4);
        double e = m13802e(d3, d4);
        double d6 = (d / 180.0d) * f10845a;
        double sin = Math.sin(d6);
        double d7 = 1.0d - ((f10847c * sin) * sin);
        double sqrt = Math.sqrt(d7);
        double d8 = f10846b;
        return new LatLng(d + ((d5 * 180.0d) / ((((1.0d - f10847c) * d8) / (d7 * sqrt)) * f10845a)), d2 + ((e * 180.0d) / (((d8 / sqrt) * Math.cos(d6)) * f10845a)));
    }

    /* renamed from: d */
    public static double m13803d(double d, double d2) {
        double d3 = d * 2.0d;
        return (-100.0d) + d3 + (d2 * 3.0d) + (d2 * 0.2d * d2) + (0.1d * d * d2) + (Math.sqrt(Math.abs(d)) * 0.2d) + ((((Math.sin((d * 6.0d) * f10845a) * 20.0d) + (Math.sin(d3 * f10845a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(f10845a * d2) * 20.0d) + (Math.sin((d2 / 3.0d) * f10845a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d2 / 12.0d) * f10845a) * 160.0d) + (Math.sin((d2 * f10845a) / 30.0d) * 320.0d)) * 2.0d) / 3.0d);
    }

    /* renamed from: e */
    public static double m13802e(double d, double d2) {
        double d3 = d * 0.1d;
        return d + 300.0d + (d2 * 2.0d) + (d3 * d) + (d3 * d2) + (Math.sqrt(Math.abs(d)) * 0.1d) + ((((Math.sin((6.0d * d) * f10845a) * 20.0d) + (Math.sin((d * 2.0d) * f10845a) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(f10845a * d) * 20.0d) + (Math.sin((d / 3.0d) * f10845a) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d / 12.0d) * f10845a) * 150.0d) + (Math.sin((d / 30.0d) * f10845a) * 300.0d)) * 2.0d) / 3.0d);
    }
}
