package com.google.android.exoplayer2.extractor.p200d;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.extractor.d.h */
/* loaded from: classes4.dex */
public abstract class AbstractC6126h {

    /* renamed from: a */
    private static final int f18389a = 0;

    /* renamed from: b */
    private static final int f18390b = 1;

    /* renamed from: c */
    private static final int f18391c = 2;

    /* renamed from: d */
    private static final int f18392d = 3;

    /* renamed from: e */
    private final C6122d f18393e = new C6122d();

    /* renamed from: f */
    private AbstractC6234o f18394f;

    /* renamed from: g */
    private AbstractC6187g f18395g;

    /* renamed from: h */
    private AbstractC6124f f18396h;

    /* renamed from: i */
    private long f18397i;

    /* renamed from: j */
    private long f18398j;

    /* renamed from: k */
    private long f18399k;

    /* renamed from: l */
    private int f18400l;

    /* renamed from: m */
    private int f18401m;

    /* renamed from: n */
    private C6128a f18402n;

    /* renamed from: o */
    private long f18403o;

    /* renamed from: p */
    private boolean f18404p;

    /* renamed from: q */
    private boolean f18405q;

    /* renamed from: a */
    protected abstract boolean mo50467a(C6836r rVar, long j, C6128a aVar) throws IOException, InterruptedException;

    /* renamed from: b */
    protected abstract long mo50465b(C6836r rVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.extractor.d.h$a */
    /* loaded from: classes4.dex */
    public static class C6128a {

        /* renamed from: a */
        Format f18406a;

        /* renamed from: b */
        AbstractC6124f f18407b;

        C6128a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m50485a(AbstractC6187g gVar, AbstractC6234o oVar) {
        this.f18395g = gVar;
        this.f18394f = oVar;
        mo50466a(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo50466a(boolean z) {
        if (z) {
            this.f18402n = new C6128a();
            this.f18398j = 0L;
            this.f18400l = 0;
        } else {
            this.f18400l = 1;
        }
        this.f18397i = -1L;
        this.f18399k = 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m50488a(long j, long j2) {
        this.f18393e.m50500a();
        if (j == 0) {
            mo50466a(!this.f18404p);
        } else if (this.f18400l != 0) {
            this.f18397i = this.f18396h.mo50482a(j2);
            this.f18400l = 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final int m50486a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        int i = this.f18400l;
        if (i == 0) {
            return m50487a(fVar);
        }
        if (i == 1) {
            fVar.mo50440b((int) this.f18398j);
            this.f18400l = 2;
            return 0;
        } else if (i == 2) {
            return m50483b(fVar, lVar);
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    private int m50487a(AbstractC6140f fVar) throws IOException, InterruptedException {
        boolean z = true;
        while (z) {
            if (!this.f18393e.m50498a(fVar)) {
                this.f18400l = 3;
                return -1;
            }
            this.f18403o = fVar.mo50436c() - this.f18398j;
            z = mo50467a(this.f18393e.m50496c(), this.f18398j, this.f18402n);
            if (z) {
                this.f18398j = fVar.mo50436c();
            }
        }
        this.f18401m = this.f18402n.f18406a.f17213v;
        if (!this.f18405q) {
            this.f18394f.mo48808a(this.f18402n.f18406a);
            this.f18405q = true;
        }
        if (this.f18402n.f18407b != null) {
            this.f18396h = this.f18402n.f18407b;
        } else if (fVar.mo50433d() == -1) {
            this.f18396h = new C6129b();
        } else {
            C6123e b = this.f18393e.m50497b();
            this.f18396h = new C6115a(this.f18398j, fVar.mo50433d(), this, b.f18380l + b.f18381m, b.f18375g);
        }
        this.f18402n = null;
        this.f18400l = 2;
        this.f18393e.m50495d();
        return 0;
    }

    /* renamed from: b */
    private int m50483b(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        long a = this.f18396h.mo50481a(fVar);
        if (a >= 0) {
            lVar.f18964a = a;
            return 1;
        }
        if (a < -1) {
            mo50464c(-(a + 2));
        }
        if (!this.f18404p) {
            this.f18395g.mo49036a(this.f18396h.mo50480c());
            this.f18404p = true;
        }
        if (this.f18403o > 0 || this.f18393e.m50498a(fVar)) {
            this.f18403o = 0L;
            C6836r c = this.f18393e.m50496c();
            long b = mo50465b(c);
            if (b >= 0) {
                long j = this.f18399k;
                if (j + b >= this.f18397i) {
                    long a2 = m50489a(j);
                    this.f18394f.mo48801a(c, c.m47597c());
                    this.f18394f.mo48812a(a2, 1, c.m47597c(), 0, null);
                    this.f18397i = -1L;
                }
            }
            this.f18399k += b;
            return 0;
        }
        this.f18400l = 3;
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public long m50489a(long j) {
        return (j * 1000000) / this.f18401m;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public long m50484b(long j) {
        return (this.f18401m * j) / 1000000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo50464c(long j) {
        this.f18399k = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.d.h$b */
    /* loaded from: classes4.dex */
    public static final class C6129b implements AbstractC6124f {
        @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6124f
        /* renamed from: a */
        public long mo50482a(long j) {
            return 0L;
        }

        @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6124f
        /* renamed from: a */
        public long mo50481a(AbstractC6140f fVar) throws IOException, InterruptedException {
            return -1L;
        }

        private C6129b() {
        }

        @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6124f
        /* renamed from: c */
        public AbstractC6199m mo50480c() {
            return new AbstractC6199m.C6201b(C6011c.f17743b);
        }
    }
}
