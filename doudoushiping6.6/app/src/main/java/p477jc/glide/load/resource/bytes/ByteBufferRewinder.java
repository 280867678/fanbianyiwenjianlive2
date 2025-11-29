package p477jc.glide.load.resource.bytes;

import android.support.annotation.AbstractC0208af;
import java.nio.ByteBuffer;
import p477jc.glide.load.data.DataRewinder;

/* renamed from: jc.glide.load.resource.bytes.ByteBufferRewinder */
/* loaded from: classes.dex */
public class ByteBufferRewinder implements DataRewinder<ByteBuffer> {
    private final ByteBuffer buffer;

    @Override // p477jc.glide.load.data.DataRewinder
    public void cleanup() {
    }

    public ByteBufferRewinder(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
    }

    @Override // p477jc.glide.load.data.DataRewinder
    @AbstractC0208af
    public ByteBuffer rewindAndGet() {
        this.buffer.position(0);
        return this.buffer;
    }

    /* renamed from: jc.glide.load.resource.bytes.ByteBufferRewinder$Factory */
    /* loaded from: classes.dex */
    public static class Factory implements DataRewinder.Factory<ByteBuffer> {
        @AbstractC0208af
        public DataRewinder<ByteBuffer> build(ByteBuffer byteBuffer) {
            return new ByteBufferRewinder(byteBuffer);
        }

        @Override // p477jc.glide.load.data.DataRewinder.Factory
        @AbstractC0208af
        public Class<ByteBuffer> getDataClass() {
            return ByteBuffer.class;
        }
    }
}
