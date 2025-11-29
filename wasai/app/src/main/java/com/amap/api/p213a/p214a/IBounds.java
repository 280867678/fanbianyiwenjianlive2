package com.amap.api.p213a.p214a;

import com.autonavi.amap.mapcore.IPoint;

/* renamed from: com.amap.api.a.a.ac */
/* loaded from: classes.dex */
public class IBounds {

    /* renamed from: a */
    public int f8559a;

    /* renamed from: b */
    public int f8560b;

    /* renamed from: c */
    public int f8561c;

    /* renamed from: d */
    public int f8562d;

    /* renamed from: e */
    public int f8563e;

    /* renamed from: f */
    public int f8564f;

    public IBounds(int i, int i2, int i3, int i4) {
        m16214a(i, i2, i3, i4);
    }

    /* renamed from: a */
    public void m16214a(int i, int i2, int i3, int i4) {
        this.f8559a = i;
        this.f8560b = i3;
        this.f8561c = i2;
        this.f8562d = i4;
        this.f8563e = (i + i2) / 2;
        this.f8564f = (i3 + i4) / 2;
    }

    /* renamed from: a */
    public boolean m16215a(int i, int i2) {
        return this.f8559a <= i && i <= this.f8561c && this.f8560b <= i2 && i2 <= this.f8562d;
    }

    /* renamed from: a */
    public boolean m16212a(IPoint iPoint) {
        if (iPoint == null) {
            return false;
        }
        return m16215a(iPoint.x, iPoint.y);
    }

    /* renamed from: b */
    public boolean m16211b(int i, int i2, int i3, int i4) {
        return i < this.f8561c && this.f8559a < i2 && i3 < this.f8562d && this.f8560b < i4;
    }

    /* renamed from: a */
    public boolean m16213a(IBounds acVar) {
        if (acVar == null) {
            return false;
        }
        return m16211b(acVar.f8559a, acVar.f8561c, acVar.f8560b, acVar.f8562d);
    }
}
