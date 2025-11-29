package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.Assertions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.d */
/* loaded from: classes.dex */
public final class ByteArrayDataSink implements DataSink {

    /* renamed from: a */
    private ByteArrayOutputStream f18194a;

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo20480a(DataSpec dataSpec) throws IOException {
        if (dataSpec.f18006g == -1) {
            this.f18194a = new ByteArrayOutputStream();
            return;
        }
        Assertions.m20402a(dataSpec.f18006g <= 2147483647L);
        this.f18194a = new ByteArrayOutputStream((int) dataSpec.f18006g);
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo20481a() throws IOException {
        this.f18194a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* renamed from: a */
    public void mo20479a(byte[] bArr, int i, int i2) throws IOException {
        this.f18194a.write(bArr, i, i2);
    }

    /* renamed from: b */
    public byte[] m20482b() {
        ByteArrayOutputStream byteArrayOutputStream = this.f18194a;
        if (byteArrayOutputStream == null) {
            return null;
        }
        return byteArrayOutputStream.toByteArray();
    }
}
