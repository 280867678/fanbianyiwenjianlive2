package com.amap.api.p213a.p214a;

import com.autonavi.amap.mapcore.DPoint;

/* renamed from: com.amap.api.a.a.dq */
/* loaded from: classes.dex */
public class Bounds {

    /* renamed from: a */
    public final double f9350a;

    /* renamed from: b */
    public final double f9351b;

    /* renamed from: c */
    public final double f9352c;

    /* renamed from: d */
    public final double f9353d;

    /* renamed from: e */
    public final double f9354e;

    /* renamed from: f */
    public final double f9355f;

    public Bounds(double d, double d2, double d3, double d4) {
        this.f9350a = d;
        this.f9351b = d3;
        this.f9352c = d2;
        this.f9353d = d4;
        this.f9354e = (d + d2) / 2.0d;
        this.f9355f = (d3 + d4) / 2.0d;
    }

    /* renamed from: a */
    public boolean m15569a(double d, double d2) {
        return this.f9350a <= d && d <= this.f9352c && this.f9351b <= d2 && d2 <= this.f9353d;
    }

    /* renamed from: a */
    public boolean m15566a(DPoint dPoint) {
        return m15569a(dPoint.f12347x, dPoint.f12348y);
    }

    /* renamed from: a */
    public boolean m15568a(double d, double d2, double d3, double d4) {
        return d < this.f9352c && this.f9350a < d2 && d3 < this.f9353d && this.f9351b < d4;
    }

    /* renamed from: a */
    public boolean m15567a(Bounds dqVar) {
        return m15568a(dqVar.f9350a, dqVar.f9352c, dqVar.f9351b, dqVar.f9353d);
    }

    /* renamed from: b */
    public boolean m15565b(Bounds dqVar) {
        return dqVar.f9350a >= this.f9350a && dqVar.f9352c <= this.f9352c && dqVar.f9351b >= this.f9351b && dqVar.f9353d <= this.f9353d;
    }
}
