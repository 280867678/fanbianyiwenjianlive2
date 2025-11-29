package com.google.android.exoplayer2.upstream.p181a;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.a.b */
/* loaded from: classes.dex */
public final class AesCipherDataSource implements DataSource {

    /* renamed from: a */
    private final DataSource f18069a;

    /* renamed from: b */
    private final byte[] f18070b;

    /* renamed from: c */
    private AesFlushingCipher f18071c;

    public AesCipherDataSource(byte[] bArr, DataSource hVar) {
        this.f18069a = hVar;
        this.f18070b = bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo9037a(DataSpec dataSpec) throws IOException {
        long a = this.f18069a.mo9037a(dataSpec);
        this.f18071c = new AesFlushingCipher(2, this.f18070b, CryptoUtil.m20623a(dataSpec.f18007h), dataSpec.f18004e);
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public int mo9034a(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int a = this.f18069a.mo9034a(bArr, i, i2);
        if (a == -1) {
            return -1;
        }
        this.f18071c.m20626a(bArr, i, a);
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo9038a() throws IOException {
        this.f18071c = null;
        this.f18069a.mo9038a();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: b */
    public Uri mo9033b() {
        return this.f18069a.mo9033b();
    }
}
