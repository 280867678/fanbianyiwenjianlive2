package com.google.android.exoplayer2.extractor.p200d;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6193h;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.d.c */
/* loaded from: classes4.dex */
public class C6120c implements AbstractC6138e {

    /* renamed from: d */
    public static final AbstractC6193h f18358d = new AbstractC6193h() { // from class: com.google.android.exoplayer2.extractor.d.c.1
        @Override // com.google.android.exoplayer2.extractor.AbstractC6193h
        /* renamed from: a */
        public AbstractC6138e[] mo50174a() {
            return new AbstractC6138e[]{new C6120c()};
        }
    };

    /* renamed from: e */
    private static final int f18359e = 8;

    /* renamed from: f */
    private AbstractC6187g f18360f;

    /* renamed from: g */
    private AbstractC6126h f18361g;

    /* renamed from: h */
    private boolean f18362h;

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: c */
    public void mo49128c() {
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public boolean mo49131a(AbstractC6140f fVar) throws IOException, InterruptedException {
        try {
            return m50501b(fVar);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49129a(AbstractC6187g gVar) {
        this.f18360f = gVar;
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public void mo49132a(long j, long j2) {
        AbstractC6126h hVar = this.f18361g;
        if (hVar != null) {
            hVar.m50488a(j, j2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6138e
    /* renamed from: a */
    public int mo49130a(AbstractC6140f fVar, C6198l lVar) throws IOException, InterruptedException {
        if (this.f18361g == null) {
            if (m50501b(fVar)) {
                fVar.mo50447a();
            } else {
                throw new ParserException("Failed to determine bitstream type");
            }
        }
        if (!this.f18362h) {
            AbstractC6234o a = this.f18360f.mo49039a(0, 1);
            this.f18360f.mo49041a();
            this.f18361g.m50485a(this.f18360f, a);
            this.f18362h = true;
        }
        return this.f18361g.m50486a(fVar, lVar);
    }

    /* renamed from: b */
    private boolean m50501b(AbstractC6140f fVar) throws IOException, InterruptedException {
        C6123e eVar = new C6123e();
        if (eVar.m50493a(fVar, true) && (eVar.f18374f & 2) == 2) {
            int min = Math.min(eVar.f18381m, 8);
            C6836r rVar = new C6836r(min);
            fVar.mo50434c(rVar.f22633a, 0, min);
            if (C6118b.m50507a(m50502a(rVar))) {
                this.f18361g = new C6118b();
            } else if (C6131j.m50469a(m50502a(rVar))) {
                this.f18361g = new C6131j();
            } else if (C6125g.m50492a(m50502a(rVar))) {
                this.f18361g = new C6125g();
            }
            return true;
        }
        return false;
    }

    /* renamed from: a */
    private static C6836r m50502a(C6836r rVar) {
        rVar.m47596c(0);
        return rVar;
    }
}
