package com.google.android.exoplayer2.extractor.p202f;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6193h;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6809aa;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6835q;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.f.v */
/* loaded from: classes4.dex */
public final class C6172v implements AbstractC6138e {

    /* renamed from: C */
    private static final int f18799C = 9400;

    /* renamed from: D */
    private static final int f18800D = 5;

    /* renamed from: e */
    public static final int f18802e = 0;

    /* renamed from: f */
    public static final int f18803f = 1;

    /* renamed from: g */
    public static final int f18804g = 2;

    /* renamed from: h */
    public static final int f18805h = 3;

    /* renamed from: i */
    public static final int f18806i = 4;

    /* renamed from: j */
    public static final int f18807j = 15;

    /* renamed from: k */
    public static final int f18808k = 17;

    /* renamed from: l */
    public static final int f18809l = 129;

    /* renamed from: m */
    public static final int f18810m = 138;

    /* renamed from: n */
    public static final int f18811n = 130;

    /* renamed from: o */
    public static final int f18812o = 135;

    /* renamed from: p */
    public static final int f18813p = 2;

    /* renamed from: q */
    public static final int f18814q = 27;

    /* renamed from: r */
    public static final int f18815r = 36;

    /* renamed from: s */
    public static final int f18816s = 21;

    /* renamed from: t */
    public static final int f18817t = 134;

    /* renamed from: u */
    public static final int f18818u = 89;

    /* renamed from: v */
    private static final int f18819v = 188;

    /* renamed from: w */
    private static final int f18820w = 71;

    /* renamed from: x */
    private static final int f18821x = 0;

    /* renamed from: y */
    private static final int f18822y = 8192;

    /* renamed from: E */
    private final int f18824E;

    /* renamed from: F */
    private final List<C6809aa> f18825F;

    /* renamed from: G */
    private final C6836r f18826G;

    /* renamed from: H */
    private final SparseIntArray f18827H;

    /* renamed from: I */
    private final AbstractC6177w.AbstractC6180c f18828I;

    /* renamed from: J */
    private final SparseArray<AbstractC6177w> f18829J;

    /* renamed from: K */
    private final SparseBooleanArray f18830K;

    /* renamed from: L */
    private AbstractC6187g f18831L;

    /* renamed from: M */
    private int f18832M;

    /* renamed from: N */
    private boolean f18833N;

    /* renamed from: O */
    private AbstractC6177w f18834O;

    /* renamed from: P */
    private int f18835P;

    /* renamed from: d */
    public static final AbstractC6193h f18801d = new AbstractC6193h() { // from class: com.google.android.exoplayer2.extractor.f.v.1
        @Override // com.google.android.exoplayer2.extractor.AbstractC6193h
        /* renamed from: a */
        public AbstractC6138e[] mo50174a() {
            return new AbstractC6138e[]{new C6172v()};
        }
    };

    /* renamed from: z */
    private static final long f18823z = C6812ad.m47729h("AC-3");

    /* renamed from: A */
    private static final long f18797A = C6812ad.m47729h("EAC3");

    /* renamed from: B */
    private static final long f18798B = C6812ad.m47729h("HEVC");

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.f.v$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6174a {
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    /* renamed from: b */
    static /* synthetic */ int m50345b(C6172v vVar) {
        int i = vVar.f18832M;
        vVar.f18832M = i + 1;
        return i;
    }

    public C6172v() {
        this(0);
    }

    public C6172v(int i) {
        this(1, i);
    }

    public C6172v(int i, int i2) {
        this(i, new C6809aa(0L), new C6147e(i2));
    }

    public C6172v(int i, C6809aa aaVar, AbstractC6177w.AbstractC6180c cVar) {
        this.f18828I = (AbstractC6177w.AbstractC6180c) C6808a.m47828a(cVar);
        this.f18824E = i;
        if (i == 1 || i == 2) {
            this.f18825F = Collections.singletonList(aaVar);
        } else {
            this.f18825F = new ArrayList();
            this.f18825F.add(aaVar);
        }
        this.f18826G = new C6836r(new byte[f18799C], 0);
        this.f18830K = new SparseBooleanArray();
        this.f18829J = new SparseArray<>();
        this.f18827H = new SparseIntArray();
        m50341e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
        r2 = r2 + 1;
     */
    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo49131a(com.google.android.exoplayer2.extractor.AbstractC6140f r7) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r6 = this;
            com.google.android.exoplayer2.util.r r0 = r6.f18826G
            byte[] r0 = r0.f22633a
            r1 = 0
            r2 = 940(0x3ac, float:1.317E-42)
            r7.mo50434c(r0, r1, r2)
            r2 = 0
        Lb:
            r3 = 188(0xbc, float:2.63E-43)
            if (r2 >= r3) goto L27
            r3 = 0
        L10:
            r4 = 5
            if (r3 != r4) goto L18
            r7.mo50440b(r2)
            r7 = 1
            return r7
        L18:
            int r4 = r3 * 188
            int r4 = r4 + r2
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L24
            int r2 = r2 + 1
            goto Lb
        L24:
            int r3 = r3 + 1
            goto L10
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p202f.C6172v.mo49131a(com.google.android.exoplayer2.extractor.f):boolean");
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        this.f18831L = gVar;
        gVar.mo49036a(new AbstractC6199m.C6201b(C6011c.f17743b));
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        int size = this.f18825F.size();
        for (int i = 0; i < size; i++) {
            this.f18825F.get(i).m47814d();
        }
        this.f18826G.m47606a();
        this.f18827H.clear();
        m50341e();
        this.f18835P = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        byte[] bArr = this.f18826G.f22633a;
        if (9400 - this.f18826G.m47595d() < 188) {
            int b = this.f18826G.m47599b();
            if (b > 0) {
                System.arraycopy(bArr, this.f18826G.m47595d(), bArr, 0, b);
            }
            this.f18826G.m47601a(bArr, b);
        }
        while (this.f18826G.m47599b() < 188) {
            int c = this.f18826G.m47597c();
            int a = fVar.mo50443a(bArr, c, 9400 - c);
            if (a == -1) {
                return -1;
            }
            this.f18826G.m47598b(c + a);
        }
        int c2 = this.f18826G.m47597c();
        int d = this.f18826G.m47595d();
        int i = d;
        while (i < c2 && bArr[i] != 71) {
            i++;
        }
        this.f18826G.m47596c(i);
        int i2 = i + 188;
        if (i2 > c2) {
            this.f18835P += i - d;
            if (this.f18824E != 2 || this.f18835P <= 376) {
                return 0;
            }
            throw new ParserException("Cannot find sync byte. Most likely not a Transport Stream.");
        }
        this.f18835P = 0;
        int s = this.f18826G.m47577s();
        if ((8388608 & s) != 0) {
            this.f18826G.m47596c(i2);
            return 0;
        }
        boolean z = (4194304 & s) != 0;
        int i3 = (2096896 & s) >> 8;
        boolean z2 = (s & 32) != 0;
        AbstractC6177w wVar = (s & 16) != 0 ? this.f18829J.get(i3) : null;
        if (wVar == null) {
            this.f18826G.m47596c(i2);
            return 0;
        }
        if (this.f18824E != 2) {
            int i4 = s & 15;
            int i5 = this.f18827H.get(i3, i4 - 1);
            this.f18827H.put(i3, i4);
            if (i5 == i4) {
                this.f18826G.m47596c(i2);
                return 0;
            } else if (i4 != ((i5 + 1) & 15)) {
                wVar.mo50331a();
            }
        }
        if (z2) {
            this.f18826G.m47594d(this.f18826G.m47588h());
        }
        this.f18826G.m47598b(i2);
        wVar.mo50329a(this.f18826G, z);
        this.f18826G.m47598b(c2);
        this.f18826G.m47596c(i2);
        return 0;
    }

    /* renamed from: e */
    private void m50341e() {
        this.f18830K.clear();
        this.f18829J.clear();
        SparseArray<AbstractC6177w> a = this.f18828I.mo50328a();
        int size = a.size();
        for (int i = 0; i < size; i++) {
            this.f18829J.put(a.keyAt(i), a.valueAt(i));
        }
        this.f18829J.put(0, new C6169s(new C6175b()));
        this.f18834O = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.f.v$b */
    /* loaded from: classes4.dex */
    public class C6175b implements AbstractC6168r {

        /* renamed from: b */
        private final C6835q f18837b = new C6835q(new byte[4]);

        @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6168r
        /* renamed from: a */
        public void mo50334a(C6809aa aaVar, AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        }

        public C6175b() {
        }

        @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6168r
        /* renamed from: a */
        public void mo50333a(C6836r rVar) {
            if (rVar.m47588h() == 0) {
                rVar.m47594d(7);
                int b = rVar.m47599b() / 4;
                for (int i = 0; i < b; i++) {
                    rVar.m47603a(this.f18837b, 4);
                    int c = this.f18837b.m47618c(16);
                    this.f18837b.m47621b(3);
                    if (c == 0) {
                        this.f18837b.m47621b(13);
                    } else {
                        int c2 = this.f18837b.m47618c(13);
                        C6172v.this.f18829J.put(c2, new C6169s(new C6176c(c2)));
                        C6172v.m50345b(C6172v.this);
                    }
                }
                if (C6172v.this.f18824E != 2) {
                    C6172v.this.f18829J.remove(0);
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.f.v$c */
    /* loaded from: classes4.dex */
    private class C6176c implements AbstractC6168r {

        /* renamed from: b */
        private static final int f18838b = 5;

        /* renamed from: c */
        private static final int f18839c = 10;

        /* renamed from: d */
        private static final int f18840d = 106;

        /* renamed from: e */
        private static final int f18841e = 122;

        /* renamed from: f */
        private static final int f18842f = 123;

        /* renamed from: g */
        private static final int f18843g = 89;

        /* renamed from: h */
        private final C6835q f18845h = new C6835q(new byte[5]);

        /* renamed from: i */
        private final SparseArray<AbstractC6177w> f18846i = new SparseArray<>();

        /* renamed from: j */
        private final SparseIntArray f18847j = new SparseIntArray();

        /* renamed from: k */
        private final int f18848k;

        @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6168r
        /* renamed from: a */
        public void mo50334a(C6809aa aaVar, AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        }

        public C6176c(int i) {
            this.f18848k = i;
        }

        @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6168r
        /* renamed from: a */
        public void mo50333a(C6836r rVar) {
            C6809aa aaVar;
            if (rVar.m47588h() == 2) {
                int i = 0;
                if (C6172v.this.f18824E == 1 || C6172v.this.f18824E == 2 || C6172v.this.f18832M == 1) {
                    aaVar = (C6809aa) C6172v.this.f18825F.get(0);
                } else {
                    aaVar = new C6809aa(((C6809aa) C6172v.this.f18825F.get(0)).m47820a());
                    C6172v.this.f18825F.add(aaVar);
                }
                rVar.m47594d(2);
                int i2 = rVar.m47587i();
                int i3 = 5;
                rVar.m47594d(5);
                rVar.m47603a(this.f18845h, 2);
                int i4 = 4;
                this.f18845h.m47621b(4);
                rVar.m47594d(this.f18845h.m47618c(12));
                if (C6172v.this.f18824E == 2 && C6172v.this.f18834O == null) {
                    AbstractC6177w.C6179b bVar = new AbstractC6177w.C6179b(21, null, null, new byte[0]);
                    C6172v vVar = C6172v.this;
                    vVar.f18834O = vVar.f18828I.mo50327a(21, bVar);
                    C6172v.this.f18834O.mo50330a(aaVar, C6172v.this.f18831L, new AbstractC6177w.C6181d(i2, 21, 8192));
                }
                this.f18846i.clear();
                this.f18847j.clear();
                int b = rVar.m47599b();
                while (b > 0) {
                    rVar.m47603a(this.f18845h, i3);
                    int c = this.f18845h.m47618c(8);
                    this.f18845h.m47621b(3);
                    int c2 = this.f18845h.m47618c(13);
                    this.f18845h.m47621b(i4);
                    int c3 = this.f18845h.m47618c(12);
                    AbstractC6177w.C6179b a = m50332a(rVar, c3);
                    if (c == 6) {
                        c = a.f18852a;
                    }
                    b -= c3 + 5;
                    int i5 = C6172v.this.f18824E == 2 ? c : c2;
                    if (!C6172v.this.f18830K.get(i5)) {
                        AbstractC6177w a2 = (C6172v.this.f18824E == 2 && c == 21) ? C6172v.this.f18834O : C6172v.this.f18828I.mo50327a(c, a);
                        if (C6172v.this.f18824E != 2 || c2 < this.f18847j.get(i5, 8192)) {
                            this.f18847j.put(i5, c2);
                            this.f18846i.put(i5, a2);
                        }
                    }
                    i3 = 5;
                    i4 = 4;
                }
                int size = this.f18847j.size();
                for (int i6 = 0; i6 < size; i6++) {
                    int keyAt = this.f18847j.keyAt(i6);
                    C6172v.this.f18830K.put(keyAt, true);
                    AbstractC6177w valueAt = this.f18846i.valueAt(i6);
                    if (valueAt != null) {
                        if (valueAt != C6172v.this.f18834O) {
                            valueAt.mo50330a(aaVar, C6172v.this.f18831L, new AbstractC6177w.C6181d(i2, keyAt, 8192));
                        }
                        C6172v.this.f18829J.put(this.f18847j.valueAt(i6), valueAt);
                    }
                }
                if (C6172v.this.f18824E != 2) {
                    C6172v.this.f18829J.remove(this.f18848k);
                    C6172v vVar2 = C6172v.this;
                    if (vVar2.f18824E != 1) {
                        i = C6172v.this.f18832M - 1;
                    }
                    vVar2.f18832M = i;
                    if (C6172v.this.f18832M == 0) {
                        C6172v.this.f18831L.mo49041a();
                        C6172v.this.f18833N = true;
                    }
                } else if (!C6172v.this.f18833N) {
                    C6172v.this.f18831L.mo49041a();
                    C6172v.this.f18832M = 0;
                    C6172v.this.f18833N = true;
                }
            }
        }

        /* renamed from: a */
        private AbstractC6177w.C6179b m50332a(C6836r rVar, int i) {
            int d = rVar.m47595d();
            int i2 = i + d;
            String str = null;
            int i3 = -1;
            ArrayList arrayList = null;
            while (rVar.m47595d() < i2) {
                int h = rVar.m47588h();
                int d2 = rVar.m47595d() + rVar.m47588h();
                if (h == 5) {
                    long q = rVar.m47579q();
                    if (q != C6172v.f18823z) {
                        if (q != C6172v.f18797A) {
                            if (q == C6172v.f18798B) {
                                i3 = 36;
                            }
                            rVar.m47594d(d2 - rVar.m47595d());
                        }
                        i3 = 135;
                        rVar.m47594d(d2 - rVar.m47595d());
                    }
                    i3 = 129;
                    rVar.m47594d(d2 - rVar.m47595d());
                } else {
                    if (h != 106) {
                        if (h != 122) {
                            if (h == 123) {
                                i3 = 138;
                            } else if (h == 10) {
                                str = rVar.m47592e(3).trim();
                            } else if (h == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (rVar.m47595d() < d2) {
                                    String trim = rVar.m47592e(3).trim();
                                    int h2 = rVar.m47588h();
                                    byte[] bArr = new byte[4];
                                    rVar.m47600a(bArr, 0, 4);
                                    arrayList2.add(new AbstractC6177w.C6178a(trim, h2, bArr));
                                }
                                arrayList = arrayList2;
                                i3 = 89;
                            }
                            rVar.m47594d(d2 - rVar.m47595d());
                        }
                        i3 = 135;
                        rVar.m47594d(d2 - rVar.m47595d());
                    }
                    i3 = 129;
                    rVar.m47594d(d2 - rVar.m47595d());
                }
            }
            rVar.m47596c(i2);
            return new AbstractC6177w.C6179b(i3, str, arrayList, Arrays.copyOfRange(rVar.f22633a, d, i2));
        }
    }
}
