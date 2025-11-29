package com.google.android.exoplayer2.extractor.p199c;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6193h;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6194i;
import com.google.android.exoplayer2.extractor.C6196j;
import com.google.android.exoplayer2.extractor.C6197k;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.c.b */
/* loaded from: classes4.dex */
public final class C6108b implements AbstractC6138e {

    /* renamed from: e */
    public static final int f18292e = 1;

    /* renamed from: f */
    public static final int f18293f = 2;

    /* renamed from: g */
    private static final int f18294g = 131072;

    /* renamed from: h */
    private static final int f18295h = 16384;

    /* renamed from: i */
    private static final int f18296i = 10;

    /* renamed from: j */
    private static final int f18297j = -128000;

    /* renamed from: n */
    private static final int f18301n = 0;

    /* renamed from: A */
    private long f18302A;

    /* renamed from: B */
    private int f18303B;

    /* renamed from: o */
    private final int f18304o;

    /* renamed from: p */
    private final long f18305p;

    /* renamed from: q */
    private final C6836r f18306q;

    /* renamed from: r */
    private final C6197k f18307r;

    /* renamed from: s */
    private final C6194i f18308s;

    /* renamed from: t */
    private final C6196j f18309t;

    /* renamed from: u */
    private AbstractC6187g f18310u;

    /* renamed from: v */
    private AbstractC6234o f18311v;

    /* renamed from: w */
    private int f18312w;

    /* renamed from: x */
    private Metadata f18313x;

    /* renamed from: y */
    private AbstractC6111b f18314y;

    /* renamed from: z */
    private long f18315z;

    /* renamed from: d */
    public static final AbstractC6193h f18291d = new AbstractC6193h() { // from class: com.google.android.exoplayer2.extractor.c.b.1
        @Override // com.google.android.exoplayer2.extractor.AbstractC6193h
        /* renamed from: a */
        public AbstractC6138e[] mo50174a() {
            return new AbstractC6138e[]{new C6108b()};
        }
    };

    /* renamed from: k */
    private static final int f18298k = C6812ad.m47729h("Xing");

    /* renamed from: l */
    private static final int f18299l = C6812ad.m47729h("Info");

    /* renamed from: m */
    private static final int f18300m = C6812ad.m47729h("VBRI");

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.c.b$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6110a {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.extractor.c.b$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6111b extends AbstractC6199m {
        /* renamed from: a */
        long mo50522a(long j);
    }

    /* renamed from: a */
    private static boolean m50530a(int i, long j) {
        return ((long) (i & f18297j)) == (j & (-128000));
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    public C6108b() {
        this(0);
    }

    public C6108b(int i) {
        this(i, C6011c.f17743b);
    }

    public C6108b(int i, long j) {
        this.f18304o = i;
        this.f18305p = j;
        this.f18306q = new C6836r(10);
        this.f18307r = new C6197k();
        this.f18308s = new C6194i();
        this.f18315z = C6011c.f17743b;
        this.f18309t = new C6196j();
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public boolean mo49131a(AbstractC6140f fVar) throws IOException, InterruptedException {
        return m50529a(fVar, true);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        this.f18310u = gVar;
        this.f18311v = this.f18310u.mo49039a(0, 1);
        this.f18310u.mo49041a();
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        this.f18312w = 0;
        this.f18315z = C6011c.f17743b;
        this.f18302A = 0L;
        this.f18303B = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        if (this.f18312w == 0) {
            try {
                m50529a(fVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f18314y == null) {
            this.f18314y = m50526c(fVar);
            AbstractC6111b bVar = this.f18314y;
            if (bVar == null || (!bVar.mo50192a() && (this.f18304o & 1) != 0)) {
                this.f18314y = m50525d(fVar);
            }
            this.f18310u.mo49036a(this.f18314y);
            this.f18311v.mo48808a(Format.m51133a((String) null, this.f18307r.f18958c, (String) null, -1, 4096, this.f18307r.f18961f, this.f18307r.f18960e, -1, this.f18308s.f18946b, this.f18308s.f18947c, (List<byte[]>) null, (DrmInitData) null, 0, (String) null, (this.f18304o & 2) != 0 ? null : this.f18313x));
        }
        return m50527b(fVar);
    }

    /* renamed from: b */
    private int m50527b(AbstractC6140f fVar) throws IOException, InterruptedException {
        if (this.f18303B == 0) {
            fVar.mo50447a();
            if (!fVar.mo50437b(this.f18306q.f22633a, 0, 4, true)) {
                return -1;
            }
            this.f18306q.m47596c(0);
            int s = this.f18306q.m47577s();
            if (!m50530a(s, this.f18312w) || C6197k.m50286a(s) == -1) {
                fVar.mo50440b(1);
                this.f18312w = 0;
                return 0;
            }
            C6197k.m50285a(s, this.f18307r);
            if (this.f18315z == C6011c.f17743b) {
                this.f18315z = this.f18314y.mo50522a(fVar.mo50436c());
                if (this.f18305p != C6011c.f17743b) {
                    this.f18315z += this.f18305p - this.f18314y.mo50522a(0L);
                }
            }
            this.f18303B = this.f18307r.f18959d;
        }
        int a = this.f18311v.mo48805a(fVar, this.f18303B, true);
        if (a == -1) {
            return -1;
        }
        this.f18303B -= a;
        if (this.f18303B > 0) {
            return 0;
        }
        this.f18311v.mo48812a(this.f18315z + ((this.f18302A * 1000000) / this.f18307r.f18960e), 1, this.f18307r.f18959d, 0, null);
        this.f18302A += this.f18307r.f18963h;
        this.f18303B = 0;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a3, code lost:
        if (r14 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a5, code lost:
        r13.mo50440b(r4 + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00aa, code lost:
        r13.mo50447a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ad, code lost:
        r12.f18312w = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00af, code lost:
        return true;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m50529a(com.google.android.exoplayer2.extractor.AbstractC6140f r13, boolean r14) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r12 = this;
            if (r14 == 0) goto L5
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L7
        L5:
            r0 = 131072(0x20000, float:1.83671E-40)
        L7:
            r13.mo50447a()
            long r1 = r13.mo50436c()
            r3 = 0
            r5 = 1
            r6 = 0
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 != 0) goto L45
            int r1 = r12.f18304o
            r1 = r1 & 2
            if (r1 == 0) goto L1e
            r1 = 1
            goto L1f
        L1e:
            r1 = 0
        L1f:
            if (r1 == 0) goto L24
            com.google.android.exoplayer2.metadata.id3.a$a r1 = com.google.android.exoplayer2.extractor.C6194i.f18942a
            goto L25
        L24:
            r1 = 0
        L25:
            com.google.android.exoplayer2.extractor.j r2 = r12.f18309t
            com.google.android.exoplayer2.metadata.Metadata r1 = r2.m50287a(r13, r1)
            r12.f18313x = r1
            com.google.android.exoplayer2.metadata.Metadata r1 = r12.f18313x
            if (r1 == 0) goto L36
            com.google.android.exoplayer2.extractor.i r2 = r12.f18308s
            r2.m50289a(r1)
        L36:
            long r1 = r13.mo50441b()
            int r2 = (int) r1
            if (r14 != 0) goto L40
            r13.mo50440b(r2)
        L40:
            r4 = r2
            r1 = 0
            r2 = 0
            r3 = 0
            goto L49
        L45:
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
        L49:
            com.google.android.exoplayer2.util.r r7 = r12.f18306q
            byte[] r7 = r7.f22633a
            if (r1 <= 0) goto L51
            r8 = 1
            goto L52
        L51:
            r8 = 0
        L52:
            r9 = 4
            boolean r7 = r13.mo50437b(r7, r6, r9, r8)
            if (r7 != 0) goto L5a
            goto La3
        L5a:
            com.google.android.exoplayer2.util.r r7 = r12.f18306q
            r7.m47596c(r6)
            com.google.android.exoplayer2.util.r r7 = r12.f18306q
            int r7 = r7.m47577s()
            if (r2 == 0) goto L6e
            long r10 = (long) r2
            boolean r8 = m50530a(r7, r10)
            if (r8 == 0) goto L75
        L6e:
            int r8 = com.google.android.exoplayer2.extractor.C6197k.m50286a(r7)
            r10 = -1
            if (r8 != r10) goto L96
        L75:
            int r1 = r3 + 1
            if (r3 != r0) goto L84
            if (r14 == 0) goto L7c
            return r6
        L7c:
            com.google.android.exoplayer2.ParserException r13 = new com.google.android.exoplayer2.ParserException
            java.lang.String r14 = "Searched too many bytes."
            r13.<init>(r14)
            throw r13
        L84:
            if (r14 == 0) goto L8f
            r13.mo50447a()
            int r2 = r4 + r1
            r13.mo50435c(r2)
            goto L92
        L8f:
            r13.mo50440b(r5)
        L92:
            r3 = r1
            r1 = 0
            r2 = 0
            goto L49
        L96:
            int r1 = r1 + 1
            if (r1 != r5) goto La1
            com.google.android.exoplayer2.extractor.k r2 = r12.f18307r
            com.google.android.exoplayer2.extractor.C6197k.m50285a(r7, r2)
            r2 = r7
            goto Lb0
        La1:
            if (r1 != r9) goto Lb0
        La3:
            if (r14 == 0) goto Laa
            int r4 = r4 + r3
            r13.mo50440b(r4)
            goto Lad
        Laa:
            r13.mo50447a()
        Lad:
            r12.f18312w = r2
            return r5
        Lb0:
            int r8 = r8 + (-4)
            r13.mo50435c(r8)
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p199c.C6108b.m50529a(com.google.android.exoplayer2.extractor.f, boolean):boolean");
    }

    /* renamed from: c */
    private AbstractC6111b m50526c(AbstractC6140f fVar) throws IOException, InterruptedException {
        int i;
        C6836r rVar = new C6836r(this.f18307r.f18959d);
        fVar.mo50434c(rVar.f22633a, 0, this.f18307r.f18959d);
        if ((this.f18307r.f18957b & 1) != 0) {
            if (this.f18307r.f18961f != 1) {
                i = 36;
            }
            i = 21;
        } else {
            if (this.f18307r.f18961f == 1) {
                i = 13;
            }
            i = 21;
        }
        int a = m50528a(rVar, i);
        if (a == f18298k || a == f18299l) {
            C6113d a2 = C6113d.m50521a(fVar.mo50433d(), fVar.mo50436c(), this.f18307r, rVar);
            if (a2 != null && !this.f18308s.m50291a()) {
                fVar.mo50447a();
                fVar.mo50435c(i + 141);
                fVar.mo50434c(this.f18306q.f22633a, 0, 3);
                this.f18306q.m47596c(0);
                this.f18308s.m50290a(this.f18306q.m47583m());
            }
            fVar.mo50440b(this.f18307r.f18959d);
            return (a2 == null || a2.mo50192a() || a != f18299l) ? a2 : m50525d(fVar);
        } else if (a == f18300m) {
            C6112c a3 = C6112c.m50524a(fVar.mo50433d(), fVar.mo50436c(), this.f18307r, rVar);
            fVar.mo50440b(this.f18307r.f18959d);
            return a3;
        } else {
            fVar.mo50447a();
            return null;
        }
    }

    /* renamed from: d */
    private AbstractC6111b m50525d(AbstractC6140f fVar) throws IOException, InterruptedException {
        fVar.mo50434c(this.f18306q.f22633a, 0, 4);
        this.f18306q.m47596c(0);
        C6197k.m50285a(this.f18306q.m47577s(), this.f18307r);
        return new C6107a(fVar.mo50433d(), fVar.mo50436c(), this.f18307r);
    }

    /* renamed from: a */
    private static int m50528a(C6836r rVar, int i) {
        if (rVar.m47597c() >= i + 4) {
            rVar.m47596c(i);
            int s = rVar.m47577s();
            if (s == f18298k || s == f18299l) {
                return s;
            }
        }
        if (rVar.m47597c() < 40) {
            return 0;
        }
        rVar.m47596c(36);
        int s2 = rVar.m47577s();
        int i2 = f18300m;
        if (s2 == i2) {
            return i2;
        }
        return 0;
    }
}
