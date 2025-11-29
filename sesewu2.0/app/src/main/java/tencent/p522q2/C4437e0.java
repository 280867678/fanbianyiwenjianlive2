package tencent.p522q2;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;
import tencent.p522q2.VideoDecoder;

/* compiled from: VideoDecoder.java */
/* renamed from: tencent.q2.e0 */
/* loaded from: classes.dex */
public class C4437e0 extends MediaDataSource {

    /* renamed from: a */
    public final /* synthetic */ ByteBuffer f17582a;

    public C4437e0(VideoDecoder.C4432d dVar, ByteBuffer byteBuffer) {
        this.f17582a = byteBuffer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        return this.f17582a.limit();
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) {
        if (j >= this.f17582a.limit()) {
            return -1;
        }
        this.f17582a.position((int) j);
        int min = Math.min(i2, this.f17582a.remaining());
        this.f17582a.get(bArr, i, min);
        return min;
    }
}
