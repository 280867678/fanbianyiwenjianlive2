package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.source.AbstractC6535p;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.source.ads.c */
/* loaded from: classes4.dex */
final class C6400c extends AbstractC6535p {

    /* renamed from: c */
    private final C6395a f20088c;

    public C6400c(AbstractC5959af afVar, C6395a aVar) {
        super(afVar);
        boolean z = false;
        C6808a.m47822b(afVar.mo48981c() == 1);
        C6808a.m47822b(afVar.mo48984b() == 1 ? true : z);
        this.f20088c = aVar;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6535p, com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: a */
    public AbstractC5959af.C5961a mo48994a(int i, AbstractC5959af.C5961a aVar, boolean z) {
        this.f20804b.mo48994a(i, aVar, z);
        aVar.m51018a(aVar.f17296a, aVar.f17297b, aVar.f17298c, aVar.f17299d, aVar.m51010d(), this.f20088c);
        return aVar;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6535p, com.google.android.exoplayer2.AbstractC5959af
    /* renamed from: a */
    public AbstractC5959af.C5962b mo48993a(int i, AbstractC5959af.C5962b bVar, boolean z, long j) {
        AbstractC5959af.C5962b a = super.mo48993a(i, bVar, z, j);
        if (a.f17310i == C6011c.f17743b) {
            a.f17310i = this.f20088c.f20083k;
        }
        return a;
    }
}
