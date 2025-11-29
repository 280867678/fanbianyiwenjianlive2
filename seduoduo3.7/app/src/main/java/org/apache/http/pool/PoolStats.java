package org.apache.http.pool;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class PoolStats implements Serializable {

    /* renamed from: a */
    public final int f44158a;

    /* renamed from: b */
    public final int f44159b;

    /* renamed from: c */
    public final int f44160c;

    /* renamed from: d */
    public final int f44161d;

    public PoolStats(int i, int i2, int i3, int i4) {
        this.f44158a = i;
        this.f44159b = i2;
        this.f44160c = i3;
        this.f44161d = i4;
    }

    /* renamed from: b */
    public int m562b() {
        return this.f44160c;
    }

    /* renamed from: c */
    public int m561c() {
        return this.f44158a;
    }

    /* renamed from: d */
    public int m560d() {
        return this.f44161d;
    }

    public String toString() {
        return "[leased: " + this.f44158a + "; pending: " + this.f44159b + "; available: " + this.f44160c + "; max: " + this.f44161d + "]";
    }
}
