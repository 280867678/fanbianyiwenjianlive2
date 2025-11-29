package com.google.android.exoplayer2.upstream.crypto;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

/* loaded from: classes.dex */
public final class AesCipherDataSink implements DataSink {

    /* renamed from: a */
    public final DataSink f19420a;

    /* renamed from: b */
    public final byte[] f19421b;
    @Nullable

    /* renamed from: c */
    public final byte[] f19422c;
    @Nullable

    /* renamed from: d */
    public AesFlushingCipher f19423d;

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo25725a(DataSpec dataSpec) throws IOException {
        this.f19420a.mo25725a(dataSpec);
        long a = CryptoUtil.m25719a(dataSpec.f19114i);
        this.f19423d = new AesFlushingCipher(1, this.f19421b, a, dataSpec.f19112g + dataSpec.f19107b);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void close() throws IOException {
        this.f19423d = null;
        this.f19420a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (this.f19422c == null) {
            AesFlushingCipher aesFlushingCipher = this.f19423d;
            Util.m25335a(aesFlushingCipher);
            aesFlushingCipher.m25722a(bArr, i, i2);
            this.f19420a.write(bArr, i, i2);
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            int min = Math.min(i2 - i3, this.f19422c.length);
            AesFlushingCipher aesFlushingCipher2 = this.f19423d;
            Util.m25335a(aesFlushingCipher2);
            aesFlushingCipher2.m25720b(bArr, i + i3, min, this.f19422c, 0);
            this.f19420a.write(this.f19422c, 0, min);
            i3 += min;
        }
    }
}
