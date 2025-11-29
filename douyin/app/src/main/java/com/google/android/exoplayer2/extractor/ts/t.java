package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.y;

/* compiled from: SpliceInfoSectionReader.java */
/* loaded from: classes.dex */
public final class t implements q {

    /* renamed from: a  reason: collision with root package name */
    private y f4907a;

    /* renamed from: b  reason: collision with root package name */
    private o f4908b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f4909c;

    @Override // com.google.android.exoplayer2.extractor.ts.q
    public void a(y yVar, g gVar, u.d dVar) {
        this.f4907a = yVar;
        dVar.a();
        this.f4908b = gVar.a(dVar.c(), 4);
        this.f4908b.a(Format.a(dVar.b(), n.g0, (String) null, -1, (DrmInitData) null));
    }

    @Override // com.google.android.exoplayer2.extractor.ts.q
    public void a(q qVar) {
        if (!this.f4909c) {
            if (this.f4907a.c() != C.f4435b) {
                this.f4908b.a(Format.a(null, n.g0, this.f4907a.c()));
                this.f4909c = true;
            } else {
                return;
            }
        }
        int a2 = qVar.a();
        this.f4908b.a(qVar, a2);
        this.f4908b.a(this.f4907a.b(), 1, a2, 0, null);
    }
}
