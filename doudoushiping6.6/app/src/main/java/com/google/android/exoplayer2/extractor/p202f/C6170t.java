package com.google.android.exoplayer2.extractor.p202f;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.text.p209a.C6609f;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6836r;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.f.t */
/* loaded from: classes4.dex */
final class C6170t {

    /* renamed from: a */
    private final List<Format> f18792a;

    /* renamed from: b */
    private final AbstractC6234o[] f18793b;

    public C6170t(List<Format> list) {
        this.f18792a = list;
        this.f18793b = new AbstractC6234o[list.size()];
    }

    /* renamed from: a */
    public void m50352a(AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        for (int i = 0; i < this.f18793b.length; i++) {
            dVar.m50326a();
            AbstractC6234o a = gVar.mo49039a(dVar.m50325b(), 3);
            Format format = this.f18792a.get(i);
            String str = format.f17199h;
            boolean z = C6828n.f22556W.equals(str) || C6828n.f22557X.equals(str);
            C6808a.m47823a(z, "Invalid closed caption mime type provided: " + str);
            a.mo48808a(Format.m51129a(format.f17194c != null ? format.f17194c : dVar.m50324c(), str, (String) null, -1, format.f17217z, format.f17191A, format.f17192B, (DrmInitData) null));
            this.f18793b[i] = a;
        }
    }

    /* renamed from: a */
    public void m50353a(long j, C6836r rVar) {
        C6609f.m48661a(j, rVar, this.f18793b);
    }
}
