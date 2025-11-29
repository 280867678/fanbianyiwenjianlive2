package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.Assertions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.d */
/* loaded from: classes.dex */
public final class ByteArrayDataSink implements DataSink {

    /* renamed from: a */
    private ByteArrayOutputStream f20220a;

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo23065a(DataSpec dataSpec) throws IOException {
        if (dataSpec.f20032g == -1) {
            this.f20220a = new ByteArrayOutputStream();
            return;
        }
        Assertions.m22987a(dataSpec.f20032g <= 2147483647L);
        this.f20220a = new ByteArrayOutputStream((int) dataSpec.f20032g);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo23066a() throws IOException {
        this.f20220a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo23064a(byte[] bArr, int i, int i2) throws IOException {
        this.f20220a.write(bArr, i, i2);
    }

    /* renamed from: b */
    public byte[] m23067b() {
        ByteArrayOutputStream byteArrayOutputStream = this.f20220a;
        if (byteArrayOutputStream == null) {
            return null;
        }
        return byteArrayOutputStream.toByteArray();
    }
}
