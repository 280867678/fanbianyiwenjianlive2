package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6193h;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6194i;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.extractor.C6233n;
import com.google.android.exoplayer2.extractor.mp4.AbstractC6208a;
import com.google.android.exoplayer2.extractor.mp4.AtomParsers;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6830o;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.f */
/* loaded from: classes4.dex */
public final class C6221f implements AbstractC6138e, AbstractC6199m {

    /* renamed from: e */
    public static final int f19210e = 1;

    /* renamed from: f */
    private static final int f19211f = 0;

    /* renamed from: g */
    private static final int f19212g = 1;

    /* renamed from: h */
    private static final int f19213h = 2;

    /* renamed from: j */
    private static final long f19215j = 262144;

    /* renamed from: k */
    private static final long f19216k = 10485760;

    /* renamed from: A */
    private long[][] f19217A;

    /* renamed from: B */
    private int f19218B;

    /* renamed from: C */
    private long f19219C;

    /* renamed from: D */
    private boolean f19220D;

    /* renamed from: l */
    private final int f19221l;

    /* renamed from: m */
    private final C6836r f19222m;

    /* renamed from: n */
    private final C6836r f19223n;

    /* renamed from: o */
    private final C6836r f19224o;

    /* renamed from: p */
    private final ArrayDeque<AbstractC6208a.C6209a> f19225p;

    /* renamed from: q */
    private int f19226q;

    /* renamed from: r */
    private int f19227r;

    /* renamed from: s */
    private long f19228s;

    /* renamed from: t */
    private int f19229t;

    /* renamed from: u */
    private C6836r f19230u;

    /* renamed from: v */
    private int f19231v;

    /* renamed from: w */
    private int f19232w;

    /* renamed from: x */
    private int f19233x;

    /* renamed from: y */
    private AbstractC6187g f19234y;

    /* renamed from: z */
    private C6224b[] f19235z;

    /* renamed from: d */
    public static final AbstractC6193h f19209d = new AbstractC6193h() { // from class: com.google.android.exoplayer2.extractor.mp4.f.1
        @Override // com.google.android.exoplayer2.extractor.AbstractC6193h
        /* renamed from: a */
        public AbstractC6138e[] mo50174a() {
            return new AbstractC6138e[]{new C6221f()};
        }
    };

    /* renamed from: i */
    private static final int f19214i = C6812ad.m47729h("qt  ");

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.f$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6223a {
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: a */
    public boolean mo50192a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    public C6221f() {
        this(0);
    }

    public C6221f(int i) {
        this.f19221l = i;
        this.f19224o = new C6836r(16);
        this.f19225p = new ArrayDeque<>();
        this.f19222m = new C6836r(C6830o.f22601a);
        this.f19223n = new C6836r(4);
        this.f19231v = -1;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public boolean mo49131a(AbstractC6140f fVar) throws IOException, InterruptedException {
        return C6227h.m50161b(fVar);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        this.f19234y = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        this.f19225p.clear();
        this.f19229t = 0;
        this.f19231v = -1;
        this.f19232w = 0;
        this.f19233x = 0;
        if (j == 0) {
            m50176d();
        } else if (this.f19235z != null) {
            m50175d(j2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        while (true) {
            int i = this.f19226q;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return m50177c(fVar, lVar);
                    }
                    throw new IllegalStateException();
                } else if (m50179b(fVar, lVar)) {
                    return 1;
                }
            } else if (!m50180b(fVar)) {
                return -1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: b */
    public long mo50183b() {
        return this.f19219C;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
    /* renamed from: b */
    public AbstractC6199m.C6200a mo50181b(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int b;
        C6224b[] bVarArr = this.f19235z;
        if (bVarArr.length == 0) {
            return new AbstractC6199m.C6200a(C6233n.f19292a);
        }
        int i = this.f19218B;
        if (i != -1) {
            C6232l lVar = bVarArr[i].f19237b;
            int a = m50187a(lVar, j);
            if (a == -1) {
                return new AbstractC6199m.C6200a(C6233n.f19292a);
            }
            long j6 = lVar.f19289f[a];
            j2 = lVar.f19286c[a];
            if (j6 >= j || a >= lVar.f19285b - 1 || (b = lVar.m50151b(j)) == -1 || b == a) {
                j5 = -1;
                j4 = -9223372036854775807L;
            } else {
                j4 = lVar.f19289f[b];
                j5 = lVar.f19286c[b];
            }
            j3 = j5;
            j = j6;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -1;
            j4 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            C6224b[] bVarArr2 = this.f19235z;
            if (i2 >= bVarArr2.length) {
                break;
            }
            if (i2 != this.f19218B) {
                C6232l lVar2 = bVarArr2[i2].f19237b;
                long a2 = m50186a(lVar2, j, j2);
                if (j4 != C6011c.f17743b) {
                    j3 = m50186a(lVar2, j4, j3);
                }
                j2 = a2;
            }
            i2++;
        }
        C6233n nVar = new C6233n(j, j2);
        if (j4 == C6011c.f17743b) {
            return new AbstractC6199m.C6200a(nVar);
        }
        return new AbstractC6199m.C6200a(nVar, new C6233n(j4, j3));
    }

    /* renamed from: d */
    private void m50176d() {
        this.f19226q = 0;
        this.f19229t = 0;
    }

    /* renamed from: b */
    private boolean m50180b(AbstractC6140f fVar) throws IOException, InterruptedException {
        if (this.f19229t == 0) {
            if (!fVar.mo50442a(this.f19224o.f22633a, 0, 8, true)) {
                return false;
            }
            this.f19229t = 8;
            this.f19224o.m47596c(0);
            this.f19228s = this.f19224o.m47579q();
            this.f19227r = this.f19224o.m47577s();
        }
        long j = this.f19228s;
        if (j == 1) {
            fVar.mo50438b(this.f19224o.f22633a, 8, 8);
            this.f19229t += 8;
            this.f19228s = this.f19224o.m47612A();
        } else if (j == 0) {
            long d = fVar.mo50433d();
            if (d == -1 && !this.f19225p.isEmpty()) {
                d = this.f19225p.peek().f19102aV;
            }
            if (d != -1) {
                this.f19228s = (d - fVar.mo50436c()) + this.f19229t;
            }
        }
        if (this.f19228s >= this.f19229t) {
            if (m50182b(this.f19227r)) {
                long c = (fVar.mo50436c() + this.f19228s) - this.f19229t;
                this.f19225p.push(new AbstractC6208a.C6209a(this.f19227r, c));
                if (this.f19228s == this.f19229t) {
                    m50190a(c);
                } else {
                    m50176d();
                }
            } else if (m50191a(this.f19227r)) {
                C6808a.m47822b(this.f19229t == 8);
                C6808a.m47822b(this.f19228s <= 2147483647L);
                this.f19230u = new C6836r((int) this.f19228s);
                System.arraycopy(this.f19224o.f22633a, 0, this.f19230u.f22633a, 0, 8);
                this.f19226q = 1;
            } else {
                this.f19230u = null;
                this.f19226q = 1;
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    /* renamed from: b */
    private boolean m50179b(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        boolean z;
        long j = this.f19228s - this.f19229t;
        long c = fVar.mo50436c() + j;
        C6836r rVar = this.f19230u;
        if (rVar != null) {
            fVar.mo50438b(rVar.f22633a, this.f19229t, (int) j);
            if (this.f19227r == AbstractC6208a.f19080f) {
                this.f19220D = m50185a(this.f19230u);
            } else if (!this.f19225p.isEmpty()) {
                this.f19225p.peek().m50249a(new AbstractC6208a.C6210b(this.f19227r, this.f19230u));
            }
        } else if (j < 262144) {
            fVar.mo50440b((int) j);
        } else {
            lVar.f18964a = fVar.mo50436c() + j;
            z = true;
            m50190a(c);
            return !z && this.f19226q != 2;
        }
        z = false;
        m50190a(c);
        if (!z) {
        }
    }

    /* renamed from: a */
    private void m50190a(long j) throws ParserException {
        while (!this.f19225p.isEmpty() && this.f19225p.peek().f19102aV == j) {
            AbstractC6208a.C6209a pop = this.f19225p.pop();
            if (pop.f19101aU == AbstractC6208a.f19009G) {
                m50189a(pop);
                this.f19225p.clear();
                this.f19226q = 2;
            } else if (!this.f19225p.isEmpty()) {
                this.f19225p.peek().m50250a(pop);
            }
        }
        if (this.f19226q != 2) {
            m50176d();
        }
    }

    /* renamed from: a */
    private void m50189a(AbstractC6208a.C6209a aVar) throws ParserException {
        Metadata metadata;
        ArrayList<C6232l> arrayList;
        ArrayList arrayList2 = new ArrayList();
        C6194i iVar = new C6194i();
        AbstractC6208a.C6210b d = aVar.m50248d(AbstractC6208a.f19035aF);
        if (d != null) {
            metadata = AtomParsers.m50281a(d, this.f19220D);
            if (metadata != null) {
                iVar.m50289a(metadata);
            }
        } else {
            metadata = null;
        }
        int i = 1;
        int i2 = 0;
        try {
            arrayList = m50188a(aVar, iVar, (this.f19221l & 1) != 0);
        } catch (AtomParsers.UnhandledEditListException unused) {
            iVar = new C6194i();
            arrayList = m50188a(aVar, iVar, true);
        }
        int size = arrayList.size();
        int i3 = -1;
        long j = C6011c.f17743b;
        while (i2 < size) {
            C6232l lVar = arrayList.get(i2);
            C6228i iVar2 = lVar.f19284a;
            C6224b bVar = new C6224b(iVar2, lVar, this.f19234y.mo49039a(i2, iVar2.f19249d));
            Format a = iVar2.f19253h.m51145a(lVar.f19288e + 30);
            if (iVar2.f19249d == i) {
                if (iVar.m50291a()) {
                    a = a.m51144a(iVar.f18946b, iVar.f18947c);
                }
                if (metadata != null) {
                    a = a.m51140a(metadata);
                }
            }
            bVar.f19238c.mo48808a(a);
            j = Math.max(j, iVar2.f19252g != C6011c.f17743b ? iVar2.f19252g : lVar.f19291h);
            if (iVar2.f19249d == 2 && i3 == -1) {
                i3 = arrayList2.size();
            }
            arrayList2.add(bVar);
            i2++;
            i = 1;
        }
        this.f19218B = i3;
        this.f19219C = j;
        this.f19235z = (C6224b[]) arrayList2.toArray(new C6224b[arrayList2.size()]);
        this.f19217A = m50184a(this.f19235z);
        this.f19234y.mo49041a();
        this.f19234y.mo49036a(this);
    }

    /* renamed from: a */
    private ArrayList<C6232l> m50188a(AbstractC6208a.C6209a aVar, C6194i iVar, boolean z) throws ParserException {
        C6228i a;
        ArrayList<C6232l> arrayList = new ArrayList<>();
        for (int i = 0; i < aVar.f19104aX.size(); i++) {
            AbstractC6208a.C6209a aVar2 = aVar.f19104aX.get(i);
            if (aVar2.f19101aU == AbstractC6208a.f19011I && (a = AtomParsers.m50282a(aVar2, aVar.m50248d(AbstractC6208a.f19010H), (long) C6011c.f17743b, (DrmInitData) null, z, this.f19220D)) != null) {
                C6232l a2 = AtomParsers.m50280a(a, aVar2.m50247e(AbstractC6208a.f19012J).m50247e(AbstractC6208a.f19013K).m50247e(AbstractC6208a.f19014L), iVar);
                if (a2.f19285b != 0) {
                    arrayList.add(a2);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    private int m50177c(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        long c = fVar.mo50436c();
        if (this.f19231v == -1) {
            this.f19231v = m50178c(c);
            if (this.f19231v == -1) {
                return -1;
            }
        }
        C6224b bVar = this.f19235z[this.f19231v];
        AbstractC6234o oVar = bVar.f19238c;
        int i = bVar.f19239d;
        long j = bVar.f19237b.f19286c[i];
        int i2 = bVar.f19237b.f19287d[i];
        long j2 = (j - c) + this.f19232w;
        if (j2 < 0 || j2 >= 262144) {
            lVar.f18964a = j;
            return 1;
        }
        if (bVar.f19236a.f19254i == 1) {
            j2 += 8;
            i2 -= 8;
        }
        fVar.mo50440b((int) j2);
        if (bVar.f19236a.f19257l == 0) {
            while (true) {
                int i3 = this.f19232w;
                if (i3 >= i2) {
                    break;
                }
                int a = oVar.mo48805a(fVar, i2 - i3, false);
                this.f19232w += a;
                this.f19233x -= a;
            }
        } else {
            byte[] bArr = this.f19223n.f22633a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i4 = bVar.f19236a.f19257l;
            int i5 = 4 - bVar.f19236a.f19257l;
            while (this.f19232w < i2) {
                int i6 = this.f19233x;
                if (i6 == 0) {
                    fVar.mo50438b(this.f19223n.f22633a, i5, i4);
                    this.f19223n.m47596c(0);
                    this.f19233x = this.f19223n.m47571y();
                    this.f19222m.m47596c(0);
                    oVar.mo48801a(this.f19222m, 4);
                    this.f19232w += 4;
                    i2 += i5;
                } else {
                    int a2 = oVar.mo48805a(fVar, i6, false);
                    this.f19232w += a2;
                    this.f19233x -= a2;
                }
            }
        }
        oVar.mo48812a(bVar.f19237b.f19289f[i], bVar.f19237b.f19290g[i], i2, 0, null);
        bVar.f19239d++;
        this.f19231v = -1;
        this.f19232w = 0;
        this.f19233x = 0;
        return 0;
    }

    /* renamed from: c */
    private int m50178c(long j) {
        int i = 0;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        int i2 = -1;
        int i3 = -1;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            C6224b[] bVarArr = this.f19235z;
            if (i >= bVarArr.length) {
                break;
            }
            C6224b bVar = bVarArr[i];
            int i4 = bVar.f19239d;
            if (i4 != bVar.f19237b.f19285b) {
                long j5 = bVar.f19237b.f19286c[i4];
                long j6 = this.f19217A[i][i4];
                long j7 = j5 - j;
                boolean z3 = j7 < 0 || j7 >= 262144;
                if ((!z3 && z2) || (z3 == z2 && j7 < j4)) {
                    z2 = z3;
                    i3 = i;
                    j4 = j7;
                    j3 = j6;
                }
                if (j6 < j2) {
                    z = z3;
                    i2 = i;
                    j2 = j6;
                }
            }
            i++;
        }
        return (j2 == Long.MAX_VALUE || !z || j3 < j2 + 10485760) ? i3 : i2;
    }

    /* renamed from: d */
    private void m50175d(long j) {
        C6224b[] bVarArr;
        for (C6224b bVar : this.f19235z) {
            C6232l lVar = bVar.f19237b;
            int a = lVar.m50152a(j);
            if (a == -1) {
                a = lVar.m50151b(j);
            }
            bVar.f19239d = a;
        }
    }

    /* renamed from: a */
    private static long[][] m50184a(C6224b[] bVarArr) {
        long[][] jArr = new long[bVarArr.length];
        int[] iArr = new int[bVarArr.length];
        long[] jArr2 = new long[bVarArr.length];
        boolean[] zArr = new boolean[bVarArr.length];
        for (int i = 0; i < bVarArr.length; i++) {
            jArr[i] = new long[bVarArr[i].f19237b.f19285b];
            jArr2[i] = bVarArr[i].f19237b.f19289f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < bVarArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < bVarArr.length; i4++) {
                if (!zArr[i4] && jArr2[i4] <= j2) {
                    j2 = jArr2[i4];
                    i3 = i4;
                }
            }
            int i5 = iArr[i3];
            jArr[i3][i5] = j;
            j += bVarArr[i3].f19237b.f19287d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr[i3].length) {
                jArr2[i3] = bVarArr[i3].f19237b.f19289f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    /* renamed from: a */
    private static long m50186a(C6232l lVar, long j, long j2) {
        int a = m50187a(lVar, j);
        return a == -1 ? j2 : Math.min(lVar.f19286c[a], j2);
    }

    /* renamed from: a */
    private static int m50187a(C6232l lVar, long j) {
        int a = lVar.m50152a(j);
        return a == -1 ? lVar.m50151b(j) : a;
    }

    /* renamed from: a */
    private static boolean m50185a(C6836r rVar) {
        rVar.m47596c(8);
        if (rVar.m47577s() == f19214i) {
            return true;
        }
        rVar.m47594d(4);
        while (rVar.m47599b() > 0) {
            if (rVar.m47577s() == f19214i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m50191a(int i) {
        return i == AbstractC6208a.f19025W || i == AbstractC6208a.f19010H || i == AbstractC6208a.f19026X || i == AbstractC6208a.f19027Y || i == AbstractC6208a.f19067ar || i == AbstractC6208a.f19068as || i == AbstractC6208a.f19069at || i == AbstractC6208a.f19024V || i == AbstractC6208a.f19070au || i == AbstractC6208a.f19071av || i == AbstractC6208a.f19072aw || i == AbstractC6208a.f19073ax || i == AbstractC6208a.f19074ay || i == AbstractC6208a.f19022T || i == AbstractC6208a.f19080f || i == AbstractC6208a.f19035aF;
    }

    /* renamed from: b */
    private static boolean m50182b(int i) {
        return i == AbstractC6208a.f19009G || i == AbstractC6208a.f19011I || i == AbstractC6208a.f19012J || i == AbstractC6208a.f19013K || i == AbstractC6208a.f19014L || i == AbstractC6208a.f19023U;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.f$b */
    /* loaded from: classes4.dex */
    public static final class C6224b {

        /* renamed from: a */
        public final C6228i f19236a;

        /* renamed from: b */
        public final C6232l f19237b;

        /* renamed from: c */
        public final AbstractC6234o f19238c;

        /* renamed from: d */
        public int f19239d;

        public C6224b(C6228i iVar, C6232l lVar, AbstractC6234o oVar) {
            this.f19236a = iVar;
            this.f19237b = lVar;
            this.f19238c = oVar;
        }
    }
}
