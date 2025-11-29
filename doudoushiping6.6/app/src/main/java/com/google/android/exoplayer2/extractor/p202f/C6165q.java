package com.google.android.exoplayer2.extractor.p202f;

import android.support.p019v4.view.InputDeviceCompat;
import android.util.SparseArray;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6193h;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6809aa;
import com.google.android.exoplayer2.util.C6835q;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.f.q */
/* loaded from: classes4.dex */
public final class C6165q implements AbstractC6138e {

    /* renamed from: d */
    public static final AbstractC6193h f18753d = new AbstractC6193h() { // from class: com.google.android.exoplayer2.extractor.f.q.1
        @Override // com.google.android.exoplayer2.extractor.AbstractC6193h
        /* renamed from: a */
        public AbstractC6138e[] mo50174a() {
            return new AbstractC6138e[]{new C6165q()};
        }
    };

    /* renamed from: e */
    public static final int f18754e = 189;

    /* renamed from: f */
    public static final int f18755f = 192;

    /* renamed from: g */
    public static final int f18756g = 224;

    /* renamed from: h */
    public static final int f18757h = 224;

    /* renamed from: i */
    public static final int f18758i = 240;

    /* renamed from: j */
    private static final int f18759j = 442;

    /* renamed from: k */
    private static final int f18760k = 443;

    /* renamed from: l */
    private static final int f18761l = 1;

    /* renamed from: m */
    private static final int f18762m = 441;

    /* renamed from: n */
    private static final int f18763n = 256;

    /* renamed from: o */
    private static final long f18764o = 1048576;

    /* renamed from: p */
    private static final long f18765p = 8192;

    /* renamed from: q */
    private final C6809aa f18766q;

    /* renamed from: r */
    private final SparseArray<C6167a> f18767r;

    /* renamed from: s */
    private final C6836r f18768s;

    /* renamed from: t */
    private boolean f18769t;

    /* renamed from: u */
    private boolean f18770u;

    /* renamed from: v */
    private boolean f18771v;

    /* renamed from: w */
    private long f18772w;

    /* renamed from: x */
    private AbstractC6187g f18773x;

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    public C6165q() {
        this(new C6809aa(0L));
    }

    public C6165q(C6809aa aaVar) {
        this.f18766q = aaVar;
        this.f18768s = new C6836r(4096);
        this.f18767r = new SparseArray<>();
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public boolean mo49131a(AbstractC6140f fVar) throws IOException, InterruptedException {
        byte[] bArr = new byte[14];
        fVar.mo50434c(bArr, 0, 14);
        if (f18759j != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        fVar.mo50435c(bArr[13] & 7);
        fVar.mo50434c(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        this.f18773x = gVar;
        gVar.mo49036a(new AbstractC6199m.C6201b(C6011c.f17743b));
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        this.f18766q.m47814d();
        for (int i = 0; i < this.f18767r.size(); i++) {
            this.f18767r.valueAt(i).m50357a();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        if (!fVar.mo50437b(this.f18768s.f22633a, 0, 4, true)) {
            return -1;
        }
        this.f18768s.m47596c(0);
        int s = this.f18768s.m47577s();
        if (s == f18762m) {
            return -1;
        }
        if (s == f18759j) {
            fVar.mo50434c(this.f18768s.f22633a, 0, 10);
            this.f18768s.m47596c(9);
            fVar.mo50440b((this.f18768s.m47588h() & 7) + 14);
            return 0;
        } else if (s == 443) {
            fVar.mo50434c(this.f18768s.f22633a, 0, 2);
            this.f18768s.m47596c(0);
            fVar.mo50440b(this.f18768s.m47587i() + 6);
            return 0;
        } else if (((s & InputDeviceCompat.SOURCE_ANY) >> 8) != 1) {
            fVar.mo50440b(1);
            return 0;
        } else {
            int i = s & 255;
            C6167a aVar = this.f18767r.get(i);
            if (!this.f18769t) {
                if (aVar == null) {
                    AbstractC6151h hVar = null;
                    if (i == 189) {
                        hVar = new C6143b();
                        this.f18770u = true;
                        this.f18772w = fVar.mo50436c();
                    } else if ((i & 224) == 192) {
                        hVar = new C6162n();
                        this.f18770u = true;
                        this.f18772w = fVar.mo50436c();
                    } else if ((i & 240) == 224) {
                        hVar = new C6152i();
                        this.f18771v = true;
                        this.f18772w = fVar.mo50436c();
                    }
                    if (hVar != null) {
                        hVar.mo50372a(this.f18773x, new AbstractC6177w.C6181d(i, 256));
                        aVar = new C6167a(hVar, this.f18766q);
                        this.f18767r.put(i, aVar);
                    }
                }
                if (fVar.mo50436c() > ((!this.f18770u || !this.f18771v) ? 1048576L : this.f18772w + 8192)) {
                    this.f18769t = true;
                    this.f18773x.mo49041a();
                }
            }
            fVar.mo50434c(this.f18768s.f22633a, 0, 2);
            this.f18768s.m47596c(0);
            int i2 = this.f18768s.m47587i() + 6;
            if (aVar == null) {
                fVar.mo50440b(i2);
            } else {
                this.f18768s.m47605a(i2);
                fVar.mo50438b(this.f18768s.f22633a, 0, i2);
                this.f18768s.m47596c(6);
                aVar.m50356a(this.f18768s);
                C6836r rVar = this.f18768s;
                rVar.m47598b(rVar.m47593e());
            }
            return 0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.f.q$a */
    /* loaded from: classes4.dex */
    private static final class C6167a {

        /* renamed from: a */
        private static final int f18774a = 64;

        /* renamed from: b */
        private final AbstractC6151h f18775b;

        /* renamed from: c */
        private final C6809aa f18776c;

        /* renamed from: d */
        private final C6835q f18777d = new C6835q(new byte[64]);

        /* renamed from: e */
        private boolean f18778e;

        /* renamed from: f */
        private boolean f18779f;

        /* renamed from: g */
        private boolean f18780g;

        /* renamed from: h */
        private int f18781h;

        /* renamed from: i */
        private long f18782i;

        public C6167a(AbstractC6151h hVar, C6809aa aaVar) {
            this.f18775b = hVar;
            this.f18776c = aaVar;
        }

        /* renamed from: a */
        public void m50357a() {
            this.f18780g = false;
            this.f18775b.mo50374a();
        }

        /* renamed from: a */
        public void m50356a(C6836r rVar) throws ParserException {
            rVar.m47600a(this.f18777d.f22629a, 0, 3);
            this.f18777d.m47628a(0);
            m50355b();
            rVar.m47600a(this.f18777d.f22629a, 0, this.f18781h);
            this.f18777d.m47628a(0);
            m50354c();
            this.f18775b.mo50373a(this.f18782i, true);
            this.f18775b.mo50371a(rVar);
            this.f18775b.mo50370b();
        }

        /* renamed from: b */
        private void m50355b() {
            this.f18777d.m47621b(8);
            this.f18778e = this.f18777d.m47615e();
            this.f18779f = this.f18777d.m47615e();
            this.f18777d.m47621b(6);
            this.f18781h = this.f18777d.m47618c(8);
        }

        /* renamed from: c */
        private void m50354c() {
            this.f18782i = 0L;
            if (this.f18778e) {
                this.f18777d.m47621b(4);
                this.f18777d.m47621b(1);
                this.f18777d.m47621b(1);
                long c = (this.f18777d.m47618c(3) << 30) | (this.f18777d.m47618c(15) << 15) | this.f18777d.m47618c(15);
                this.f18777d.m47621b(1);
                if (!this.f18780g && this.f18779f) {
                    this.f18777d.m47621b(4);
                    this.f18777d.m47621b(1);
                    this.f18777d.m47621b(1);
                    this.f18777d.m47621b(1);
                    this.f18776c.m47817b((this.f18777d.m47618c(3) << 30) | (this.f18777d.m47618c(15) << 15) | this.f18777d.m47618c(15));
                    this.f18780g = true;
                }
                this.f18782i = this.f18776c.m47817b(c);
            }
        }
    }
}
