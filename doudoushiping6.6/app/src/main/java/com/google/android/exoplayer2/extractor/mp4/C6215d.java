package com.google.android.exoplayer2.extractor.mp4;

import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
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
import com.google.android.exoplayer2.extractor.C6088a;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.extractor.mp4.AbstractC6208a;
import com.google.android.exoplayer2.text.p209a.C6609f;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6809aa;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6830o;
import com.google.android.exoplayer2.util.C6836r;
import com.googlecode.mp4parser.p235b.p242g.p244b.C7411a;
import com.one.cucumber.entity.event.WatchPreEvent;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.extractor.mp4.d */
/* loaded from: classes4.dex */
public final class C6215d implements AbstractC6138e {

    /* renamed from: e */
    public static final int f19118e = 1;

    /* renamed from: f */
    public static final int f19119f = 2;

    /* renamed from: g */
    public static final int f19120g = 4;

    /* renamed from: h */
    public static final int f19121h = 16;

    /* renamed from: i */
    private static final int f19122i = 8;

    /* renamed from: j */
    private static final String f19123j = "FragmentedMp4Extractor";

    /* renamed from: n */
    private static final int f19127n = 0;

    /* renamed from: o */
    private static final int f19128o = 1;

    /* renamed from: p */
    private static final int f19129p = 2;

    /* renamed from: q */
    private static final int f19130q = 3;

    /* renamed from: r */
    private static final int f19131r = 4;
    @AbstractC0209ag

    /* renamed from: A */
    private final C6809aa f19132A;

    /* renamed from: B */
    private final C6836r f19133B;

    /* renamed from: C */
    private final byte[] f19134C;

    /* renamed from: D */
    private final ArrayDeque<AbstractC6208a.C6209a> f19135D;

    /* renamed from: E */
    private final ArrayDeque<C6218b> f19136E;
    @AbstractC0209ag

    /* renamed from: F */
    private final AbstractC6234o f19137F;

    /* renamed from: G */
    private int f19138G;

    /* renamed from: H */
    private int f19139H;

    /* renamed from: I */
    private long f19140I;

    /* renamed from: J */
    private int f19141J;

    /* renamed from: K */
    private C6836r f19142K;

    /* renamed from: L */
    private long f19143L;

    /* renamed from: M */
    private int f19144M;

    /* renamed from: N */
    private long f19145N;

    /* renamed from: O */
    private long f19146O;

    /* renamed from: P */
    private long f19147P;

    /* renamed from: Q */
    private C6219c f19148Q;

    /* renamed from: R */
    private int f19149R;

    /* renamed from: S */
    private int f19150S;

    /* renamed from: T */
    private int f19151T;

    /* renamed from: U */
    private boolean f19152U;

    /* renamed from: V */
    private AbstractC6187g f19153V;

    /* renamed from: W */
    private AbstractC6234o[] f19154W;

    /* renamed from: X */
    private AbstractC6234o[] f19155X;

    /* renamed from: Y */
    private boolean f19156Y;

    /* renamed from: s */
    private final int f19157s;
    @AbstractC0209ag

    /* renamed from: t */
    private final C6228i f19158t;

    /* renamed from: u */
    private final List<Format> f19159u;
    @AbstractC0209ag

    /* renamed from: v */
    private final DrmInitData f19160v;

    /* renamed from: w */
    private final SparseArray<C6219c> f19161w;

    /* renamed from: x */
    private final C6836r f19162x;

    /* renamed from: y */
    private final C6836r f19163y;

    /* renamed from: z */
    private final C6836r f19164z;

    /* renamed from: d */
    public static final AbstractC6193h f19117d = new AbstractC6193h() { // from class: com.google.android.exoplayer2.extractor.mp4.d.1
        @Override // com.google.android.exoplayer2.extractor.AbstractC6193h
        /* renamed from: a */
        public AbstractC6138e[] mo50174a() {
            return new AbstractC6138e[]{new C6215d()};
        }
    };

    /* renamed from: k */
    private static final int f19124k = C6812ad.m47729h(C7411a.f24710a);

    /* renamed from: l */
    private static final byte[] f19125l = {-94, 57, 79, 82, 90, -101, 79, WatchPreEvent.NO_CHIOCE, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: m */
    private static final Format f19126m = Format.m51137a(null, C6828n.f22569ai, Long.MAX_VALUE);

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.d$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6217a {
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    public C6215d() {
        this(0);
    }

    public C6215d(int i) {
        this(i, null);
    }

    public C6215d(int i, @AbstractC0209ag C6809aa aaVar) {
        this(i, aaVar, null, null);
    }

    public C6215d(int i, @AbstractC0209ag C6809aa aaVar, @AbstractC0209ag C6228i iVar, @AbstractC0209ag DrmInitData drmInitData) {
        this(i, aaVar, iVar, drmInitData, Collections.emptyList());
    }

    public C6215d(int i, @AbstractC0209ag C6809aa aaVar, @AbstractC0209ag C6228i iVar, @AbstractC0209ag DrmInitData drmInitData, List<Format> list) {
        this(i, aaVar, iVar, drmInitData, list, null);
    }

    public C6215d(int i, @AbstractC0209ag C6809aa aaVar, @AbstractC0209ag C6228i iVar, @AbstractC0209ag DrmInitData drmInitData, List<Format> list, @AbstractC0209ag AbstractC6234o oVar) {
        this.f19157s = i | (iVar != null ? 8 : 0);
        this.f19132A = aaVar;
        this.f19158t = iVar;
        this.f19160v = drmInitData;
        this.f19159u = Collections.unmodifiableList(list);
        this.f19137F = oVar;
        this.f19133B = new C6836r(16);
        this.f19162x = new C6836r(C6830o.f22601a);
        this.f19163y = new C6836r(5);
        this.f19164z = new C6836r();
        this.f19134C = new byte[16];
        this.f19135D = new ArrayDeque<>();
        this.f19136E = new ArrayDeque<>();
        this.f19161w = new SparseArray<>();
        this.f19146O = C6011c.f17743b;
        this.f19145N = C6011c.f17743b;
        this.f19147P = C6011c.f17743b;
        m50244a();
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public boolean mo49131a(AbstractC6140f fVar) throws IOException, InterruptedException {
        return C6227h.m50163a(fVar);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        this.f19153V = gVar;
        C6228i iVar = this.f19158t;
        if (iVar != null) {
            C6219c cVar = new C6219c(gVar.mo49039a(0, iVar.f19249d));
            cVar.m50206a(this.f19158t, new C6211b(0, 0, 0, 0));
            this.f19161w.put(0, cVar);
            m50225b();
            this.f19153V.mo49041a();
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        int size = this.f19161w.size();
        for (int i = 0; i < size; i++) {
            this.f19161w.valueAt(i).m50210a();
        }
        this.f19136E.clear();
        this.f19144M = 0;
        this.f19145N = j2;
        this.f19135D.clear();
        m50244a();
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        while (true) {
            int i = this.f19138G;
            if (i != 0) {
                if (i == 1) {
                    m50216c(fVar);
                } else if (i == 2) {
                    m50213d(fVar);
                } else if (m50211e(fVar)) {
                    return 0;
                }
            } else if (!m50221b(fVar)) {
                return -1;
            }
        }
    }

    /* renamed from: a */
    private void m50244a() {
        this.f19138G = 0;
        this.f19141J = 0;
    }

    /* renamed from: b */
    private boolean m50221b(AbstractC6140f fVar) throws IOException, InterruptedException {
        if (this.f19141J == 0) {
            if (!fVar.mo50442a(this.f19133B.f22633a, 0, 8, true)) {
                return false;
            }
            this.f19141J = 8;
            this.f19133B.m47596c(0);
            this.f19140I = this.f19133B.m47579q();
            this.f19139H = this.f19133B.m47577s();
        }
        long j = this.f19140I;
        if (j == 1) {
            fVar.mo50438b(this.f19133B.f22633a, 8, 8);
            this.f19141J += 8;
            this.f19140I = this.f19133B.m47612A();
        } else if (j == 0) {
            long d = fVar.mo50433d();
            if (d == -1 && !this.f19135D.isEmpty()) {
                d = this.f19135D.peek().f19102aV;
            }
            if (d != -1) {
                this.f19140I = (d - fVar.mo50436c()) + this.f19141J;
            }
        }
        if (this.f19140I >= this.f19141J) {
            long c = fVar.mo50436c() - this.f19141J;
            if (this.f19139H == AbstractC6208a.f19018P) {
                int size = this.f19161w.size();
                for (int i = 0; i < size; i++) {
                    C6231k kVar = this.f19161w.valueAt(i).f19168b;
                    kVar.f19266b = c;
                    kVar.f19268d = c;
                    kVar.f19267c = c;
                }
            }
            if (this.f19139H == AbstractC6208a.f19087m) {
                this.f19148Q = null;
                this.f19143L = this.f19140I + c;
                if (!this.f19156Y) {
                    this.f19153V.mo49036a(new AbstractC6199m.C6201b(this.f19146O, c));
                    this.f19156Y = true;
                }
                this.f19138G = 2;
                return true;
            }
            if (m50224b(this.f19139H)) {
                long c2 = (fVar.mo50436c() + this.f19140I) - 8;
                this.f19135D.push(new AbstractC6208a.C6209a(this.f19139H, c2));
                if (this.f19140I == this.f19141J) {
                    m50242a(c2);
                } else {
                    m50244a();
                }
            } else if (m50243a(this.f19139H)) {
                if (this.f19141J == 8) {
                    long j2 = this.f19140I;
                    if (j2 <= 2147483647L) {
                        this.f19142K = new C6836r((int) j2);
                        System.arraycopy(this.f19133B.f22633a, 0, this.f19142K.f22633a, 0, 8);
                        this.f19138G = 1;
                    } else {
                        throw new ParserException("Leaf atom with length > 2147483647 (unsupported).");
                    }
                } else {
                    throw new ParserException("Leaf atom defines extended atom size (unsupported).");
                }
            } else if (this.f19140I <= 2147483647L) {
                this.f19142K = null;
                this.f19138G = 1;
            } else {
                throw new ParserException("Skipping atom with length > 2147483647 (unsupported).");
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    /* renamed from: c */
    private void m50216c(AbstractC6140f fVar) throws IOException, InterruptedException {
        int i = ((int) this.f19140I) - this.f19141J;
        C6836r rVar = this.f19142K;
        if (rVar != null) {
            fVar.mo50438b(rVar.f22633a, 8, i);
            m50236a(new AbstractC6208a.C6210b(this.f19139H, this.f19142K), fVar.mo50436c());
        } else {
            fVar.mo50440b(i);
        }
        m50242a(fVar.mo50436c());
    }

    /* renamed from: a */
    private void m50242a(long j) throws ParserException {
        while (!this.f19135D.isEmpty() && this.f19135D.peek().f19102aV == j) {
            m50239a(this.f19135D.pop());
        }
        m50244a();
    }

    /* renamed from: a */
    private void m50236a(AbstractC6208a.C6210b bVar, long j) throws ParserException {
        if (!this.f19135D.isEmpty()) {
            this.f19135D.peek().m50249a(bVar);
        } else if (bVar.f19101aU == AbstractC6208a.f19008F) {
            Pair<Long, C6088a> a = m50231a(bVar.f19105aV, j);
            this.f19147P = ((Long) a.first).longValue();
            this.f19153V.mo49036a((AbstractC6199m) a.second);
            this.f19156Y = true;
        } else if (bVar.f19101aU == AbstractC6208a.f19041aL) {
            m50233a(bVar.f19105aV);
        }
    }

    /* renamed from: a */
    private void m50239a(AbstractC6208a.C6209a aVar) throws ParserException {
        if (aVar.f19101aU == AbstractC6208a.f19009G) {
            m50220b(aVar);
        } else if (aVar.f19101aU == AbstractC6208a.f19018P) {
            m50215c(aVar);
        } else if (!this.f19135D.isEmpty()) {
            this.f19135D.peek().m50250a(aVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    private void m50220b(AbstractC6208a.C6209a aVar) throws ParserException {
        int i;
        int i2;
        boolean z = true;
        int i3 = 0;
        C6808a.m47821b(this.f19158t == null, "Unexpected moov box.");
        DrmInitData drmInitData = this.f19160v;
        if (drmInitData == null) {
            drmInitData = m50226a(aVar.f19103aW);
        }
        AbstractC6208a.C6209a e = aVar.m50247e(AbstractC6208a.f19020R);
        SparseArray sparseArray = new SparseArray();
        long j = C6011c.f17743b;
        int size = e.f19103aW.size();
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC6208a.C6210b bVar = e.f19103aW.get(i4);
            if (bVar.f19101aU == AbstractC6208a.f19006D) {
                Pair<Integer, C6211b> b = m50218b(bVar.f19105aV);
                sparseArray.put(((Integer) b.first).intValue(), b.second);
            } else if (bVar.f19101aU == AbstractC6208a.f19021S) {
                j = m50214c(bVar.f19105aV);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = aVar.f19104aX.size();
        int i5 = 0;
        while (i5 < size2) {
            AbstractC6208a.C6209a aVar2 = aVar.f19104aX.get(i5);
            if (aVar2.f19101aU == AbstractC6208a.f19011I) {
                AbstractC6208a.C6210b d = aVar.m50248d(AbstractC6208a.f19010H);
                i = i5;
                i2 = size2;
                C6228i a = AtomParsers.m50282a(aVar2, d, j, drmInitData, (this.f19157s & 16) != 0, false);
                if (a != null) {
                    sparseArray2.put(a.f19248c, a);
                }
            } else {
                i = i5;
                i2 = size2;
            }
            i5 = i + 1;
            size2 = i2;
        }
        int size3 = sparseArray2.size();
        if (this.f19161w.size() == 0) {
            while (i3 < size3) {
                C6228i iVar = (C6228i) sparseArray2.valueAt(i3);
                C6219c cVar = new C6219c(this.f19153V.mo49039a(i3, iVar.f19249d));
                cVar.m50206a(iVar, m50240a(sparseArray, iVar.f19248c));
                this.f19161w.put(iVar.f19248c, cVar);
                this.f19146O = Math.max(this.f19146O, iVar.f19252g);
                i3++;
            }
            m50225b();
            this.f19153V.mo49041a();
            return;
        }
        if (this.f19161w.size() != size3) {
            z = false;
        }
        C6808a.m47822b(z);
        while (i3 < size3) {
            C6228i iVar2 = (C6228i) sparseArray2.valueAt(i3);
            this.f19161w.get(iVar2.f19248c).m50206a(iVar2, m50240a(sparseArray, iVar2.f19248c));
            i3++;
        }
    }

    /* renamed from: a */
    private C6211b m50240a(SparseArray<C6211b> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (C6211b) C6808a.m47828a(sparseArray.get(i));
    }

    /* renamed from: c */
    private void m50215c(AbstractC6208a.C6209a aVar) throws ParserException {
        m50238a(aVar, this.f19161w, this.f19157s, this.f19134C);
        DrmInitData a = this.f19160v != null ? null : m50226a(aVar.f19103aW);
        if (a != null) {
            int size = this.f19161w.size();
            for (int i = 0; i < size; i++) {
                this.f19161w.valueAt(i).m50208a(a);
            }
        }
        if (this.f19145N != C6011c.f17743b) {
            int size2 = this.f19161w.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f19161w.valueAt(i2).m50209a(this.f19145N);
            }
            this.f19145N = C6011c.f17743b;
        }
    }

    /* renamed from: b */
    private void m50225b() {
        int i;
        if (this.f19154W == null) {
            this.f19154W = new AbstractC6234o[2];
            AbstractC6234o oVar = this.f19137F;
            if (oVar != null) {
                this.f19154W[0] = oVar;
                i = 1;
            } else {
                i = 0;
            }
            if ((this.f19157s & 4) != 0) {
                i++;
                this.f19154W[i] = this.f19153V.mo49039a(this.f19161w.size(), 4);
            }
            this.f19154W = (AbstractC6234o[]) Arrays.copyOf(this.f19154W, i);
            for (AbstractC6234o oVar2 : this.f19154W) {
                oVar2.mo48808a(f19126m);
            }
        }
        if (this.f19155X == null) {
            this.f19155X = new AbstractC6234o[this.f19159u.size()];
            for (int i2 = 0; i2 < this.f19155X.length; i2++) {
                AbstractC6234o a = this.f19153V.mo49039a(this.f19161w.size() + 1 + i2, 3);
                a.mo48808a(this.f19159u.get(i2));
                this.f19155X[i2] = a;
            }
        }
    }

    /* renamed from: a */
    private void m50233a(C6836r rVar) {
        AbstractC6234o[] oVarArr;
        AbstractC6234o[] oVarArr2 = this.f19154W;
        if (!(oVarArr2 == null || oVarArr2.length == 0)) {
            rVar.m47596c(12);
            int b = rVar.m47599b();
            rVar.m47609D();
            rVar.m47609D();
            long d = C6812ad.m47739d(rVar.m47579q(), 1000000L, rVar.m47579q());
            for (AbstractC6234o oVar : this.f19154W) {
                rVar.m47596c(12);
                oVar.mo48801a(rVar, b);
            }
            if (this.f19147P != C6011c.f17743b) {
                for (AbstractC6234o oVar2 : this.f19154W) {
                    oVar2.mo48812a(this.f19147P + d, 1, b, 0, null);
                }
                return;
            }
            this.f19136E.addLast(new C6218b(d, b));
            this.f19144M += b;
        }
    }

    /* renamed from: b */
    private static Pair<Integer, C6211b> m50218b(C6836r rVar) {
        rVar.m47596c(12);
        return Pair.create(Integer.valueOf(rVar.m47577s()), new C6211b(rVar.m47571y() - 1, rVar.m47571y(), rVar.m47571y(), rVar.m47577s()));
    }

    /* renamed from: c */
    private static long m50214c(C6836r rVar) {
        rVar.m47596c(8);
        return AbstractC6208a.m50253a(rVar.m47577s()) == 0 ? rVar.m47579q() : rVar.m47612A();
    }

    /* renamed from: a */
    private static void m50238a(AbstractC6208a.C6209a aVar, SparseArray<C6219c> sparseArray, int i, byte[] bArr) throws ParserException {
        int size = aVar.f19104aX.size();
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC6208a.C6209a aVar2 = aVar.f19104aX.get(i2);
            if (aVar2.f19101aU == AbstractC6208a.f19019Q) {
                m50219b(aVar2, sparseArray, i, bArr);
            }
        }
    }

    /* renamed from: b */
    private static void m50219b(AbstractC6208a.C6209a aVar, SparseArray<C6219c> sparseArray, int i, byte[] bArr) throws ParserException {
        C6219c a = m50230a(aVar.m50248d(AbstractC6208a.f19005C).f19105aV, sparseArray);
        if (a != null) {
            C6231k kVar = a.f19168b;
            long j = kVar.f19283s;
            a.m50210a();
            if (aVar.m50248d(AbstractC6208a.f19004B) != null && (i & 2) == 0) {
                j = m50212d(aVar.m50248d(AbstractC6208a.f19004B).f19105aV);
            }
            m50237a(aVar, a, j, i);
            C6230j a2 = a.f19169c.m50160a(kVar.f19265a.f19106a);
            AbstractC6208a.C6210b d = aVar.m50248d(AbstractC6208a.f19057ah);
            if (d != null) {
                m50234a(a2, d.f19105aV, kVar);
            }
            AbstractC6208a.C6210b d2 = aVar.m50248d(AbstractC6208a.f19058ai);
            if (d2 != null) {
                m50229a(d2.f19105aV, kVar);
            }
            AbstractC6208a.C6210b d3 = aVar.m50248d(AbstractC6208a.f19062am);
            if (d3 != null) {
                m50217b(d3.f19105aV, kVar);
            }
            AbstractC6208a.C6210b d4 = aVar.m50248d(AbstractC6208a.f19059aj);
            AbstractC6208a.C6210b d5 = aVar.m50248d(AbstractC6208a.f19060ak);
            if (!(d4 == null || d5 == null)) {
                m50227a(d4.f19105aV, d5.f19105aV, a2 != null ? a2.f19261b : null, kVar);
            }
            int size = aVar.f19103aW.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC6208a.C6210b bVar = aVar.f19103aW.get(i2);
                if (bVar.f19101aU == AbstractC6208a.f19061al) {
                    m50228a(bVar.f19105aV, kVar, bArr);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m50237a(AbstractC6208a.C6209a aVar, C6219c cVar, long j, int i) {
        List<AbstractC6208a.C6210b> list = aVar.f19103aW;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC6208a.C6210b bVar = list.get(i4);
            if (bVar.f19101aU == AbstractC6208a.f19007E) {
                C6836r rVar = bVar.f19105aV;
                rVar.m47596c(12);
                int y = rVar.m47571y();
                if (y > 0) {
                    i3 += y;
                    i2++;
                }
            }
        }
        cVar.f19173g = 0;
        cVar.f19172f = 0;
        cVar.f19171e = 0;
        cVar.f19168b.m50156a(i2, i3);
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            AbstractC6208a.C6210b bVar2 = list.get(i7);
            if (bVar2.f19101aU == AbstractC6208a.f19007E) {
                i5++;
                i6 = m50235a(cVar, i5, j, i, bVar2.f19105aV, i6);
            }
        }
    }

    /* renamed from: a */
    private static void m50234a(C6230j jVar, C6836r rVar, C6231k kVar) throws ParserException {
        int i;
        int i2 = jVar.f19263d;
        rVar.m47596c(8);
        boolean z = true;
        if ((AbstractC6208a.m50252b(rVar.m47577s()) & 1) == 1) {
            rVar.m47594d(8);
        }
        int h = rVar.m47588h();
        int y = rVar.m47571y();
        if (y == kVar.f19270f) {
            if (h == 0) {
                boolean[] zArr = kVar.f19278n;
                i = 0;
                for (int i3 = 0; i3 < y; i3++) {
                    int h2 = rVar.m47588h();
                    i += h2;
                    zArr[i3] = h2 > i2;
                }
            } else {
                if (h <= i2) {
                    z = false;
                }
                i = (h * y) + 0;
                Arrays.fill(kVar.f19278n, 0, y, z);
            }
            kVar.m50157a(i);
            return;
        }
        throw new ParserException("Length mismatch: " + y + ", " + kVar.f19270f);
    }

    /* renamed from: a */
    private static void m50229a(C6836r rVar, C6231k kVar) throws ParserException {
        rVar.m47596c(8);
        int s = rVar.m47577s();
        if ((AbstractC6208a.m50252b(s) & 1) == 1) {
            rVar.m47594d(8);
        }
        int y = rVar.m47571y();
        if (y == 1) {
            kVar.f19268d += AbstractC6208a.m50253a(s) == 0 ? rVar.m47579q() : rVar.m47612A();
            return;
        }
        throw new ParserException("Unexpected saio entry count: " + y);
    }

    /* renamed from: a */
    private static C6219c m50230a(C6836r rVar, SparseArray<C6219c> sparseArray) {
        rVar.m47596c(8);
        int b = AbstractC6208a.m50252b(rVar.m47577s());
        C6219c b2 = m50222b(sparseArray, rVar.m47577s());
        if (b2 == null) {
            return null;
        }
        if ((b & 1) != 0) {
            long A = rVar.m47612A();
            b2.f19168b.f19267c = A;
            b2.f19168b.f19268d = A;
        }
        C6211b bVar = b2.f19170d;
        b2.f19168b.f19265a = new C6211b((b & 2) != 0 ? rVar.m47571y() - 1 : bVar.f19106a, (b & 8) != 0 ? rVar.m47571y() : bVar.f19107b, (b & 16) != 0 ? rVar.m47571y() : bVar.f19108c, (b & 32) != 0 ? rVar.m47571y() : bVar.f19109d);
        return b2;
    }

    @AbstractC0209ag
    /* renamed from: b */
    private static C6219c m50222b(SparseArray<C6219c> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i);
    }

    /* renamed from: d */
    private static long m50212d(C6836r rVar) {
        rVar.m47596c(8);
        return AbstractC6208a.m50253a(rVar.m47577s()) == 1 ? rVar.m47612A() : rVar.m47579q();
    }

    /* renamed from: a */
    private static int m50235a(C6219c cVar, int i, long j, int i2, C6836r rVar, int i3) {
        boolean[] zArr;
        long j2;
        long[] jArr;
        boolean z;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        rVar.m47596c(8);
        int b = AbstractC6208a.m50252b(rVar.m47577s());
        C6228i iVar = cVar.f19169c;
        C6231k kVar = cVar.f19168b;
        C6211b bVar = kVar.f19265a;
        kVar.f19272h[i] = rVar.m47571y();
        kVar.f19271g[i] = kVar.f19267c;
        if ((b & 1) != 0) {
            long[] jArr2 = kVar.f19271g;
            jArr2[i] = jArr2[i] + rVar.m47577s();
        }
        boolean z6 = (b & 4) != 0;
        int i5 = bVar.f19109d;
        if (z6) {
            i5 = rVar.m47571y();
        }
        boolean z7 = (b & 256) != 0;
        boolean z8 = (b & 512) != 0;
        boolean z9 = (b & 1024) != 0;
        boolean z10 = (b & 2048) != 0;
        long j3 = 0;
        if (iVar.f19255j != null && iVar.f19255j.length == 1 && iVar.f19255j[0] == 0) {
            j3 = C6812ad.m47739d(iVar.f19256k[0], 1000L, iVar.f19250e);
        }
        int[] iArr = kVar.f19273i;
        int[] iArr2 = kVar.f19274j;
        long[] jArr3 = kVar.f19275k;
        boolean[] zArr2 = kVar.f19276l;
        int i6 = i5;
        boolean z11 = iVar.f19249d == 2 && (i2 & 1) != 0;
        int i7 = i3 + kVar.f19272h[i];
        long j4 = j3;
        long j5 = iVar.f19250e;
        if (i > 0) {
            zArr = zArr2;
            jArr = jArr3;
            j2 = kVar.f19283s;
        } else {
            zArr = zArr2;
            jArr = jArr3;
            j2 = j;
        }
        long j6 = j2;
        int i8 = i3;
        while (i8 < i7) {
            int y = z7 ? rVar.m47571y() : bVar.f19107b;
            if (z8) {
                z = z7;
                i4 = rVar.m47571y();
            } else {
                z = z7;
                i4 = bVar.f19108c;
            }
            if (i8 == 0 && z6) {
                z2 = z6;
            } else if (z9) {
                z2 = z6;
                i6 = rVar.m47577s();
            } else {
                z2 = z6;
                i6 = bVar.f19109d;
            }
            if (z10) {
                z5 = z10;
                z4 = z8;
                z3 = z9;
                iArr2[i8] = (int) ((rVar.m47577s() * 1000) / j5);
            } else {
                z5 = z10;
                z4 = z8;
                z3 = z9;
                iArr2[i8] = 0;
            }
            jArr[i8] = C6812ad.m47739d(j6, 1000L, j5) - j4;
            iArr[i8] = i4;
            zArr[i8] = ((i6 >> 16) & 1) == 0 && (!z11 || i8 == 0);
            i7 = i7;
            j6 += y;
            i8++;
            z7 = z;
            z6 = z2;
            z10 = z5;
            z8 = z4;
            z9 = z3;
        }
        int i9 = i7;
        kVar.f19283s = j6;
        return i9;
    }

    /* renamed from: a */
    private static void m50228a(C6836r rVar, C6231k kVar, byte[] bArr) throws ParserException {
        rVar.m47596c(8);
        rVar.m47600a(bArr, 0, 16);
        if (Arrays.equals(bArr, f19125l)) {
            m50232a(rVar, 16, kVar);
        }
    }

    /* renamed from: b */
    private static void m50217b(C6836r rVar, C6231k kVar) throws ParserException {
        m50232a(rVar, 0, kVar);
    }

    /* renamed from: a */
    private static void m50232a(C6836r rVar, int i, C6231k kVar) throws ParserException {
        rVar.m47596c(i + 8);
        int b = AbstractC6208a.m50252b(rVar.m47577s());
        if ((b & 1) == 0) {
            boolean z = (b & 2) != 0;
            int y = rVar.m47571y();
            if (y == kVar.f19270f) {
                Arrays.fill(kVar.f19278n, 0, y, z);
                kVar.m50157a(rVar.m47599b());
                kVar.m50154a(rVar);
                return;
            }
            throw new ParserException("Length mismatch: " + y + ", " + kVar.f19270f);
        }
        throw new ParserException("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    /* renamed from: a */
    private static void m50227a(C6836r rVar, C6836r rVar2, String str, C6231k kVar) throws ParserException {
        rVar.m47596c(8);
        int s = rVar.m47577s();
        if (rVar.m47577s() == f19124k) {
            if (AbstractC6208a.m50253a(s) == 1) {
                rVar.m47594d(4);
            }
            if (rVar.m47577s() == 1) {
                rVar2.m47596c(8);
                int s2 = rVar2.m47577s();
                if (rVar2.m47577s() == f19124k) {
                    int a = AbstractC6208a.m50253a(s2);
                    if (a == 1) {
                        if (rVar2.m47579q() == 0) {
                            throw new ParserException("Variable length description in sgpd found (unsupported)");
                        }
                    } else if (a >= 2) {
                        rVar2.m47594d(4);
                    }
                    if (rVar2.m47579q() == 1) {
                        rVar2.m47594d(1);
                        int h = rVar2.m47588h();
                        int i = (h & 240) >> 4;
                        int i2 = h & 15;
                        boolean z = rVar2.m47588h() == 1;
                        if (z) {
                            int h2 = rVar2.m47588h();
                            byte[] bArr = new byte[16];
                            rVar2.m47600a(bArr, 0, bArr.length);
                            byte[] bArr2 = null;
                            if (z && h2 == 0) {
                                int h3 = rVar2.m47588h();
                                byte[] bArr3 = new byte[h3];
                                rVar2.m47600a(bArr3, 0, h3);
                                bArr2 = bArr3;
                            }
                            kVar.f19277m = true;
                            kVar.f19279o = new C6230j(z, str, h2, bArr, i, i2, bArr2);
                            return;
                        }
                        return;
                    }
                    throw new ParserException("Entry count in sgpd != 1 (unsupported).");
                }
                return;
            }
            throw new ParserException("Entry count in sbgp != 1 (unsupported).");
        }
    }

    /* renamed from: a */
    private static Pair<Long, C6088a> m50231a(C6836r rVar, long j) throws ParserException {
        long j2;
        long j3;
        rVar.m47596c(8);
        int a = AbstractC6208a.m50253a(rVar.m47577s());
        rVar.m47594d(4);
        long q = rVar.m47579q();
        if (a == 0) {
            j3 = rVar.m47579q();
            j2 = rVar.m47579q();
        } else {
            j3 = rVar.m47612A();
            j2 = rVar.m47612A();
        }
        long j4 = j + j2;
        long j5 = j3;
        long d = C6812ad.m47739d(j5, 1000000L, q);
        rVar.m47594d(2);
        int i = rVar.m47587i();
        int[] iArr = new int[i];
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        long[] jArr3 = new long[i];
        long j6 = j5;
        long j7 = d;
        int i2 = 0;
        while (i2 < i) {
            int s = rVar.m47577s();
            if ((s & Integer.MIN_VALUE) == 0) {
                long q2 = rVar.m47579q();
                iArr[i2] = s & Integer.MAX_VALUE;
                jArr[i2] = j4;
                jArr3[i2] = j7;
                j6 += q2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                i = i;
                int[] iArr2 = iArr;
                jArr = jArr;
                j7 = C6812ad.m47739d(j6, 1000000L, q);
                jArr4[i2] = j7 - jArr5[i2];
                rVar.m47594d(4);
                j4 += iArr2[i2];
                i2++;
                iArr = iArr2;
                jArr3 = jArr5;
                jArr2 = jArr4;
            } else {
                throw new ParserException("Unhandled indirect reference");
            }
        }
        return Pair.create(Long.valueOf(d), new C6088a(iArr, jArr, jArr2, jArr3));
    }

    /* renamed from: d */
    private void m50213d(AbstractC6140f fVar) throws IOException, InterruptedException {
        int size = this.f19161w.size();
        C6219c cVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            C6231k kVar = this.f19161w.valueAt(i).f19168b;
            if (kVar.f19282r && kVar.f19268d < j) {
                long j2 = kVar.f19268d;
                cVar = this.f19161w.valueAt(i);
                j = j2;
            }
        }
        if (cVar == null) {
            this.f19138G = 3;
            return;
        }
        int c = (int) (j - fVar.mo50436c());
        if (c >= 0) {
            fVar.mo50440b(c);
            cVar.f19168b.m50155a(fVar);
            return;
        }
        throw new ParserException("Offset to encryption data was negative.");
    }

    /* renamed from: e */
    private boolean m50211e(AbstractC6140f fVar) throws IOException, InterruptedException {
        AbstractC6234o.C6235a aVar;
        int i;
        int i2;
        int i3 = 4;
        int i4 = 1;
        int i5 = 0;
        if (this.f19138G == 3) {
            if (this.f19148Q == null) {
                C6219c a = m50241a(this.f19161w);
                if (a == null) {
                    int c = (int) (this.f19143L - fVar.mo50436c());
                    if (c >= 0) {
                        fVar.mo50440b(c);
                        m50244a();
                        return false;
                    }
                    throw new ParserException("Offset to end of mdat was negative.");
                }
                int c2 = (int) (a.f19168b.f19271g[a.f19173g] - fVar.mo50436c());
                if (c2 < 0) {
                    Log.w(f19123j, "Ignoring negative offset to sample data.");
                    c2 = 0;
                }
                fVar.mo50440b(c2);
                this.f19148Q = a;
            }
            this.f19149R = this.f19148Q.f19168b.f19273i[this.f19148Q.f19171e];
            if (this.f19148Q.f19171e < this.f19148Q.f19174h) {
                fVar.mo50440b(this.f19149R);
                this.f19148Q.m50203d();
                if (!this.f19148Q.m50205b()) {
                    this.f19148Q = null;
                }
                this.f19138G = 3;
                return true;
            }
            if (this.f19148Q.f19169c.f19254i == 1) {
                this.f19149R -= 8;
                fVar.mo50440b(8);
            }
            this.f19150S = this.f19148Q.m50204c();
            this.f19149R += this.f19150S;
            this.f19138G = 4;
            this.f19151T = 0;
        }
        C6231k kVar = this.f19148Q.f19168b;
        C6228i iVar = this.f19148Q.f19169c;
        AbstractC6234o oVar = this.f19148Q.f19167a;
        int i6 = this.f19148Q.f19171e;
        if (iVar.f19257l == 0) {
            while (true) {
                int i7 = this.f19150S;
                int i8 = this.f19149R;
                if (i7 >= i8) {
                    break;
                }
                this.f19150S += oVar.mo48805a(fVar, i8 - i7, false);
            }
        } else {
            byte[] bArr = this.f19163y.f22633a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i9 = iVar.f19257l + 1;
            int i10 = 4 - iVar.f19257l;
            while (this.f19150S < this.f19149R) {
                int i11 = this.f19151T;
                if (i11 == 0) {
                    fVar.mo50438b(bArr, i10, i9);
                    this.f19163y.m47596c(i5);
                    this.f19151T = this.f19163y.m47571y() - i4;
                    this.f19162x.m47596c(i5);
                    oVar.mo48801a(this.f19162x, i3);
                    oVar.mo48801a(this.f19163y, i4);
                    this.f19152U = this.f19155X.length > 0 && C6830o.m47641a(iVar.f19253h.f17199h, bArr[i3]);
                    this.f19150S += 5;
                    this.f19149R += i10;
                } else {
                    if (this.f19152U) {
                        this.f19164z.m47605a(i11);
                        fVar.mo50438b(this.f19164z.f22633a, i5, this.f19151T);
                        oVar.mo48801a(this.f19164z, this.f19151T);
                        i2 = this.f19151T;
                        int a2 = C6830o.m47639a(this.f19164z.f22633a, this.f19164z.m47597c());
                        this.f19164z.m47596c(C6828n.f22580i.equals(iVar.f19253h.f17199h) ? 1 : 0);
                        this.f19164z.m47598b(a2);
                        C6609f.m48661a(kVar.m50153b(i6) * 1000, this.f19164z, this.f19155X);
                    } else {
                        i2 = oVar.mo48805a(fVar, i11, false);
                    }
                    this.f19150S += i2;
                    this.f19151T -= i2;
                    i3 = 4;
                    i4 = 1;
                    i5 = 0;
                }
            }
        }
        long b = kVar.m50153b(i6) * 1000;
        C6809aa aaVar = this.f19132A;
        if (aaVar != null) {
            b = aaVar.m47815c(b);
        }
        boolean z = kVar.f19276l[i6];
        if (kVar.f19277m) {
            i = (z ? 1 : 0) | 1073741824;
            aVar = (kVar.f19279o != null ? kVar.f19279o : iVar.m50160a(kVar.f19265a.f19106a)).f19262c;
        } else {
            i = z ? 1 : 0;
            aVar = null;
        }
        oVar.mo48812a(b, i, this.f19149R, 0, aVar);
        m50223b(b);
        if (!this.f19148Q.m50205b()) {
            this.f19148Q = null;
        }
        this.f19138G = 3;
        return true;
    }

    /* renamed from: b */
    private void m50223b(long j) {
        while (!this.f19136E.isEmpty()) {
            C6218b removeFirst = this.f19136E.removeFirst();
            this.f19144M -= removeFirst.f19166b;
            for (AbstractC6234o oVar : this.f19154W) {
                oVar.mo48812a(removeFirst.f19165a + j, 1, removeFirst.f19166b, this.f19144M, null);
            }
        }
    }

    /* renamed from: a */
    private static C6219c m50241a(SparseArray<C6219c> sparseArray) {
        int size = sparseArray.size();
        C6219c cVar = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            C6219c valueAt = sparseArray.valueAt(i);
            if (valueAt.f19173g != valueAt.f19168b.f19269e) {
                long j2 = valueAt.f19168b.f19271g[valueAt.f19173g];
                if (j2 < j) {
                    cVar = valueAt;
                    j = j2;
                }
            }
        }
        return cVar;
    }

    /* renamed from: a */
    private static DrmInitData m50226a(List<AbstractC6208a.C6210b> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            AbstractC6208a.C6210b bVar = list.get(i);
            if (bVar.f19101aU == AbstractC6208a.f19028Z) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.f19105aV.f22633a;
                UUID a = C6225g.m50171a(bArr);
                if (a == null) {
                    Log.w(f19123j, "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(a, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    /* renamed from: a */
    private static boolean m50243a(int i) {
        return i == AbstractC6208a.f19026X || i == AbstractC6208a.f19025W || i == AbstractC6208a.f19010H || i == AbstractC6208a.f19008F || i == AbstractC6208a.f19027Y || i == AbstractC6208a.f19004B || i == AbstractC6208a.f19005C || i == AbstractC6208a.f19022T || i == AbstractC6208a.f19006D || i == AbstractC6208a.f19007E || i == AbstractC6208a.f19028Z || i == AbstractC6208a.f19057ah || i == AbstractC6208a.f19058ai || i == AbstractC6208a.f19062am || i == AbstractC6208a.f19061al || i == AbstractC6208a.f19059aj || i == AbstractC6208a.f19060ak || i == AbstractC6208a.f19024V || i == AbstractC6208a.f19021S || i == AbstractC6208a.f19041aL;
    }

    /* renamed from: b */
    private static boolean m50224b(int i) {
        return i == AbstractC6208a.f19009G || i == AbstractC6208a.f19011I || i == AbstractC6208a.f19012J || i == AbstractC6208a.f19013K || i == AbstractC6208a.f19014L || i == AbstractC6208a.f19018P || i == AbstractC6208a.f19019Q || i == AbstractC6208a.f19020R || i == AbstractC6208a.f19023U;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.d$b */
    /* loaded from: classes4.dex */
    public static final class C6218b {

        /* renamed from: a */
        public final long f19165a;

        /* renamed from: b */
        public final int f19166b;

        public C6218b(long j, int i) {
            this.f19165a = j;
            this.f19166b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.d$c */
    /* loaded from: classes4.dex */
    public static final class C6219c {

        /* renamed from: a */
        public final AbstractC6234o f19167a;

        /* renamed from: c */
        public C6228i f19169c;

        /* renamed from: d */
        public C6211b f19170d;

        /* renamed from: e */
        public int f19171e;

        /* renamed from: f */
        public int f19172f;

        /* renamed from: g */
        public int f19173g;

        /* renamed from: h */
        public int f19174h;

        /* renamed from: b */
        public final C6231k f19168b = new C6231k();

        /* renamed from: i */
        private final C6836r f19175i = new C6836r(1);

        /* renamed from: j */
        private final C6836r f19176j = new C6836r();

        public C6219c(AbstractC6234o oVar) {
            this.f19167a = oVar;
        }

        /* renamed from: a */
        public void m50206a(C6228i iVar, C6211b bVar) {
            this.f19169c = (C6228i) C6808a.m47828a(iVar);
            this.f19170d = (C6211b) C6808a.m47828a(bVar);
            this.f19167a.mo48808a(iVar.f19253h);
            m50210a();
        }

        /* renamed from: a */
        public void m50208a(DrmInitData drmInitData) {
            C6230j a = this.f19169c.m50160a(this.f19168b.f19265a.f19106a);
            this.f19167a.mo48808a(this.f19169c.f19253h.m51141a(drmInitData.m50727a(a != null ? a.f19261b : null)));
        }

        /* renamed from: a */
        public void m50210a() {
            this.f19168b.m50158a();
            this.f19171e = 0;
            this.f19173g = 0;
            this.f19172f = 0;
            this.f19174h = 0;
        }

        /* renamed from: a */
        public void m50209a(long j) {
            long a = C6011c.m50783a(j);
            for (int i = this.f19171e; i < this.f19168b.f19270f && this.f19168b.m50153b(i) < a; i++) {
                if (this.f19168b.f19276l[i]) {
                    this.f19174h = i;
                }
            }
        }

        /* renamed from: b */
        public boolean m50205b() {
            this.f19171e++;
            this.f19172f++;
            int i = this.f19172f;
            int[] iArr = this.f19168b.f19272h;
            int i2 = this.f19173g;
            if (i != iArr[i2]) {
                return true;
            }
            this.f19173g = i2 + 1;
            this.f19172f = 0;
            return false;
        }

        /* renamed from: c */
        public int m50204c() {
            C6836r rVar;
            int i;
            if (!this.f19168b.f19277m) {
                return 0;
            }
            C6230j e = m50202e();
            if (e.f19263d != 0) {
                rVar = this.f19168b.f19281q;
                i = e.f19263d;
            } else {
                byte[] bArr = e.f19264e;
                this.f19176j.m47601a(bArr, bArr.length);
                rVar = this.f19176j;
                i = bArr.length;
            }
            boolean z = this.f19168b.f19278n[this.f19171e];
            this.f19175i.f22633a[0] = (byte) ((z ? 128 : 0) | i);
            this.f19175i.m47596c(0);
            this.f19167a.mo48801a(this.f19175i, 1);
            this.f19167a.mo48801a(rVar, i);
            if (!z) {
                return i + 1;
            }
            C6836r rVar2 = this.f19168b.f19281q;
            int i2 = rVar2.m47587i();
            rVar2.m47594d(-2);
            int i3 = (i2 * 6) + 2;
            this.f19167a.mo48801a(rVar2, i3);
            return i + 1 + i3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public void m50203d() {
            if (this.f19168b.f19277m) {
                C6836r rVar = this.f19168b.f19281q;
                C6230j e = m50202e();
                if (e.f19263d != 0) {
                    rVar.m47594d(e.f19263d);
                }
                if (this.f19168b.f19278n[this.f19171e]) {
                    rVar.m47594d(rVar.m47587i() * 6);
                }
            }
        }

        /* renamed from: e */
        private C6230j m50202e() {
            return this.f19168b.f19279o != null ? this.f19168b.f19279o : this.f19169c.m50160a(this.f19168b.f19265a.f19106a);
        }
    }
}
