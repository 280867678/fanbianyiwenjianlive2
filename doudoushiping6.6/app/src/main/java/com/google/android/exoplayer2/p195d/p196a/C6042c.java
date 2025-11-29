package com.google.android.exoplayer2.p195d.p196a;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.C6256m;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.AbstractC6805x;
import com.google.android.exoplayer2.upstream.C6785j;
import java.io.IOException;
import net.butterflytv.rtmp_client.RtmpClient;

/* renamed from: com.google.android.exoplayer2.d.a.c */
/* loaded from: classes4.dex */
public final class C6042c implements AbstractC6782h {
    @AbstractC0209ag

    /* renamed from: a */
    private final AbstractC6805x<? super C6042c> f17852a;

    /* renamed from: b */
    private RtmpClient f17853b;

    /* renamed from: c */
    private Uri f17854c;

    static {
        C6256m.m50023a("goog.exo.rtmp");
    }

    public C6042c() {
        this(null);
    }

    public C6042c(@AbstractC0209ag AbstractC6805x<? super C6042c> xVar) {
        this.f17852a = xVar;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws RtmpClient.RtmpIOException {
        this.f17853b = new RtmpClient();
        this.f17853b.m8692a(jVar.f22351c.toString(), false);
        this.f17854c = jVar.f22351c;
        AbstractC6805x<? super C6042c> xVar = this.f17852a;
        if (xVar == null) {
            return -1L;
        }
        xVar.mo47844a((AbstractC6805x<? super C6042c>) this, jVar);
        return -1L;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws IOException {
        int a = this.f17853b.m8689a(bArr, i, i2);
        if (a == -1) {
            return -1;
        }
        AbstractC6805x<? super C6042c> xVar = this.f17852a;
        if (xVar != null) {
            xVar.mo47845a((AbstractC6805x<? super C6042c>) this, a);
        }
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() {
        if (this.f17854c != null) {
            this.f17854c = null;
            AbstractC6805x<? super C6042c> xVar = this.f17852a;
            if (xVar != null) {
                xVar.mo47846a(this);
            }
        }
        RtmpClient rtmpClient = this.f17853b;
        if (rtmpClient != null) {
            rtmpClient.m8688b();
            this.f17853b = null;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        return this.f17854c;
    }
}
