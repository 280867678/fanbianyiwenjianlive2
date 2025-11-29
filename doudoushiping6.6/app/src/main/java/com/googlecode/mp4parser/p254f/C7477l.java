package com.googlecode.mp4parser.p254f;

import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.f.l */
/* loaded from: classes4.dex */
public class C7477l {

    /* renamed from: j */
    public static final C7477l f24951j = new C7477l(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: k */
    public static final C7477l f24952k = new C7477l(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: l */
    public static final C7477l f24953l = new C7477l(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: m */
    public static final C7477l f24954m = new C7477l(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    /* renamed from: a */
    double f24955a;

    /* renamed from: b */
    double f24956b;

    /* renamed from: c */
    double f24957c;

    /* renamed from: d */
    double f24958d;

    /* renamed from: e */
    double f24959e;

    /* renamed from: f */
    double f24960f;

    /* renamed from: g */
    double f24961g;

    /* renamed from: h */
    double f24962h;

    /* renamed from: i */
    double f24963i;

    public C7477l(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        this.f24955a = d5;
        this.f24956b = d6;
        this.f24957c = d7;
        this.f24958d = d;
        this.f24959e = d2;
        this.f24960f = d3;
        this.f24961g = d4;
        this.f24962h = d8;
        this.f24963i = d9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7477l lVar = (C7477l) obj;
        return Double.compare(lVar.f24958d, this.f24958d) == 0 && Double.compare(lVar.f24959e, this.f24959e) == 0 && Double.compare(lVar.f24960f, this.f24960f) == 0 && Double.compare(lVar.f24961g, this.f24961g) == 0 && Double.compare(lVar.f24962h, this.f24962h) == 0 && Double.compare(lVar.f24963i, this.f24963i) == 0 && Double.compare(lVar.f24955a, this.f24955a) == 0 && Double.compare(lVar.f24956b, this.f24956b) == 0 && Double.compare(lVar.f24957c, this.f24957c) == 0;
    }

    public int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f24955a);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f24956b);
        long doubleToLongBits3 = Double.doubleToLongBits(this.f24957c);
        long doubleToLongBits4 = Double.doubleToLongBits(this.f24958d);
        long doubleToLongBits5 = Double.doubleToLongBits(this.f24959e);
        long doubleToLongBits6 = Double.doubleToLongBits(this.f24960f);
        long doubleToLongBits7 = Double.doubleToLongBits(this.f24961g);
        long doubleToLongBits8 = Double.doubleToLongBits(this.f24962h);
        long doubleToLongBits9 = Double.doubleToLongBits(this.f24963i);
        return (((((((((((((((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31) + ((int) (doubleToLongBits3 ^ (doubleToLongBits3 >>> 32)))) * 31) + ((int) (doubleToLongBits4 ^ (doubleToLongBits4 >>> 32)))) * 31) + ((int) (doubleToLongBits5 ^ (doubleToLongBits5 >>> 32)))) * 31) + ((int) (doubleToLongBits6 ^ (doubleToLongBits6 >>> 32)))) * 31) + ((int) (doubleToLongBits7 ^ (doubleToLongBits7 >>> 32)))) * 31) + ((int) (doubleToLongBits8 ^ (doubleToLongBits8 >>> 32)))) * 31) + ((int) (doubleToLongBits9 ^ (doubleToLongBits9 >>> 32)));
    }

    public String toString() {
        if (equals(f24951j)) {
            return "Rotate 0°";
        }
        if (equals(f24952k)) {
            return "Rotate 90°";
        }
        if (equals(f24953l)) {
            return "Rotate 180°";
        }
        if (equals(f24954m)) {
            return "Rotate 270°";
        }
        return "Matrix{u=" + this.f24955a + ", v=" + this.f24956b + ", w=" + this.f24957c + ", a=" + this.f24958d + ", b=" + this.f24959e + ", c=" + this.f24960f + ", d=" + this.f24961g + ", tx=" + this.f24962h + ", ty=" + this.f24963i + '}';
    }

    /* renamed from: a */
    public static C7477l m45109a(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        return new C7477l(d, d2, d4, d5, d3, d6, d9, d7, d8);
    }

    /* renamed from: a */
    public static C7477l m45108a(ByteBuffer byteBuffer) {
        return m45109a(C3928g.m57273i(byteBuffer), C3928g.m57273i(byteBuffer), C3928g.m57272j(byteBuffer), C3928g.m57273i(byteBuffer), C3928g.m57273i(byteBuffer), C3928g.m57272j(byteBuffer), C3928g.m57273i(byteBuffer), C3928g.m57273i(byteBuffer), C3928g.m57272j(byteBuffer));
    }

    /* renamed from: b */
    public void m45107b(ByteBuffer byteBuffer) {
        C3930i.m57266a(byteBuffer, this.f24958d);
        C3930i.m57266a(byteBuffer, this.f24959e);
        C3930i.m57262b(byteBuffer, this.f24955a);
        C3930i.m57266a(byteBuffer, this.f24960f);
        C3930i.m57266a(byteBuffer, this.f24961g);
        C3930i.m57262b(byteBuffer, this.f24956b);
        C3930i.m57266a(byteBuffer, this.f24962h);
        C3930i.m57266a(byteBuffer, this.f24963i);
        C3930i.m57262b(byteBuffer, this.f24957c);
    }
}
