package b.c.a.d;

/* loaded from: classes2.dex */
public class h extends a {
    public long q;
    public long r;
    public long s;
    public int o = 1;
    public int p = 0;
    public g k = new g();
    public g l = new g();
    public g m = new g();
    public g n = new g();

    public h() {
        this.c = 101;
    }

    public void a(int i, int i2) {
        g gVar;
        if (i == 0) {
            gVar = this.k;
        } else if (i == 1) {
            gVar = this.m;
        } else if (i == 2) {
            gVar = this.l;
        } else if (i == 3) {
            g gVar2 = this.n;
            gVar2.d = gVar2.c - gVar2.f189b;
            gVar2.f188a = i2;
            this.p = (int) (this.p + gVar2.d);
            this.o = i2;
            return;
        } else {
            return;
        }
        gVar.d = gVar.c - gVar.f189b;
        gVar.f188a = i2;
        this.p = (int) (this.p + gVar.d);
    }

    public void a(int i, long j) {
        g gVar;
        if (i == 0) {
            gVar = this.k;
        } else if (i == 1) {
            gVar = this.m;
        } else if (i == 2) {
            gVar = this.l;
        } else {
            if (i == 3) {
                gVar = this.n;
            }
            this.r = j;
        }
        gVar.c = j;
        this.r = j;
    }

    public void b(int i, long j) {
        g gVar;
        if (i == 0) {
            this.k.f189b = j;
            this.q = j;
            return;
        }
        if (i == 1) {
            gVar = this.m;
        } else if (i == 2) {
            gVar = this.l;
        } else if (i == 3) {
            gVar = this.n;
        } else {
            return;
        }
        gVar.f189b = j;
    }

    @Override // b.c.a.d.a
    public h clone() {
        return (h) super.clone();
    }

    public long j() {
        return this.r;
    }

    public g k() {
        return this.l;
    }

    public g l() {
        return this.m;
    }

    public g m() {
        return this.k;
    }

    public g n() {
        return this.n;
    }

    public long o() {
        return this.q;
    }

    public int p() {
        return this.o;
    }

    public int q() {
        return this.p;
    }

    public String toString() {
        return "PreRequstReportItem {phaseQuery=" + this.k + ", phaseDLHlsList=" + this.l + ", phaseHole=" + this.m + ", phaseRequest=" + this.n + ", state=" + this.o + ", totalConsume=" + this.p + ", startTime=" + this.q + ", endTime=" + this.r + ", timeStamp=" + this.s + '}';
    }
}
