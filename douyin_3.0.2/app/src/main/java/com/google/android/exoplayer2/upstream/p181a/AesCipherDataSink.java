package com.google.android.exoplayer2.upstream.p181a;

import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.a.a */
/* loaded from: classes.dex */
public final class AesCipherDataSink implements DataSink {

    /* renamed from: a */
    private final DataSink f18065a;

    /* renamed from: b */
    private final byte[] f18066b;

    /* renamed from: c */
    private final byte[] f18067c;

    /* renamed from: d */
    private AesFlushingCipher f18068d;

    public AesCipherDataSink(byte[] bArr, DataSink gVar) {
        this(bArr, gVar, null);
    }

    public AesCipherDataSink(byte[] bArr, DataSink gVar, byte[] bArr2) {
        this.f18065a = gVar;
        this.f18066b = bArr;
        this.f18067c = bArr2;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo20480a(DataSpec dataSpec) throws IOException {
        this.f18065a.mo20480a(dataSpec);
        this.f18068d = new AesFlushingCipher(1, this.f18066b, CryptoUtil.m20623a(dataSpec.f18007h), dataSpec.f18004e);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo20479a(byte[] bArr, int i, int i2) throws IOException {
        if (this.f18067c == null) {
            this.f18068d.m20626a(bArr, i, i2);
            this.f18065a.mo20479a(bArr, i, i2);
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            int min = Math.min(i2 - i3, this.f18067c.length);
            this.f18068d.m20625a(bArr, i + i3, min, this.f18067c, 0);
            this.f18065a.mo20479a(this.f18067c, 0, min);
            i3 += min;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo20481a() throws IOException {
        this.f18068d = null;
        this.f18065a.mo20481a();
    }
}
