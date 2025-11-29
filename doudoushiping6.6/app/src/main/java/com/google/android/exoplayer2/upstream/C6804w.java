package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.w */
/* loaded from: classes4.dex */
public final class C6804w implements AbstractC6782h {

    /* renamed from: a */
    private final AbstractC6782h f22451a;

    /* renamed from: b */
    private final AbstractC6780g f22452b;

    /* renamed from: c */
    private boolean f22453c;

    /* renamed from: d */
    private long f22454d;

    public C6804w(AbstractC6782h hVar, AbstractC6780g gVar) {
        this.f22451a = (AbstractC6782h) C6808a.m47828a(hVar);
        this.f22452b = (AbstractC6780g) C6808a.m47828a(gVar);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws IOException {
        C6785j jVar2 = jVar;
        this.f22454d = this.f22451a.mo47849a(jVar2);
        if (this.f22454d == 0) {
            return 0L;
        }
        if (jVar2.f22355g == -1 && this.f22454d != -1) {
            jVar2 = new C6785j(jVar2.f22351c, jVar2.f22353e, jVar2.f22354f, this.f22454d, jVar2.f22356h, jVar2.f22357i);
        }
        this.f22453c = true;
        this.f22452b.mo47911a(jVar2);
        return this.f22454d;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws IOException {
        if (this.f22454d == 0) {
            return -1;
        }
        int a = this.f22451a.mo47848a(bArr, i, i2);
        if (a > 0) {
            this.f22452b.mo47910a(bArr, i, a);
            long j = this.f22454d;
            if (j != -1) {
                this.f22454d = j - a;
            }
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        return this.f22451a.mo47847b();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws IOException {
        try {
            this.f22451a.mo47850a();
        } finally {
            if (this.f22453c) {
                this.f22453c = false;
                this.f22452b.mo47912a();
            }
        }
    }
}
