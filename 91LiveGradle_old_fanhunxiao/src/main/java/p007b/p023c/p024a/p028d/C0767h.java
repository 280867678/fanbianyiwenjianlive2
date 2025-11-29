package p007b.p023c.p024a.p028d;

/* renamed from: b.c.a.d.h */
public class C0767h extends C0759a {

    /* renamed from: k */
    public C0766g f566k = new C0766g();

    /* renamed from: l */
    public C0766g f567l = new C0766g();

    /* renamed from: m */
    public C0766g f568m = new C0766g();

    /* renamed from: n */
    public C0766g f569n = new C0766g();

    /* renamed from: o */
    public int f570o = 1;

    /* renamed from: p */
    public int f571p = 0;

    /* renamed from: q */
    public long f572q;

    /* renamed from: r */
    public long f573r;

    /* renamed from: s */
    public long f574s;

    public C0767h() {
        this.f521c = 101;
    }

    /* renamed from: a */
    public void mo11671a(int i, int i2) {
        C0766g gVar;
        if (i == 0) {
            gVar = this.f566k;
        } else if (i == 1) {
            gVar = this.f568m;
        } else if (i == 2) {
            gVar = this.f567l;
        } else if (i == 3) {
            C0766g gVar2 = this.f569n;
            gVar2.f565d = gVar2.f564c - gVar2.f563b;
            gVar2.f562a = i2;
            this.f571p = (int) (((long) this.f571p) + gVar2.f565d);
            this.f570o = i2;
            return;
        } else {
            return;
        }
        gVar.f565d = gVar.f564c - gVar.f563b;
        gVar.f562a = i2;
        this.f571p = (int) (((long) this.f571p) + gVar.f565d);
    }

    /* renamed from: a */
    public void mo11672a(int i, long j) {
        C0766g gVar;
        if (i == 0) {
            gVar = this.f566k;
        } else if (i == 1) {
            gVar = this.f568m;
        } else if (i == 2) {
            gVar = this.f567l;
        } else {
            if (i == 3) {
                gVar = this.f569n;
            }
            this.f573r = j;
        }
        gVar.f564c = j;
        this.f573r = j;
    }

    /* renamed from: b */
    public void mo11673b(int i, long j) {
        C0766g gVar;
        if (i == 0) {
            this.f566k.f563b = j;
            this.f572q = j;
            return;
        }
        if (i == 1) {
            gVar = this.f568m;
        } else if (i == 2) {
            gVar = this.f567l;
        } else if (i == 3) {
            gVar = this.f569n;
        } else {
            return;
        }
        gVar.f563b = j;
    }

    @Override // p007b.p023c.p024a.p028d.C0759a, p007b.p023c.p024a.p028d.C0759a
    public C0767h clone() {
        return (C0767h) super.clone();
    }

    /* renamed from: j */
    public long mo11674j() {
        return this.f573r;
    }

    /* renamed from: k */
    public C0766g mo11675k() {
        return this.f567l;
    }

    /* renamed from: l */
    public C0766g mo11676l() {
        return this.f568m;
    }

    /* renamed from: m */
    public C0766g mo11677m() {
        return this.f566k;
    }

    /* renamed from: n */
    public C0766g mo11678n() {
        return this.f569n;
    }

    /* renamed from: o */
    public long mo11679o() {
        return this.f572q;
    }

    /* renamed from: p */
    public int mo11680p() {
        return this.f570o;
    }

    /* renamed from: q */
    public int mo11681q() {
        return this.f571p;
    }

    public String toString() {
        return "PreRequstReportItem {phaseQuery=" + this.f566k + ", phaseDLHlsList=" + this.f567l + ", phaseHole=" + this.f568m + ", phaseRequest=" + this.f569n + ", state=" + this.f570o + ", totalConsume=" + this.f571p + ", startTime=" + this.f572q + ", endTime=" + this.f573r + ", timeStamp=" + this.f574s + '}';
    }
}
