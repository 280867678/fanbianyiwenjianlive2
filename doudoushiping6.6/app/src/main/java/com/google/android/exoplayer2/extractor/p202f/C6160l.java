package com.google.android.exoplayer2.extractor.p202f;

import android.util.Log;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6836r;

/* renamed from: com.google.android.exoplayer2.extractor.f.l */
/* loaded from: classes4.dex */
public final class C6160l implements AbstractC6151h {

    /* renamed from: a */
    private static final String f18677a = "Id3Reader";

    /* renamed from: b */
    private static final int f18678b = 10;

    /* renamed from: c */
    private final C6836r f18679c = new C6836r(10);

    /* renamed from: d */
    private AbstractC6234o f18680d;

    /* renamed from: e */
    private boolean f18681e;

    /* renamed from: f */
    private long f18682f;

    /* renamed from: g */
    private int f18683g;

    /* renamed from: h */
    private int f18684h;

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50374a() {
        this.f18681e = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50372a(AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        dVar.m50326a();
        this.f18680d = gVar.mo49039a(dVar.m50325b(), 4);
        this.f18680d.mo48808a(Format.m51125a(dVar.m50324c(), C6828n.f22555V, (String) null, -1, (DrmInitData) null));
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50373a(long j, boolean z) {
        if (z) {
            this.f18681e = true;
            this.f18682f = j;
            this.f18683g = 0;
            this.f18684h = 0;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50371a(C6836r rVar) {
        if (this.f18681e) {
            int b = rVar.m47599b();
            int i = this.f18684h;
            if (i < 10) {
                int min = Math.min(b, 10 - i);
                System.arraycopy(rVar.f22633a, rVar.m47595d(), this.f18679c.f22633a, this.f18684h, min);
                if (this.f18684h + min == 10) {
                    this.f18679c.m47596c(0);
                    if (73 == this.f18679c.m47588h() && 68 == this.f18679c.m47588h() && 51 == this.f18679c.m47588h()) {
                        this.f18679c.m47594d(3);
                        this.f18683g = this.f18679c.m47572x() + 10;
                    } else {
                        Log.w(f18677a, "Discarding invalid ID3 tag");
                        this.f18681e = false;
                        return;
                    }
                }
            }
            int min2 = Math.min(b, this.f18683g - this.f18684h);
            this.f18680d.mo48801a(rVar, min2);
            this.f18684h += min2;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: b */
    public void mo50370b() {
        int i;
        if (this.f18681e && (i = this.f18683g) != 0 && this.f18684h == i) {
            this.f18680d.mo48812a(this.f18682f, 1, i, 0, null);
            this.f18681e = false;
        }
    }
}
