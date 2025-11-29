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

/* renamed from: com.google.android.exoplayer2.extractor.f.c */
/* loaded from: classes4.dex */
public final class C6144c implements AbstractC6138e {

    /* renamed from: e */
    private static final int f18490e = 200;

    /* renamed from: g */
    private static final int f18492g = 8192;

    /* renamed from: h */
    private final long f18493h;

    /* renamed from: i */
    private final C6146d f18494i;

    /* renamed from: j */
    private final C6836r f18495j;

    /* renamed from: k */
    private boolean f18496k;

    /* renamed from: d */
    public static final AbstractC6193h f18489d = new AbstractC6193h() { // from class: com.google.android.exoplayer2.extractor.f.c.1
        @Override // com.google.android.exoplayer2.extractor.AbstractC6193h
        /* renamed from: a */
        public AbstractC6138e[] mo50174a() {
            return new AbstractC6138e[]{new C6144c()};
        }
    };

    /* renamed from: f */
    private static final int f18491f = C6812ad.m47729h("ID3");

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    public C6144c() {
        this(0L);
    }

    public C6144c(long j) {
        this.f18493h = j;
        this.f18494i = new C6146d(true);
        this.f18495j = new C6836r(200);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0048, code lost:
        if ((r5 - r4) < 8192) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004a, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003f, code lost:
        r11.mo50447a();
        r5 = r5 + 1;
     */
    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo49131a(com.google.android.exoplayer2.extractor.AbstractC6140f r11) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r10 = this;
            com.google.android.exoplayer2.util.r r0 = new com.google.android.exoplayer2.util.r
            r1 = 10
            r0.<init>(r1)
            com.google.android.exoplayer2.util.q r2 = new com.google.android.exoplayer2.util.q
            byte[] r3 = r0.f22633a
            r2.<init>(r3)
            r3 = 0
            r4 = 0
        L10:
            byte[] r5 = r0.f22633a
            r11.mo50434c(r5, r3, r1)
            r0.m47596c(r3)
            int r5 = r0.m47583m()
            int r6 = com.google.android.exoplayer2.extractor.p202f.C6144c.f18491f
            if (r5 == r6) goto L74
            r11.mo50447a()
            r11.mo50435c(r4)
            r5 = r4
        L27:
            r1 = 0
            r6 = 0
        L29:
            byte[] r7 = r0.f22633a
            r8 = 2
            r11.mo50434c(r7, r3, r8)
            r0.m47596c(r3)
            int r7 = r0.m47587i()
            r8 = 65526(0xfff6, float:9.1821E-41)
            r7 = r7 & r8
            r8 = 65520(0xfff0, float:9.1813E-41)
            if (r7 == r8) goto L4f
            r11.mo50447a()
            int r5 = r5 + 1
            int r1 = r5 - r4
            r6 = 8192(0x2000, float:1.14794E-41)
            if (r1 < r6) goto L4b
            return r3
        L4b:
            r11.mo50435c(r5)
            goto L27
        L4f:
            r7 = 1
            int r1 = r1 + r7
            r8 = 4
            if (r1 < r8) goto L59
            r9 = 188(0xbc, float:2.63E-43)
            if (r6 <= r9) goto L59
            return r7
        L59:
            byte[] r7 = r0.f22633a
            r11.mo50434c(r7, r3, r8)
            r7 = 14
            r2.m47628a(r7)
            r7 = 13
            int r7 = r2.m47618c(r7)
            r8 = 6
            if (r7 > r8) goto L6d
            return r3
        L6d:
            int r8 = r7 + (-6)
            r11.mo50435c(r8)
            int r6 = r6 + r7
            goto L29
        L74:
            r5 = 3
            r0.m47594d(r5)
            int r5 = r0.m47572x()
            int r6 = r5 + 10
            int r4 = r4 + r6
            r11.mo50435c(r5)
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p202f.C6144c.mo49131a(com.google.android.exoplayer2.extractor.f):boolean");
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        this.f18494i.mo50372a(gVar, new AbstractC6177w.C6181d(0, 1));
        gVar.mo49041a();
        gVar.mo49036a(new AbstractC6199m.C6201b(C6011c.f17743b));
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        this.f18496k = false;
        this.f18494i.mo50374a();
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        int a = fVar.mo50443a(this.f18495j.f22633a, 0, 200);
        if (a == -1) {
            return -1;
        }
        this.f18495j.m47596c(0);
        this.f18495j.m47598b(a);
        if (!this.f18496k) {
            this.f18494i.mo50373a(this.f18493h, true);
            this.f18496k = true;
        }
        this.f18494i.mo50371a(this.f18495j);
        return 0;
    }
}
