package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: ByteArrayDataSink.java */
/* loaded from: classes.dex */
public final class d implements g {

    /* renamed from: a  reason: collision with root package name */
    private ByteArrayOutputStream f5562a;

    @Override // com.google.android.exoplayer2.upstream.g
    public void a(DataSpec dataSpec) throws IOException {
        long j = dataSpec.e;
        if (j == -1) {
            this.f5562a = new ByteArrayOutputStream();
            return;
        }
        a.a(j <= 2147483647L);
        this.f5562a = new ByteArrayOutputStream((int) dataSpec.e);
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public void close() throws IOException {
        this.f5562a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f5562a.write(bArr, i, i2);
    }

    public byte[] a() {
        ByteArrayOutputStream byteArrayOutputStream = this.f5562a;
        if (byteArrayOutputStream == null) {
            return null;
        }
        return byteArrayOutputStream.toByteArray();
    }
}
