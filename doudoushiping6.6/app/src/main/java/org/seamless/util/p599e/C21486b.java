package org.seamless.util.p599e;

/* renamed from: org.seamless.util.e.b */
/* loaded from: classes.dex */
public class C21486b {

    /* renamed from: a */
    private C21485a f66365a;

    /* renamed from: b */
    private int f66366b;

    /* renamed from: c */
    private int f66367c;

    public C21486b() {
    }

    public C21486b(C21485a aVar, int i, int i2) {
        this.f66365a = aVar;
        this.f66366b = i;
        this.f66367c = i2;
    }

    /* renamed from: a */
    public void m1275a() {
        this.f66365a = new C21485a(0, 0);
        this.f66366b = 0;
        this.f66367c = 0;
    }

    /* renamed from: b */
    public C21485a m1271b() {
        return this.f66365a;
    }

    /* renamed from: a */
    public void m1273a(C21485a aVar) {
        this.f66365a = aVar;
    }

    /* renamed from: c */
    public int m1268c() {
        return this.f66366b;
    }

    /* renamed from: a */
    public void m1274a(int i) {
        this.f66366b = i;
    }

    /* renamed from: d */
    public int m1267d() {
        return this.f66367c;
    }

    /* renamed from: b */
    public void m1270b(int i) {
        this.f66367c = i;
    }

    /* renamed from: a */
    public C21486b m1272a(C21486b bVar) {
        int a = this.f66365a.m1279a();
        int b = this.f66365a.m1277b();
        int a2 = bVar.f66365a.m1279a();
        int b2 = bVar.f66365a.m1277b();
        long j = a + this.f66366b;
        long j2 = b + this.f66367c;
        long j3 = a2 + bVar.f66366b;
        long j4 = b2 + bVar.f66367c;
        if (a < a2) {
            a = a2;
        }
        if (b < b2) {
            b = b2;
        }
        if (j > j3) {
            j = j3;
        }
        if (j2 > j4) {
            j2 = j4;
        }
        long j5 = j - a;
        long j6 = j2 - b;
        long j7 = -2147483648L;
        if (j5 < -2147483648L) {
            j5 = -2147483648L;
        }
        if (j6 >= -2147483648L) {
            j7 = j6;
        }
        return new C21486b(new C21485a(a, b), (int) j5, (int) j7);
    }

    /* renamed from: b */
    public boolean m1269b(C21486b bVar) {
        C21486b a = m1272a(bVar);
        return a.m1268c() > 0 && a.m1267d() > 0;
    }

    public String toString() {
        return "Rectangle(" + this.f66365a + " - " + this.f66366b + "x" + this.f66367c + ")";
    }
}
