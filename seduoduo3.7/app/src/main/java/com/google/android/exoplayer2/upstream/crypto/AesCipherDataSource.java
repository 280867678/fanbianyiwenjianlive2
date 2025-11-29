package com.google.android.exoplayer2.upstream.crypto;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class AesCipherDataSource implements DataSource {

    /* renamed from: a */
    public final DataSource f19424a;

    /* renamed from: b */
    public final byte[] f19425b;
    @Nullable

    /* renamed from: c */
    public AesFlushingCipher f19426c;

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public void mo25724a(TransferListener transferListener) {
        Assertions.m25717a(transferListener);
        this.f19424a.mo25724a(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
        this.f19426c = null;
        this.f19424a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    @Nullable
    public Uri getUri() {
        return this.f19424a.getUri();
    }

    @Override // com.google.android.exoplayer2.upstream.DataReader
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int read = this.f19424a.read(bArr, i, i2);
        if (read == -1) {
            return -1;
        }
        AesFlushingCipher aesFlushingCipher = this.f19426c;
        Util.m25335a(aesFlushingCipher);
        aesFlushingCipher.m25722a(bArr, i, read);
        return read;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public long mo12514a(DataSpec dataSpec) throws IOException {
        long a = this.f19424a.mo12514a(dataSpec);
        long a2 = CryptoUtil.m25719a(dataSpec.f19114i);
        this.f19426c = new AesFlushingCipher(2, this.f19425b, a2, dataSpec.f19112g + dataSpec.f19107b);
        return a;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    /* renamed from: a */
    public Map<String, List<String>> mo12515a() {
        return this.f19424a.mo12515a();
    }
}
