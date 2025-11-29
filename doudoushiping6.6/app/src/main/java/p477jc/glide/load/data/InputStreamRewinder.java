package p477jc.glide.load.data;

import android.support.annotation.AbstractC0208af;
import java.io.IOException;
import java.io.InputStream;
import p477jc.glide.load.data.DataRewinder;
import p477jc.glide.load.engine.bitmap_recycle.ArrayPool;
import p477jc.glide.load.resource.bitmap.RecyclableBufferedInputStream;

/* renamed from: jc.glide.load.data.InputStreamRewinder */
/* loaded from: classes.dex */
public final class InputStreamRewinder implements DataRewinder<InputStream> {
    private static final int MARK_LIMIT = 5242880;
    private final RecyclableBufferedInputStream bufferedStream;

    InputStreamRewinder(InputStream inputStream, ArrayPool arrayPool) {
        this.bufferedStream = new RecyclableBufferedInputStream(inputStream, arrayPool);
        this.bufferedStream.mark(5242880);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // p477jc.glide.load.data.DataRewinder
    @AbstractC0208af
    public InputStream rewindAndGet() throws IOException {
        this.bufferedStream.reset();
        return this.bufferedStream;
    }

    @Override // p477jc.glide.load.data.DataRewinder
    public void cleanup() {
        this.bufferedStream.release();
    }

    /* renamed from: jc.glide.load.data.InputStreamRewinder$Factory */
    /* loaded from: classes.dex */
    public static final class Factory implements DataRewinder.Factory<InputStream> {
        private final ArrayPool byteArrayPool;

        public Factory(ArrayPool arrayPool) {
            this.byteArrayPool = arrayPool;
        }

        @AbstractC0208af
        public DataRewinder<InputStream> build(InputStream inputStream) {
            return new InputStreamRewinder(inputStream, this.byteArrayPool);
        }

        @Override // p477jc.glide.load.data.DataRewinder.Factory
        @AbstractC0208af
        public Class<InputStream> getDataClass() {
            return InputStream.class;
        }
    }
}
