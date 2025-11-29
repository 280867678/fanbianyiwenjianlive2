package com.google.android.exoplayer2.upstream.p218a;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.a.b */
/* loaded from: classes4.dex */
public final class C6747b implements AbstractC6782h {

    /* renamed from: a */
    private final AbstractC6782h f22209a;

    /* renamed from: b */
    private final byte[] f22210b;

    /* renamed from: c */
    private C6748c f22211c;

    public C6747b(byte[] bArr, AbstractC6782h hVar) {
        this.f22209a = hVar;
        this.f22210b = bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws IOException {
        long a = this.f22209a.mo47849a(jVar);
        this.f22211c = new C6748c(2, this.f22210b, C6749d.m48054a(jVar.f22356h), jVar.f22353e);
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int a = this.f22209a.mo47848a(bArr, i, i2);
        if (a == -1) {
            return -1;
        }
        this.f22211c.m48057a(bArr, i, a);
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws IOException {
        this.f22211c = null;
        this.f22209a.mo47850a();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        return this.f22209a.mo47847b();
    }
}
