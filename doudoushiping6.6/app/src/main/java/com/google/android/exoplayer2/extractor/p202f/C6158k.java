package com.google.android.exoplayer2.extractor.p202f;

import android.util.Log;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6830o;
import com.google.android.exoplayer2.util.C6836r;
import com.google.android.exoplayer2.util.C6837s;
import java.util.Collections;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.google.android.exoplayer2.extractor.f.k */
/* loaded from: classes4.dex */
public final class C6158k implements AbstractC6151h {

    /* renamed from: a */
    private static final String f18640a = "H265Reader";

    /* renamed from: b */
    private static final int f18641b = 9;

    /* renamed from: c */
    private static final int f18642c = 16;

    /* renamed from: d */
    private static final int f18643d = 21;

    /* renamed from: e */
    private static final int f18644e = 32;

    /* renamed from: f */
    private static final int f18645f = 33;

    /* renamed from: g */
    private static final int f18646g = 34;

    /* renamed from: h */
    private static final int f18647h = 39;

    /* renamed from: i */
    private static final int f18648i = 40;

    /* renamed from: j */
    private final C6170t f18649j;

    /* renamed from: k */
    private String f18650k;

    /* renamed from: l */
    private AbstractC6234o f18651l;

    /* renamed from: m */
    private C6159a f18652m;

    /* renamed from: n */
    private boolean f18653n;

    /* renamed from: u */
    private long f18660u;

    /* renamed from: v */
    private long f18661v;

    /* renamed from: o */
    private final boolean[] f18654o = new boolean[3];

    /* renamed from: p */
    private final C6163o f18655p = new C6163o(32, 128);

    /* renamed from: q */
    private final C6163o f18656q = new C6163o(33, 128);

    /* renamed from: r */
    private final C6163o f18657r = new C6163o(34, 128);

    /* renamed from: s */
    private final C6163o f18658s = new C6163o(39, 128);

    /* renamed from: t */
    private final C6163o f18659t = new C6163o(40, 128);

    /* renamed from: w */
    private final C6836r f18662w = new C6836r();

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: b */
    public void mo50370b() {
    }

    public C6158k(C6170t tVar) {
        this.f18649j = tVar;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50374a() {
        C6830o.m47636a(this.f18654o);
        this.f18655p.m50366a();
        this.f18656q.m50366a();
        this.f18657r.m50366a();
        this.f18658s.m50366a();
        this.f18659t.m50366a();
        this.f18652m.m50387a();
        this.f18660u = 0L;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50372a(AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        dVar.m50326a();
        this.f18650k = dVar.m50324c();
        this.f18651l = gVar.mo49039a(dVar.m50325b(), 2);
        this.f18652m = new C6159a(this.f18651l);
        this.f18649j.m50352a(gVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50373a(long j, boolean z) {
        this.f18661v = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50371a(C6836r rVar) {
        while (rVar.m47599b() > 0) {
            int d = rVar.m47595d();
            int c = rVar.m47597c();
            byte[] bArr = rVar.f22633a;
            this.f18660u += rVar.m47599b();
            this.f18651l.mo48801a(rVar, rVar.m47599b());
            while (d < c) {
                int a = C6830o.m47637a(bArr, d, c, this.f18654o);
                if (a == c) {
                    m50390a(bArr, d, c);
                    return;
                }
                int c2 = C6830o.m47633c(bArr, a);
                int i = a - d;
                if (i > 0) {
                    m50390a(bArr, d, a);
                }
                int i2 = c - a;
                long j = this.f18660u - i2;
                m50389b(j, i2, i < 0 ? -i : 0, this.f18661v);
                m50393a(j, i2, c2, this.f18661v);
                d = a + 3;
            }
        }
    }

    /* renamed from: a */
    private void m50393a(long j, int i, int i2, long j2) {
        if (this.f18653n) {
            this.f18652m.m50384a(j, i, i2, j2);
        } else {
            this.f18655p.m50365a(i2);
            this.f18656q.m50365a(i2);
            this.f18657r.m50365a(i2);
        }
        this.f18658s.m50365a(i2);
        this.f18659t.m50365a(i2);
    }

    /* renamed from: a */
    private void m50390a(byte[] bArr, int i, int i2) {
        if (this.f18653n) {
            this.f18652m.m50383a(bArr, i, i2);
        } else {
            this.f18655p.m50364a(bArr, i, i2);
            this.f18656q.m50364a(bArr, i, i2);
            this.f18657r.m50364a(bArr, i, i2);
        }
        this.f18658s.m50364a(bArr, i, i2);
        this.f18659t.m50364a(bArr, i, i2);
    }

    /* renamed from: b */
    private void m50389b(long j, int i, int i2, long j2) {
        if (this.f18653n) {
            this.f18652m.m50385a(j, i);
        } else {
            this.f18655p.m50362b(i2);
            this.f18656q.m50362b(i2);
            this.f18657r.m50362b(i2);
            if (this.f18655p.m50363b() && this.f18656q.m50363b() && this.f18657r.m50363b()) {
                this.f18651l.mo48808a(m50391a(this.f18650k, this.f18655p, this.f18656q, this.f18657r));
                this.f18653n = true;
            }
        }
        if (this.f18658s.m50362b(i2)) {
            this.f18662w.m47601a(this.f18658s.f18728a, C6830o.m47639a(this.f18658s.f18728a, this.f18658s.f18729b));
            this.f18662w.m47594d(5);
            this.f18649j.m50353a(j2, this.f18662w);
        }
        if (this.f18659t.m50362b(i2)) {
            this.f18662w.m47601a(this.f18659t.f18728a, C6830o.m47639a(this.f18659t.f18728a, this.f18659t.f18729b));
            this.f18662w.m47594d(5);
            this.f18649j.m50353a(j2, this.f18662w);
        }
    }

    /* renamed from: a */
    private static Format m50391a(String str, C6163o oVar, C6163o oVar2, C6163o oVar3) {
        float f;
        byte[] bArr = new byte[oVar.f18729b + oVar2.f18729b + oVar3.f18729b];
        System.arraycopy(oVar.f18728a, 0, bArr, 0, oVar.f18729b);
        System.arraycopy(oVar2.f18728a, 0, bArr, oVar.f18729b, oVar2.f18729b);
        System.arraycopy(oVar3.f18728a, 0, bArr, oVar.f18729b + oVar2.f18729b, oVar3.f18729b);
        C6837s sVar = new C6837s(oVar2.f18728a, 0, oVar2.f18729b);
        sVar.m47568a(44);
        int c = sVar.m47563c(3);
        sVar.m47569a();
        sVar.m47568a(88);
        sVar.m47568a(8);
        int i = 0;
        for (int i2 = 0; i2 < c; i2++) {
            if (sVar.m47566b()) {
                i += 89;
            }
            if (sVar.m47566b()) {
                i += 8;
            }
        }
        sVar.m47568a(i);
        if (c > 0) {
            sVar.m47568a((8 - c) * 2);
        }
        sVar.m47562d();
        int d = sVar.m47562d();
        if (d == 3) {
            sVar.m47569a();
        }
        int d2 = sVar.m47562d();
        int d3 = sVar.m47562d();
        if (sVar.m47566b()) {
            int d4 = sVar.m47562d();
            int d5 = sVar.m47562d();
            int d6 = sVar.m47562d();
            int d7 = sVar.m47562d();
            d2 -= ((d == 1 || d == 2) ? 2 : 1) * (d4 + d5);
            d3 -= (d == 1 ? 2 : 1) * (d6 + d7);
        }
        int i3 = d2;
        int i4 = d3;
        sVar.m47562d();
        sVar.m47562d();
        int d8 = sVar.m47562d();
        for (int i5 = sVar.m47566b() ? 0 : c; i5 <= c; i5++) {
            sVar.m47562d();
            sVar.m47562d();
            sVar.m47562d();
        }
        sVar.m47562d();
        sVar.m47562d();
        sVar.m47562d();
        sVar.m47562d();
        sVar.m47562d();
        sVar.m47562d();
        if (sVar.m47566b() && sVar.m47566b()) {
            m50392a(sVar);
        }
        sVar.m47568a(2);
        if (sVar.m47566b()) {
            sVar.m47568a(8);
            sVar.m47562d();
            sVar.m47562d();
            sVar.m47569a();
        }
        m50388b(sVar);
        if (sVar.m47566b()) {
            for (int i6 = 0; i6 < sVar.m47562d(); i6++) {
                sVar.m47568a(d8 + 4 + 1);
            }
        }
        sVar.m47568a(2);
        float f2 = 1.0f;
        if (sVar.m47566b() && sVar.m47566b()) {
            int c2 = sVar.m47563c(8);
            if (c2 == 255) {
                int c3 = sVar.m47563c(16);
                int c4 = sVar.m47563c(16);
                if (!(c3 == 0 || c4 == 0)) {
                    f2 = c3 / c4;
                }
                f = f2;
            } else if (c2 < C6830o.f22603c.length) {
                f = C6830o.f22603c[c2];
            } else {
                Log.w(f18640a, "Unexpected aspect_ratio_idc value: " + c2);
            }
            return Format.m51136a(str, C6828n.f22580i, (String) null, -1, -1, i3, i4, -1.0f, Collections.singletonList(bArr), -1, f, (DrmInitData) null);
        }
        f = 1.0f;
        return Format.m51136a(str, C6828n.f22580i, (String) null, -1, -1, i3, i4, -1.0f, Collections.singletonList(bArr), -1, f, (DrmInitData) null);
    }

    /* renamed from: a */
    private static void m50392a(C6837s sVar) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                if (!sVar.m47566b()) {
                    sVar.m47562d();
                } else {
                    int min = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        sVar.m47560e();
                    }
                    for (int i3 = 0; i3 < min; i3++) {
                        sVar.m47560e();
                    }
                }
                int i4 = 3;
                if (i != 3) {
                    i4 = 1;
                }
                i2 += i4;
            }
        }
    }

    /* renamed from: b */
    private static void m50388b(C6837s sVar) {
        int d = sVar.m47562d();
        boolean z = false;
        int i = 0;
        for (int i2 = 0; i2 < d; i2++) {
            if (i2 != 0) {
                z = sVar.m47566b();
            }
            if (z) {
                sVar.m47569a();
                sVar.m47562d();
                for (int i3 = 0; i3 <= i; i3++) {
                    if (sVar.m47566b()) {
                        sVar.m47569a();
                    }
                }
            } else {
                int d2 = sVar.m47562d();
                int d3 = sVar.m47562d();
                i = d2 + d3;
                for (int i4 = 0; i4 < d2; i4++) {
                    sVar.m47562d();
                    sVar.m47569a();
                }
                for (int i5 = 0; i5 < d3; i5++) {
                    sVar.m47562d();
                    sVar.m47569a();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.f.k$a */
    /* loaded from: classes4.dex */
    public static final class C6159a {

        /* renamed from: a */
        private static final int f18663a = 2;

        /* renamed from: b */
        private final AbstractC6234o f18664b;

        /* renamed from: c */
        private long f18665c;

        /* renamed from: d */
        private boolean f18666d;

        /* renamed from: e */
        private int f18667e;

        /* renamed from: f */
        private long f18668f;

        /* renamed from: g */
        private boolean f18669g;

        /* renamed from: h */
        private boolean f18670h;

        /* renamed from: i */
        private boolean f18671i;

        /* renamed from: j */
        private boolean f18672j;

        /* renamed from: k */
        private boolean f18673k;

        /* renamed from: l */
        private long f18674l;

        /* renamed from: m */
        private long f18675m;

        /* renamed from: n */
        private boolean f18676n;

        public C6159a(AbstractC6234o oVar) {
            this.f18664b = oVar;
        }

        /* renamed from: a */
        public void m50387a() {
            this.f18669g = false;
            this.f18670h = false;
            this.f18671i = false;
            this.f18672j = false;
            this.f18673k = false;
        }

        /* renamed from: a */
        public void m50384a(long j, int i, int i2, long j2) {
            this.f18670h = false;
            this.f18671i = false;
            this.f18668f = j2;
            this.f18667e = 0;
            this.f18665c = j;
            boolean z = true;
            if (i2 >= 32) {
                if (!this.f18673k && this.f18672j) {
                    m50386a(i);
                    this.f18672j = false;
                }
                if (i2 <= 34) {
                    this.f18671i = !this.f18673k;
                    this.f18673k = true;
                }
            }
            this.f18666d = i2 >= 16 && i2 <= 21;
            if (!this.f18666d && i2 > 9) {
                z = false;
            }
            this.f18669g = z;
        }

        /* renamed from: a */
        public void m50383a(byte[] bArr, int i, int i2) {
            if (this.f18669g) {
                int i3 = this.f18667e;
                int i4 = (i + 2) - i3;
                if (i4 < i2) {
                    this.f18670h = (bArr[i4] & C19592n.f60139a) != 0;
                    this.f18669g = false;
                    return;
                }
                this.f18667e = i3 + (i2 - i);
            }
        }

        /* renamed from: a */
        public void m50385a(long j, int i) {
            if (this.f18673k && this.f18670h) {
                this.f18676n = this.f18666d;
                this.f18673k = false;
            } else if (this.f18671i || this.f18670h) {
                if (this.f18672j) {
                    m50386a(i + ((int) (j - this.f18665c)));
                }
                this.f18674l = this.f18665c;
                this.f18675m = this.f18668f;
                this.f18672j = true;
                this.f18676n = this.f18666d;
            }
        }

        /* renamed from: a */
        private void m50386a(int i) {
            boolean z = this.f18676n;
            this.f18664b.mo48812a(this.f18675m, z ? 1 : 0, (int) (this.f18665c - this.f18674l), i, null);
        }
    }
}
