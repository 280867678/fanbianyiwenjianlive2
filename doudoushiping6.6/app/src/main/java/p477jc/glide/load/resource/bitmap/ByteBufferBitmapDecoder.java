package p477jc.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import java.io.IOException;
import java.nio.ByteBuffer;
import p477jc.glide.load.Options;
import p477jc.glide.load.ResourceDecoder;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.util.ByteBufferUtil;

/* renamed from: jc.glide.load.resource.bitmap.ByteBufferBitmapDecoder */
/* loaded from: classes.dex */
public class ByteBufferBitmapDecoder implements ResourceDecoder<ByteBuffer, Bitmap> {
    private final Downsampler downsampler;

    public ByteBufferBitmapDecoder(Downsampler downsampler) {
        this.downsampler = downsampler;
    }

    public boolean handles(@AbstractC0208af ByteBuffer byteBuffer, @AbstractC0208af Options options) {
        return this.downsampler.handles(byteBuffer);
    }

    public Resource<Bitmap> decode(@AbstractC0208af ByteBuffer byteBuffer, int i, int i2, @AbstractC0208af Options options) throws IOException {
        return this.downsampler.decode(ByteBufferUtil.toStream(byteBuffer), i, i2, options);
    }
}
