package org.seamless.util.p599e;

/* renamed from: org.seamless.util.e.a */
/* loaded from: classes.dex */
public class C21485a {

    /* renamed from: a */
    private int f66363a;

    /* renamed from: b */
    private int f66364b;

    public C21485a(int i, int i2) {
        this.f66363a = i;
        this.f66364b = i2;
    }

    /* renamed from: a */
    public int m1279a() {
        return this.f66363a;
    }

    /* renamed from: b */
    public int m1277b() {
        return this.f66364b;
    }

    /* renamed from: a */
    public C21485a m1278a(double d) {
        int i;
        int i2 = this.f66363a;
        int i3 = 0;
        if (i2 != 0) {
            double d2 = i2;
            Double.isNaN(d2);
            i = (int) (d2 * d);
        } else {
            i = 0;
        }
        int i4 = this.f66364b;
        if (i4 != 0) {
            double d3 = i4;
            Double.isNaN(d3);
            i3 = (int) (d3 * d);
        }
        return new C21485a(i, i3);
    }

    /* renamed from: b */
    public C21485a m1276b(double d) {
        int i;
        int i2 = this.f66363a;
        int i3 = 0;
        if (i2 != 0) {
            double d2 = i2;
            Double.isNaN(d2);
            i = (int) (d2 / d);
        } else {
            i = 0;
        }
        int i4 = this.f66364b;
        if (i4 != 0) {
            double d3 = i4;
            Double.isNaN(d3);
            i3 = (int) (d3 / d);
        }
        return new C21485a(i, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C21485a aVar = (C21485a) obj;
        return this.f66363a == aVar.f66363a && this.f66364b == aVar.f66364b;
    }

    public int hashCode() {
        return (this.f66363a * 31) + this.f66364b;
    }

    public String toString() {
        return "Point(" + this.f66363a + "/" + this.f66364b + ")";
    }
}
