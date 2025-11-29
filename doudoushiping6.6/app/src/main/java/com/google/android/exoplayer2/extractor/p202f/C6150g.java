package com.google.android.exoplayer2.extractor.p202f;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6836r;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.f.g */
/* loaded from: classes4.dex */
public final class C6150g implements AbstractC6151h {

    /* renamed from: a */
    private final List<AbstractC6177w.C6178a> f18553a;

    /* renamed from: b */
    private final AbstractC6234o[] f18554b;

    /* renamed from: c */
    private boolean f18555c;

    /* renamed from: d */
    private int f18556d;

    /* renamed from: e */
    private int f18557e;

    /* renamed from: f */
    private long f18558f;

    public C6150g(List<AbstractC6177w.C6178a> list) {
        this.f18553a = list;
        this.f18554b = new AbstractC6234o[list.size()];
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50374a() {
        this.f18555c = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50372a(AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        for (int i = 0; i < this.f18554b.length; i++) {
            AbstractC6177w.C6178a aVar = this.f18553a.get(i);
            dVar.m50326a();
            AbstractC6234o a = gVar.mo49039a(dVar.m50325b(), 3);
            a.mo48808a(Format.m51126a(dVar.m50324c(), C6828n.f22570aj, (String) null, -1, 0, Collections.singletonList(aVar.f18851c), aVar.f18849a, (DrmInitData) null));
            this.f18554b[i] = a;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50373a(long j, boolean z) {
        if (z) {
            this.f18555c = true;
            this.f18558f = j;
            this.f18557e = 0;
            this.f18556d = 2;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: b */
    public void mo50370b() {
        if (this.f18555c) {
            for (AbstractC6234o oVar : this.f18554b) {
                oVar.mo48812a(this.f18558f, 1, this.f18557e, 0, null);
            }
            this.f18555c = false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50371a(C6836r rVar) {
        AbstractC6234o[] oVarArr;
        if (!this.f18555c) {
            return;
        }
        if (this.f18556d != 2 || m50415a(rVar, 32)) {
            if (this.f18556d != 1 || m50415a(rVar, 0)) {
                int d = rVar.m47595d();
                int b = rVar.m47599b();
                for (AbstractC6234o oVar : this.f18554b) {
                    rVar.m47596c(d);
                    oVar.mo48801a(rVar, b);
                }
                this.f18557e += b;
            }
        }
    }

    /* renamed from: a */
    private boolean m50415a(C6836r rVar, int i) {
        if (rVar.m47599b() == 0) {
            return false;
        }
        if (rVar.m47588h() != i) {
            this.f18555c = false;
        }
        this.f18556d--;
        return this.f18555c;
    }
}
