package com.google.android.exoplayer2.extractor.p203g;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6193h;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.util.C6828n;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.g.a */
/* loaded from: classes4.dex */
public final class C6188a implements AbstractC6138e {

    /* renamed from: d */
    public static final AbstractC6193h f18920d = new AbstractC6193h() { // from class: com.google.android.exoplayer2.extractor.g.a.1
        @Override // com.google.android.exoplayer2.extractor.AbstractC6193h
        /* renamed from: a */
        public AbstractC6138e[] mo50174a() {
            return new AbstractC6138e[]{new C6188a()};
        }
    };

    /* renamed from: e */
    private static final int f18921e = 32768;

    /* renamed from: f */
    private AbstractC6187g f18922f;

    /* renamed from: g */
    private AbstractC6234o f18923g;

    /* renamed from: h */
    private C6190b f18924h;

    /* renamed from: i */
    private int f18925i;

    /* renamed from: j */
    private int f18926j;

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public boolean mo49131a(AbstractC6140f fVar) throws IOException, InterruptedException {
        return C6191c.m50294a(fVar) != null;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        this.f18922f = gVar;
        this.f18923g = gVar.mo49039a(0, 1);
        this.f18924h = null;
        gVar.mo49041a();
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        this.f18926j = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        if (this.f18924h == null) {
            this.f18924h = C6191c.m50294a(fVar);
            C6190b bVar = this.f18924h;
            if (bVar != null) {
                this.f18923g.mo48808a(Format.m51132a((String) null, C6828n.f22594w, (String) null, bVar.m50298e(), 32768, this.f18924h.m50296g(), this.f18924h.m50297f(), this.f18924h.m50295h(), (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.f18925i = this.f18924h.m50299d();
            } else {
                throw new ParserException("Unsupported or unrecognized wav header.");
            }
        }
        if (!this.f18924h.m50300c()) {
            C6191c.m50293a(fVar, this.f18924h);
            this.f18922f.mo49036a(this.f18924h);
        }
        int a = this.f18923g.mo48805a(fVar, 32768 - this.f18926j, true);
        if (a != -1) {
            this.f18926j += a;
        }
        int i = this.f18926j / this.f18925i;
        if (i > 0) {
            long a2 = this.f18924h.m50302a(fVar.mo50436c() - this.f18926j);
            int i2 = i * this.f18925i;
            this.f18926j -= i2;
            this.f18923g.mo48812a(a2, 1, i2, this.f18926j, null);
        }
        return a == -1 ? -1 : 0;
    }
}
