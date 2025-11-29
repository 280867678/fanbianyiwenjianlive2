package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.C6300n;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.source.AbstractC6588x;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.hls.l */
/* loaded from: classes4.dex */
final class C6495l implements AbstractC6588x {

    /* renamed from: a */
    private final int f20524a;

    /* renamed from: b */
    private final C6496m f20525b;

    /* renamed from: c */
    private int f20526c = -1;

    public C6495l(C6496m mVar, int i) {
        this.f20525b = mVar;
        this.f20524a = i;
    }

    /* renamed from: a */
    public void m49178a() {
        C6808a.m47824a(this.f20526c == -1);
        this.f20526c = this.f20525b.m49175a(this.f20524a);
    }

    /* renamed from: d */
    public void m49177d() {
        if (this.f20526c != -1) {
            this.f20525b.m49156b(this.f20524a);
            this.f20526c = -1;
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6588x
    /* renamed from: b */
    public boolean mo48773b() {
        return this.f20526c == -3 || (m49176e() && this.f20525b.m49150c(this.f20526c));
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6588x
    /* renamed from: c */
    public void mo48772c() throws IOException {
        if (this.f20526c != -2) {
            this.f20525b.m49146i();
            return;
        }
        throw new SampleQueueMappingException(this.f20525b.m49148f().m49634a(this.f20524a).m49639a(0).f17199h);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6588x
    /* renamed from: a */
    public int mo48775a(C6300n nVar, C6033e eVar, boolean z) {
        if (m49176e()) {
            return this.f20525b.m49173a(this.f20526c, nVar, eVar, z);
        }
        return -3;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6588x
    /* renamed from: a_ */
    public int mo48774a_(long j) {
        if (m49176e()) {
            return this.f20525b.m49174a(this.f20526c, j);
        }
        return 0;
    }

    /* renamed from: e */
    private boolean m49176e() {
        int i = this.f20526c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }
}
