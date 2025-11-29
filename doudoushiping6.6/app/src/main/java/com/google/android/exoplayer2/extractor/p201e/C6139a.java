package com.google.android.exoplayer2.extractor.p201e;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.e.a */
/* loaded from: classes4.dex */
public final class C6139a implements AbstractC6138e {

    /* renamed from: d */
    private static final int f18448d = 9;

    /* renamed from: e */
    private static final int f18449e = 8;

    /* renamed from: f */
    private static final int f18450f = C6812ad.m47729h("RCC\u0001");

    /* renamed from: g */
    private static final int f18451g = 4;

    /* renamed from: h */
    private static final int f18452h = 8;

    /* renamed from: i */
    private static final int f18453i = 0;

    /* renamed from: j */
    private static final int f18454j = 1;

    /* renamed from: k */
    private static final int f18455k = 2;

    /* renamed from: l */
    private final Format f18456l;

    /* renamed from: n */
    private AbstractC6234o f18458n;

    /* renamed from: p */
    private int f18460p;

    /* renamed from: q */
    private long f18461q;

    /* renamed from: r */
    private int f18462r;

    /* renamed from: s */
    private int f18463s;

    /* renamed from: m */
    private final C6836r f18457m = new C6836r(9);

    /* renamed from: o */
    private int f18459o = 0;

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    public C6139a(Format format) {
        this.f18456l = format;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        gVar.mo49036a(new AbstractC6199m.C6201b(C6011c.f17743b));
        this.f18458n = gVar.mo49039a(0, 3);
        gVar.mo49041a();
        this.f18458n.mo48808a(this.f18456l);
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public boolean mo49131a(AbstractC6140f fVar) throws IOException, InterruptedException {
        this.f18457m.m47606a();
        fVar.mo50434c(this.f18457m.f22633a, 0, 8);
        return this.f18457m.m47577s() == f18450f;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        while (true) {
            int i = this.f18459o;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        m50448d(fVar);
                        this.f18459o = 1;
                        return 0;
                    }
                    throw new IllegalStateException();
                } else if (m50449c(fVar)) {
                    this.f18459o = 2;
                } else {
                    this.f18459o = 0;
                    return -1;
                }
            } else if (!m50450b(fVar)) {
                return -1;
            } else {
                this.f18459o = 1;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        this.f18459o = 0;
    }

    /* renamed from: b */
    private boolean m50450b(AbstractC6140f fVar) throws IOException, InterruptedException {
        this.f18457m.m47606a();
        if (!fVar.mo50442a(this.f18457m.f22633a, 0, 8, true)) {
            return false;
        }
        if (this.f18457m.m47577s() == f18450f) {
            this.f18460p = this.f18457m.m47588h();
            return true;
        }
        throw new IOException("Input not RawCC");
    }

    /* renamed from: c */
    private boolean m50449c(AbstractC6140f fVar) throws IOException, InterruptedException {
        this.f18457m.m47606a();
        int i = this.f18460p;
        if (i == 0) {
            if (!fVar.mo50442a(this.f18457m.f22633a, 0, 5, true)) {
                return false;
            }
            this.f18461q = (this.f18457m.m47579q() * 1000) / 45;
        } else if (i != 1) {
            throw new ParserException("Unsupported version number: " + this.f18460p);
        } else if (!fVar.mo50442a(this.f18457m.f22633a, 0, 9, true)) {
            return false;
        } else {
            this.f18461q = this.f18457m.m47575u();
        }
        this.f18462r = this.f18457m.m47588h();
        this.f18463s = 0;
        return true;
    }

    /* renamed from: d */
    private void m50448d(AbstractC6140f fVar) throws IOException, InterruptedException {
        while (this.f18462r > 0) {
            this.f18457m.m47606a();
            fVar.mo50438b(this.f18457m.f22633a, 0, 3);
            this.f18458n.mo48801a(this.f18457m, 3);
            this.f18463s += 3;
            this.f18462r--;
        }
        int i = this.f18463s;
        if (i > 0) {
            this.f18458n.mo48812a(this.f18461q, 1, i, 0, null);
        }
    }
}
