package com.google.android.exoplayer2.extractor.p202f;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6193h;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.f.a */
/* loaded from: classes4.dex */
public final class C6141a implements AbstractC6138e {

    /* renamed from: e */
    private static final int f18465e = 8192;

    /* renamed from: f */
    private static final int f18466f = 2935;

    /* renamed from: g */
    private static final int f18467g = 2786;

    /* renamed from: i */
    private final long f18469i;

    /* renamed from: j */
    private final C6143b f18470j;

    /* renamed from: k */
    private final C6836r f18471k;

    /* renamed from: l */
    private boolean f18472l;

    /* renamed from: d */
    public static final AbstractC6193h f18464d = new AbstractC6193h() { // from class: com.google.android.exoplayer2.extractor.f.a.1
        @Override // com.google.android.exoplayer2.extractor.AbstractC6193h
        /* renamed from: a */
        public AbstractC6138e[] mo50174a() {
            return new AbstractC6138e[]{new C6141a()};
        }
    };

    /* renamed from: h */
    private static final int f18468h = C6812ad.m47729h("ID3");

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    public C6141a() {
        this(0L);
    }

    public C6141a(long j) {
        this.f18469i = j;
        this.f18470j = new C6143b();
        this.f18471k = new C6836r((int) f18467g);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
        if ((r4 - r3) < 8192) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
        r8.mo50447a();
        r4 = r4 + 1;
     */
    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo49131a(com.google.android.exoplayer2.extractor.AbstractC6140f r8) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r7 = this;
            com.google.android.exoplayer2.util.r r0 = new com.google.android.exoplayer2.util.r
            r1 = 10
            r0.<init>(r1)
            r2 = 0
            r3 = 0
        L9:
            byte[] r4 = r0.f22633a
            r8.mo50434c(r4, r2, r1)
            r0.m47596c(r2)
            int r4 = r0.m47583m()
            int r5 = com.google.android.exoplayer2.extractor.p202f.C6141a.f18468h
            if (r4 == r5) goto L58
            r8.mo50447a()
            r8.mo50435c(r3)
            r4 = r3
        L20:
            r1 = 0
        L21:
            byte[] r5 = r0.f22633a
            r6 = 5
            r8.mo50434c(r5, r2, r6)
            r0.m47596c(r2)
            int r5 = r0.m47587i()
            r6 = 2935(0xb77, float:4.113E-42)
            if (r5 == r6) goto L42
            r8.mo50447a()
            int r4 = r4 + 1
            int r1 = r4 - r3
            r5 = 8192(0x2000, float:1.14794E-41)
            if (r1 < r5) goto L3e
            return r2
        L3e:
            r8.mo50435c(r4)
            goto L20
        L42:
            r5 = 1
            int r1 = r1 + r5
            r6 = 4
            if (r1 < r6) goto L48
            return r5
        L48:
            byte[] r5 = r0.f22633a
            int r5 = com.google.android.exoplayer2.audio.C5970a.m50936a(r5)
            r6 = -1
            if (r5 != r6) goto L52
            return r2
        L52:
            int r5 = r5 + (-5)
            r8.mo50435c(r5)
            goto L21
        L58:
            r4 = 3
            r0.m47594d(r4)
            int r4 = r0.m47572x()
            int r5 = r4 + 10
            int r3 = r3 + r5
            r8.mo50435c(r4)
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p202f.C6141a.mo49131a(com.google.android.exoplayer2.extractor.f):boolean");
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        this.f18470j.mo50372a(gVar, new AbstractC6177w.C6181d(0, 1));
        gVar.mo49041a();
        gVar.mo49036a(new AbstractC6199m.C6201b(C6011c.f17743b));
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        this.f18472l = false;
        this.f18470j.mo50374a();
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        int a = fVar.mo50443a(this.f18471k.f22633a, 0, f18467g);
        if (a == -1) {
            return -1;
        }
        this.f18471k.m47596c(0);
        this.f18471k.m47598b(a);
        if (!this.f18472l) {
            this.f18470j.mo50373a(this.f18469i, true);
            this.f18472l = true;
        }
        this.f18470j.mo50371a(this.f18471k);
        return 0;
    }
}
