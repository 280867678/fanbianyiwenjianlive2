package com;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;

/* compiled from: ۖۖۖۢۢۢۖۢۢۢۖۢۖۢۖۢۢۖۖۖۖۖۖۖۢۖۖۢۖۢ */
/* renamed from: com.nV */
/* loaded from: classes6.dex */
public class C8535nV extends MediaDataSource {

    /* renamed from: a */
    public final /* synthetic */ ByteBuffer f27542a;

    public C8535nV(C8550nk nkVar, ByteBuffer byteBuffer) {
        this.f27542a = byteBuffer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        return this.f27542a.limit();
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) {
        if (j >= this.f27542a.limit()) {
            return -1;
        }
        this.f27542a.position((int) j);
        int min = Math.min(i2, this.f27542a.remaining());
        this.f27542a.get(bArr, i, min);
        return min;
    }
}
