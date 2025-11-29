package p067e.p170j.p171a.p172a.p179m0.p184v;

import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.v.n */
/* loaded from: classes.dex */
public final class TrackFragment {

    /* renamed from: a */
    public DefaultSampleValues f14357a;

    /* renamed from: b */
    public long f14358b;

    /* renamed from: c */
    public long f14359c;

    /* renamed from: d */
    public long f14360d;

    /* renamed from: e */
    public int f14361e;

    /* renamed from: f */
    public int f14362f;

    /* renamed from: g */
    public long[] f14363g;

    /* renamed from: h */
    public int[] f14364h;

    /* renamed from: i */
    public int[] f14365i;

    /* renamed from: j */
    public int[] f14366j;

    /* renamed from: k */
    public long[] f14367k;

    /* renamed from: l */
    public boolean[] f14368l;

    /* renamed from: m */
    public boolean f14369m;

    /* renamed from: n */
    public boolean[] f14370n;

    /* renamed from: o */
    public TrackEncryptionBox f14371o;

    /* renamed from: p */
    public int f14372p;

    /* renamed from: q */
    public ParsableByteArray f14373q;

    /* renamed from: r */
    public boolean f14374r;

    /* renamed from: s */
    public long f14375s;

    /* renamed from: a */
    public void m8054a() {
        this.f14361e = 0;
        this.f14375s = 0L;
        this.f14369m = false;
        this.f14374r = false;
        this.f14371o = null;
    }

    /* renamed from: b */
    public void m8049b(int i) {
        ParsableByteArray vVar = this.f14373q;
        if (vVar == null || vVar.m6118d() < i) {
            this.f14373q = new ParsableByteArray(i);
        }
        this.f14372p = i;
        this.f14369m = true;
        this.f14374r = true;
    }

    /* renamed from: c */
    public boolean m8048c(int i) {
        return this.f14369m && this.f14370n[i];
    }

    /* renamed from: a */
    public void m8052a(int i, int i2) {
        this.f14361e = i;
        this.f14362f = i2;
        int[] iArr = this.f14364h;
        if (iArr == null || iArr.length < i) {
            this.f14363g = new long[i];
            this.f14364h = new int[i];
        }
        int[] iArr2 = this.f14365i;
        if (iArr2 == null || iArr2.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.f14365i = new int[i3];
            this.f14366j = new int[i3];
            this.f14367k = new long[i3];
            this.f14368l = new boolean[i3];
            this.f14370n = new boolean[i3];
        }
    }

    /* renamed from: a */
    public void m8051a(ExtractorInput hVar) throws IOException, InterruptedException {
        hVar.readFully(this.f14373q.f16474a, 0, this.f14372p);
        this.f14373q.m6115e(0);
        this.f14374r = false;
    }

    /* renamed from: a */
    public void m8050a(ParsableByteArray vVar) {
        vVar.m6123a(this.f14373q.f16474a, 0, this.f14372p);
        this.f14373q.m6115e(0);
        this.f14374r = false;
    }

    /* renamed from: a */
    public long m8053a(int i) {
        return this.f14367k[i] + this.f14366j[i];
    }
}
