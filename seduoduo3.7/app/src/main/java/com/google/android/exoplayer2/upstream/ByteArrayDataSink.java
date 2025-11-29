package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ByteArrayDataSink implements DataSink {

    /* renamed from: a */
    public ByteArrayOutputStream f19089a;

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo25725a(DataSpec dataSpec) {
        long j = dataSpec.f19113h;
        if (j == -1) {
            this.f19089a = new ByteArrayOutputStream();
            return;
        }
        Assertions.m25714a(j <= 2147483647L);
        this.f19089a = new ByteArrayOutputStream((int) dataSpec.f19113h);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void close() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = this.f19089a;
        Util.m25335a(byteArrayOutputStream);
        byteArrayOutputStream.close();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void write(byte[] bArr, int i, int i2) {
        ByteArrayOutputStream byteArrayOutputStream = this.f19089a;
        Util.m25335a(byteArrayOutputStream);
        byteArrayOutputStream.write(bArr, i, i2);
    }
}
