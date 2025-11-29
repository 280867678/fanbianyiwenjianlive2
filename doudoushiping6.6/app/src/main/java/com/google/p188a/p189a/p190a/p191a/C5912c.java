package com.google.p188a.p189a.p190a.p191a;

/* renamed from: com.google.a.a.a.a.c */
/* loaded from: classes4.dex */
public class C5912c {

    /* renamed from: a */
    public double[] f16994a;

    public C5912c() {
        this.f16994a = new double[9];
    }

    public C5912c(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        double[] dArr = new double[9];
        this.f16994a = dArr;
        dArr[0] = d;
        double[] dArr2 = this.f16994a;
        dArr2[1] = d2;
        dArr2[2] = d3;
        dArr2[3] = d4;
        dArr2[4] = d5;
        dArr2[5] = d6;
        dArr2[6] = d7;
        dArr2[7] = d8;
        dArr2[8] = d9;
    }

    public C5912c(C5912c cVar) {
        double[] dArr = new double[9];
        this.f16994a = dArr;
        double[] dArr2 = cVar.f16994a;
        dArr[0] = dArr2[0];
        double[] dArr3 = this.f16994a;
        dArr3[1] = dArr2[1];
        dArr3[2] = dArr2[2];
        dArr3[3] = dArr2[3];
        dArr3[4] = dArr2[4];
        dArr3[5] = dArr2[5];
        dArr3[6] = dArr2[6];
        dArr3[7] = dArr2[7];
        dArr3[8] = dArr2[8];
    }

    /* renamed from: a */
    public void m51295a(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        double[] dArr = this.f16994a;
        dArr[0] = d;
        dArr[1] = d2;
        dArr[2] = d3;
        dArr[3] = d4;
        dArr[4] = d5;
        dArr[5] = d6;
        dArr[6] = d7;
        dArr[7] = d8;
        dArr[8] = d9;
    }

    /* renamed from: a */
    public void m51291a(C5912c cVar) {
        double[] dArr = this.f16994a;
        double[] dArr2 = cVar.f16994a;
        dArr[0] = dArr2[0];
        dArr[1] = dArr2[1];
        dArr[2] = dArr2[2];
        dArr[3] = dArr2[3];
        dArr[4] = dArr2[4];
        dArr[5] = dArr2[5];
        dArr[6] = dArr2[6];
        dArr[7] = dArr2[7];
        dArr[8] = dArr2[8];
    }

    /* renamed from: a */
    public void m51297a() {
        double[] dArr = this.f16994a;
        dArr[0] = 0.0d;
        dArr[1] = 0.0d;
        dArr[2] = 0.0d;
        dArr[3] = 0.0d;
        dArr[4] = 0.0d;
        dArr[5] = 0.0d;
        dArr[6] = 0.0d;
        dArr[7] = 0.0d;
        dArr[8] = 0.0d;
    }

    /* renamed from: b */
    public void m51288b() {
        double[] dArr = this.f16994a;
        dArr[0] = 1.0d;
        dArr[1] = 0.0d;
        dArr[2] = 0.0d;
        dArr[3] = 0.0d;
        dArr[4] = 1.0d;
        dArr[5] = 0.0d;
        dArr[6] = 0.0d;
        dArr[7] = 0.0d;
        dArr[8] = 1.0d;
    }

    /* renamed from: a */
    public void m51296a(double d) {
        double[] dArr = this.f16994a;
        dArr[0] = d;
        dArr[4] = d;
        dArr[8] = d;
    }

    /* renamed from: a */
    public double m51294a(int i, int i2) {
        return this.f16994a[(i * 3) + i2];
    }

    /* renamed from: a */
    public void m51293a(int i, int i2, double d) {
        this.f16994a[(i * 3) + i2] = d;
    }

    /* renamed from: a */
    public void m51292a(int i, C5916g gVar) {
        double[] dArr = this.f16994a;
        gVar.f17079a = dArr[i];
        gVar.f17080b = dArr[i + 3];
        gVar.f17081c = dArr[i + 6];
    }

    /* renamed from: b */
    public void m51286b(int i, C5916g gVar) {
        this.f16994a[i] = gVar.f17079a;
        this.f16994a[i + 3] = gVar.f17080b;
        this.f16994a[i + 6] = gVar.f17081c;
    }

    /* renamed from: b */
    public void m51287b(double d) {
        for (int i = 0; i < 9; i++) {
            double[] dArr = this.f16994a;
            dArr[i] = dArr[i] * d;
        }
    }

    /* renamed from: b */
    public void m51285b(C5912c cVar) {
        for (int i = 0; i < 9; i++) {
            double[] dArr = this.f16994a;
            dArr[i] = dArr[i] + cVar.f16994a[i];
        }
    }

    /* renamed from: c */
    public void m51282c(C5912c cVar) {
        for (int i = 0; i < 9; i++) {
            double[] dArr = this.f16994a;
            dArr[i] = dArr[i] - cVar.f16994a[i];
        }
    }

    /* renamed from: c */
    public void m51283c() {
        double[] dArr = this.f16994a;
        double d = dArr[1];
        dArr[1] = dArr[3];
        dArr[3] = d;
        double d2 = dArr[2];
        dArr[2] = dArr[6];
        dArr[6] = d2;
        double d3 = dArr[5];
        dArr[5] = dArr[7];
        dArr[7] = d3;
    }

    /* renamed from: d */
    public void m51280d(C5912c cVar) {
        double[] dArr = this.f16994a;
        double d = dArr[1];
        double d2 = dArr[2];
        double d3 = dArr[5];
        double[] dArr2 = cVar.f16994a;
        dArr2[0] = dArr[0];
        dArr2[1] = dArr[3];
        dArr2[2] = dArr[6];
        dArr2[3] = d;
        dArr2[4] = dArr[4];
        dArr2[5] = dArr[7];
        dArr2[6] = d2;
        dArr2[7] = d3;
        dArr2[8] = dArr[8];
    }

    /* renamed from: a */
    public static void m51290a(C5912c cVar, C5912c cVar2, C5912c cVar3) {
        double[] dArr = cVar3.f16994a;
        double[] dArr2 = cVar.f16994a;
        double d = dArr2[0];
        double[] dArr3 = cVar2.f16994a;
        dArr[0] = d + dArr3[0];
        dArr[1] = dArr2[1] + dArr3[1];
        dArr[2] = dArr2[2] + dArr3[2];
        dArr[3] = dArr2[3] + dArr3[3];
        dArr[4] = dArr2[4] + dArr3[4];
        dArr[5] = dArr2[5] + dArr3[5];
        dArr[6] = dArr2[6] + dArr3[6];
        dArr[7] = dArr2[7] + dArr3[7];
        dArr[8] = dArr2[8] + dArr3[8];
    }

    /* renamed from: b */
    public static void m51284b(C5912c cVar, C5912c cVar2, C5912c cVar3) {
        double[] dArr = cVar.f16994a;
        double d = dArr[0];
        double[] dArr2 = cVar2.f16994a;
        cVar3.m51295a((d * dArr2[0]) + (dArr[1] * dArr2[3]) + (dArr[2] * dArr2[6]), (dArr[0] * dArr2[1]) + (dArr[1] * dArr2[4]) + (dArr[2] * dArr2[7]), (dArr[0] * dArr2[2]) + (dArr[1] * dArr2[5]) + (dArr[2] * dArr2[8]), (dArr[3] * dArr2[0]) + (dArr[4] * dArr2[3]) + (dArr[5] * dArr2[6]), (dArr[3] * dArr2[1]) + (dArr[4] * dArr2[4]) + (dArr[5] * dArr2[7]), (dArr[3] * dArr2[2]) + (dArr[4] * dArr2[5]) + (dArr[5] * dArr2[8]), (dArr[6] * dArr2[0]) + (dArr[7] * dArr2[3]) + (dArr[8] * dArr2[6]), (dArr[6] * dArr2[1]) + (dArr[7] * dArr2[4]) + (dArr[8] * dArr2[7]), (dArr[6] * dArr2[2]) + (dArr[7] * dArr2[5]) + (dArr[8] * dArr2[8]));
    }

    /* renamed from: a */
    public static void m51289a(C5912c cVar, C5916g gVar, C5916g gVar2) {
        double d = (cVar.f16994a[0] * gVar.f17079a) + (cVar.f16994a[1] * gVar.f17080b) + (cVar.f16994a[2] * gVar.f17081c);
        double d2 = (cVar.f16994a[3] * gVar.f17079a) + (cVar.f16994a[4] * gVar.f17080b) + (cVar.f16994a[5] * gVar.f17081c);
        gVar2.f17079a = d;
        gVar2.f17080b = d2;
        gVar2.f17081c = (cVar.f16994a[6] * gVar.f17079a) + (cVar.f16994a[7] * gVar.f17080b) + (cVar.f16994a[8] * gVar.f17081c);
    }

    /* renamed from: d */
    public double m51281d() {
        return ((m51294a(0, 0) * ((m51294a(1, 1) * m51294a(2, 2)) - (m51294a(2, 1) * m51294a(1, 2)))) - (m51294a(0, 1) * ((m51294a(1, 0) * m51294a(2, 2)) - (m51294a(1, 2) * m51294a(2, 0))))) + (m51294a(0, 2) * ((m51294a(1, 0) * m51294a(2, 1)) - (m51294a(1, 1) * m51294a(2, 0))));
    }

    /* renamed from: e */
    public boolean m51279e(C5912c cVar) {
        double d = m51281d();
        if (d == 0.0d) {
            return false;
        }
        double d2 = 1.0d / d;
        double[] dArr = this.f16994a;
        cVar.m51295a(((dArr[4] * dArr[8]) - (dArr[7] * dArr[5])) * d2, (-((dArr[1] * dArr[8]) - (dArr[2] * dArr[7]))) * d2, ((dArr[1] * dArr[5]) - (dArr[2] * dArr[4])) * d2, (-((dArr[3] * dArr[8]) - (dArr[5] * dArr[6]))) * d2, ((dArr[0] * dArr[8]) - (dArr[2] * dArr[6])) * d2, (-((dArr[0] * dArr[5]) - (dArr[3] * dArr[2]))) * d2, ((dArr[3] * dArr[7]) - (dArr[6] * dArr[4])) * d2, (-((dArr[0] * dArr[7]) - (dArr[6] * dArr[1]))) * d2, ((dArr[0] * dArr[4]) - (dArr[3] * dArr[1])) * d2);
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{ ");
        for (int i = 0; i < 9; i++) {
            sb.append(Double.toString(this.f16994a[i]));
            if (i < 8) {
                sb.append(", ");
            }
        }
        sb.append(" }");
        return sb.toString();
    }
}
