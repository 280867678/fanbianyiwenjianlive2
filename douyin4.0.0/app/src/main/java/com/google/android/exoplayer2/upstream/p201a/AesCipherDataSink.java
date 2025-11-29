package com.google.android.exoplayer2.upstream.p201a;

import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.a.a */
/* loaded from: classes.dex */
public final class AesCipherDataSink implements DataSink {

    /* renamed from: a */
    private final DataSink f20091a;

    /* renamed from: b */
    private final byte[] f20092b;

    /* renamed from: c */
    private final byte[] f20093c;

    /* renamed from: d */
    private AesFlushingCipher f20094d;

    public AesCipherDataSink(byte[] bArr, DataSink gVar) {
        this(bArr, gVar, null);
    }

    public AesCipherDataSink(byte[] bArr, DataSink gVar, byte[] bArr2) {
        this.f20091a = gVar;
        this.f20092b = bArr;
        this.f20093c = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo23065a(DataSpec dataSpec) throws IOException {
        this.f20091a.mo23065a(dataSpec);
        this.f20094d = new AesFlushingCipher(1, this.f20092b, CryptoUtil.m23208a(dataSpec.f20033h), dataSpec.f20030e);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo23064a(byte[] bArr, int i, int i2) throws IOException {
        if (this.f20093c == null) {
            this.f20094d.m23211a(bArr, i, i2);
            this.f20091a.mo23064a(bArr, i, i2);
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            int min = Math.min(i2 - i3, this.f20093c.length);
            this.f20094d.m23210a(bArr, i + i3, min, this.f20093c, 0);
            this.f20091a.mo23064a(this.f20093c, 0, min);
            i3 += min;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo23066a() throws IOException {
        this.f20094d = null;
        this.f20091a.mo23066a();
    }
}
