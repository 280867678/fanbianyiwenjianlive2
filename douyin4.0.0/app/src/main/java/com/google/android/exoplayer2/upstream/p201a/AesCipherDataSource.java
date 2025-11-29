package com.google.android.exoplayer2.upstream.p201a;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.a.b */
/* loaded from: classes.dex */
public final class AesCipherDataSource implements DataSource {

    /* renamed from: a */
    private final DataSource f20095a;

    /* renamed from: b */
    private final byte[] f20096b;

    /* renamed from: c */
    private AesFlushingCipher f20097c;

    public AesCipherDataSource(byte[] bArr, DataSource hVar) {
        this.f20095a = hVar;
        this.f20096b = bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo11334a(DataSpec dataSpec) throws IOException {
        long a = this.f20095a.mo11334a(dataSpec);
        this.f20097c = new AesFlushingCipher(2, this.f20096b, CryptoUtil.m23208a(dataSpec.f20033h), dataSpec.f20030e);
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo11331a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int a = this.f20095a.mo11331a(bArr, i, i2);
        if (a == -1) {
            return -1;
        }
        this.f20097c.m23211a(bArr, i, a);
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo11335a() throws IOException {
        this.f20097c = null;
        this.f20095a.mo11335a();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo11330b() {
        return this.f20095a.mo11330b();
    }
}
