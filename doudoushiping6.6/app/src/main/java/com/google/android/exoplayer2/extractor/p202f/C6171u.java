package com.google.android.exoplayer2.extractor.p202f;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6809aa;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6836r;

/* renamed from: com.google.android.exoplayer2.extractor.f.u */
/* loaded from: classes4.dex */
public final class C6171u implements AbstractC6168r {

    /* renamed from: a */
    private C6809aa f18794a;

    /* renamed from: b */
    private AbstractC6234o f18795b;

    /* renamed from: c */
    private boolean f18796c;

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6168r
    /* renamed from: a */
    public void mo50334a(C6809aa aaVar, AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        this.f18794a = aaVar;
        dVar.m50326a();
        this.f18795b = gVar.mo49039a(dVar.m50325b(), 4);
        this.f18795b.mo48808a(Format.m51125a(dVar.m50324c(), C6828n.f22567ag, (String) null, -1, (DrmInitData) null));
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6168r
    /* renamed from: a */
    public void mo50333a(C6836r rVar) {
        if (!this.f18796c) {
            if (this.f18794a.m47816c() != C6011c.f17743b) {
                this.f18795b.mo48808a(Format.m51137a(null, C6828n.f22567ag, this.f18794a.m47816c()));
                this.f18796c = true;
            } else {
                return;
            }
        }
        int b = rVar.m47599b();
        this.f18795b.mo48801a(rVar, b);
        this.f18795b.mo48812a(this.f18794a.m47818b(), 1, b, 0, null);
    }
}
