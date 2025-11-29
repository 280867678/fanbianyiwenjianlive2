package com.amap.api.location;

import android.content.Context;
import com.p232b.C2607cm;
import com.p232b.C2608cn;
import com.p232b.C2613cu;

/* loaded from: classes.dex */
public class CoordinateConverter {

    /* renamed from: b */
    private Context f11881b;

    /* renamed from: c */
    private CoordType f11882c = null;

    /* renamed from: d */
    private DPoint f11883d = null;

    /* renamed from: a */
    DPoint f11880a = null;

    /* loaded from: classes.dex */
    public enum CoordType {
        BAIDU,
        MAPBAR,
        MAPABC,
        SOSOMAP,
        ALIYUN,
        GOOGLE,
        GPS
    }

    public CoordinateConverter(Context context) {
        this.f11881b = context;
    }

    public static float calculateLineDistance(DPoint dPoint, DPoint dPoint2) {
        try {
            return C2613cu.m11996a(dPoint, dPoint2);
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public static boolean isAMapDataAvailable(double d, double d2) {
        return C2607cm.m12103a(d, d2);
    }

    public synchronized DPoint convert() throws Exception {
        DPoint a;
        if (this.f11882c == null) {
            throw new IllegalArgumentException("转换坐标类型不能为空");
        } else if (this.f11883d == null) {
            throw new IllegalArgumentException("转换坐标源不能为空");
        } else if (this.f11883d.getLongitude() > 180.0d || this.f11883d.getLongitude() < -180.0d) {
            throw new IllegalArgumentException("请传入合理经度");
        } else if (this.f11883d.getLatitude() > 90.0d || this.f11883d.getLatitude() < -90.0d) {
            throw new IllegalArgumentException("请传入合理纬度");
        } else {
            switch (this.f11882c) {
                case BAIDU:
                    a = C2608cn.m12082a(this.f11883d);
                    this.f11880a = a;
                    break;
                case MAPBAR:
                    a = C2608cn.m12078b(this.f11881b, this.f11883d);
                    this.f11880a = a;
                    break;
                case MAPABC:
                case SOSOMAP:
                case ALIYUN:
                case GOOGLE:
                    a = this.f11883d;
                    this.f11880a = a;
                    break;
                case GPS:
                    a = C2608cn.m12083a(this.f11881b, this.f11883d);
                    this.f11880a = a;
                    break;
            }
        }
        return this.f11880a;
    }

    public synchronized CoordinateConverter coord(DPoint dPoint) throws Exception {
        try {
            if (dPoint == null) {
                throw new IllegalArgumentException("传入经纬度对象为空");
            } else if (dPoint.getLongitude() > 180.0d || dPoint.getLongitude() < -180.0d) {
                throw new IllegalArgumentException("请传入合理经度");
            } else if (dPoint.getLatitude() > 90.0d || dPoint.getLatitude() < -90.0d) {
                throw new IllegalArgumentException("请传入合理纬度");
            } else {
                this.f11883d = dPoint;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized CoordinateConverter from(CoordType coordType) {
        this.f11882c = coordType;
        return this;
    }
}
