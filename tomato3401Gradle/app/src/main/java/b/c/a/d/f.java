package b.c.a.d;

/* loaded from: classes2.dex */
public class f extends a {
    public String k;
    public String l;
    public long o;
    public int m = 0;
    public long n = 0;
    public int r = 0;
    public long p = 0;

    public f() {
        this.c = 102;
    }

    public void a(int i) {
        this.r = i;
    }

    public void a(long j) {
        this.n = j;
    }

    public void b(int i) {
        this.m = i;
    }

    public void b(long j) {
    }

    public void c(long j) {
        this.p = j;
    }

    @Override // b.c.a.d.a
    public d clone() {
        return (d) super.clone();
    }

    public void d(long j) {
        this.o = j;
    }

    public void f(String str) {
        this.k = str;
    }

    public void g(String str) {
        this.l = str;
    }

    public int j() {
        return this.r;
    }

    public long k() {
        return this.n;
    }

    public String l() {
        return this.k;
    }

    public String m() {
        return this.l;
    }

    public long n() {
        return this.p;
    }

    public int o() {
        return this.m;
    }

    public String toString() {
        return "P2PConnReportItem{nodeId='" + this.k + "', state=" + this.m + ", consume=" + this.n + ", timeStamp=" + this.o + '}';
    }
}
