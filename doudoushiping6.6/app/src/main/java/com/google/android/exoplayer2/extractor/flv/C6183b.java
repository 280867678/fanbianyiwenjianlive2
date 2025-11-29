package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6193h;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.flv.b */
/* loaded from: classes4.dex */
public final class C6183b implements AbstractC6138e {

    /* renamed from: e */
    private static final int f18874e = 1;

    /* renamed from: f */
    private static final int f18875f = 2;

    /* renamed from: g */
    private static final int f18876g = 3;

    /* renamed from: h */
    private static final int f18877h = 4;

    /* renamed from: i */
    private static final int f18878i = 9;

    /* renamed from: j */
    private static final int f18879j = 11;

    /* renamed from: k */
    private static final int f18880k = 8;

    /* renamed from: l */
    private static final int f18881l = 9;

    /* renamed from: m */
    private static final int f18882m = 18;

    /* renamed from: A */
    private boolean f18884A;

    /* renamed from: B */
    private C6182a f18885B;

    /* renamed from: C */
    private C6186d f18886C;

    /* renamed from: t */
    private AbstractC6187g f18892t;

    /* renamed from: w */
    private int f18895w;

    /* renamed from: x */
    private int f18896x;

    /* renamed from: y */
    private int f18897y;

    /* renamed from: z */
    private long f18898z;

    /* renamed from: d */
    public static final AbstractC6193h f18873d = new AbstractC6193h() { // from class: com.google.android.exoplayer2.extractor.flv.b.1
        @Override // com.google.android.exoplayer2.extractor.AbstractC6193h
        /* renamed from: a */
        public AbstractC6138e[] mo50174a() {
            return new AbstractC6138e[]{new C6183b()};
        }
    };

    /* renamed from: n */
    private static final int f18883n = C6812ad.m47729h("FLV");

    /* renamed from: o */
    private final C6836r f18887o = new C6836r(4);

    /* renamed from: p */
    private final C6836r f18888p = new C6836r(9);

    /* renamed from: q */
    private final C6836r f18889q = new C6836r(11);

    /* renamed from: r */
    private final C6836r f18890r = new C6836r();

    /* renamed from: s */
    private final C6185c f18891s = new C6185c();

    /* renamed from: u */
    private int f18893u = 1;

    /* renamed from: v */
    private long f18894v = C6011c.f17743b;

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public boolean mo49131a(AbstractC6140f fVar) throws IOException, InterruptedException {
        fVar.mo50434c(this.f18887o.f22633a, 0, 3);
        this.f18887o.m47596c(0);
        if (this.f18887o.m47583m() != f18883n) {
            return false;
        }
        fVar.mo50434c(this.f18887o.f22633a, 0, 2);
        this.f18887o.m47596c(0);
        if ((this.f18887o.m47587i() & 250) != 0) {
            return false;
        }
        fVar.mo50434c(this.f18887o.f22633a, 0, 4);
        this.f18887o.m47596c(0);
        int s = this.f18887o.m47577s();
        fVar.mo50447a();
        fVar.mo50435c(s);
        fVar.mo50434c(this.f18887o.f22633a, 0, 4);
        this.f18887o.m47596c(0);
        return this.f18887o.m47577s() == 0;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        this.f18892t = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        this.f18893u = 1;
        this.f18894v = C6011c.f17743b;
        this.f18895w = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        while (true) {
            int i = this.f18893u;
            if (i != 1) {
                if (i == 2) {
                    m50319c(fVar);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    } else if (m50317e(fVar)) {
                        return 0;
                    }
                } else if (!m50318d(fVar)) {
                    return -1;
                }
            } else if (!m50320b(fVar)) {
                return -1;
            }
        }
    }

    /* renamed from: b */
    private boolean m50320b(AbstractC6140f fVar) throws IOException, InterruptedException {
        boolean z = false;
        if (!fVar.mo50442a(this.f18888p.f22633a, 0, 9, true)) {
            return false;
        }
        this.f18888p.m47596c(0);
        this.f18888p.m47594d(4);
        int h = this.f18888p.m47588h();
        boolean z2 = (h & 4) != 0;
        if ((h & 1) != 0) {
            z = true;
        }
        if (z2 && this.f18885B == null) {
            this.f18885B = new C6182a(this.f18892t.mo49039a(8, 1));
        }
        if (z && this.f18886C == null) {
            this.f18886C = new C6186d(this.f18892t.mo49039a(9, 2));
        }
        this.f18892t.mo49041a();
        this.f18895w = (this.f18888p.m47577s() - 9) + 4;
        this.f18893u = 2;
        return true;
    }

    /* renamed from: c */
    private void m50319c(AbstractC6140f fVar) throws IOException, InterruptedException {
        fVar.mo50440b(this.f18895w);
        this.f18895w = 0;
        this.f18893u = 3;
    }

    /* renamed from: d */
    private boolean m50318d(AbstractC6140f fVar) throws IOException, InterruptedException {
        if (!fVar.mo50442a(this.f18889q.f22633a, 0, 11, true)) {
            return false;
        }
        this.f18889q.m47596c(0);
        this.f18896x = this.f18889q.m47588h();
        this.f18897y = this.f18889q.m47583m();
        this.f18898z = this.f18889q.m47583m();
        this.f18898z = ((this.f18889q.m47588h() << 24) | this.f18898z) * 1000;
        this.f18889q.m47594d(3);
        this.f18893u = 4;
        return true;
    }

    /* renamed from: e */
    private boolean m50317e(AbstractC6140f fVar) throws IOException, InterruptedException {
        boolean z = true;
        if (this.f18896x == 8 && this.f18885B != null) {
            m50321a();
            this.f18885B.m50322b(m50316f(fVar), this.f18894v + this.f18898z);
        } else if (this.f18896x == 9 && this.f18886C != null) {
            m50321a();
            this.f18886C.m50322b(m50316f(fVar), this.f18894v + this.f18898z);
        } else if (this.f18896x != 18 || this.f18884A) {
            fVar.mo50440b(this.f18897y);
            z = false;
        } else {
            this.f18891s.m50322b(m50316f(fVar), this.f18898z);
            long b = this.f18891s.m50314b();
            if (b != C6011c.f17743b) {
                this.f18892t.mo49036a(new AbstractC6199m.C6201b(b));
                this.f18884A = true;
            }
        }
        this.f18895w = 4;
        this.f18893u = 2;
        return z;
    }

    /* renamed from: f */
    private C6836r m50316f(AbstractC6140f fVar) throws IOException, InterruptedException {
        if (this.f18897y > this.f18890r.m47593e()) {
            C6836r rVar = this.f18890r;
            rVar.m47601a(new byte[Math.max(rVar.m47593e() * 2, this.f18897y)], 0);
        } else {
            this.f18890r.m47596c(0);
        }
        this.f18890r.m47598b(this.f18897y);
        fVar.mo50438b(this.f18890r.f22633a, 0, this.f18897y);
        return this.f18890r;
    }

    /* renamed from: a */
    private void m50321a() {
        if (!this.f18884A) {
            this.f18892t.mo49036a(new AbstractC6199m.C6201b(C6011c.f17743b));
            this.f18884A = true;
        }
        if (this.f18894v == C6011c.f17743b) {
            this.f18894v = this.f18891s.m50314b() == C6011c.f17743b ? -this.f18898z : 0L;
        }
    }
}
