package com.bumptech.glide.integration.webp.decoder;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class ByteBufferAnimatedBitmapDecoder implements ResourceDecoder<ByteBuffer, Bitmap> {
    private final AnimatedWebpBitmapDecoder bitmapDecoder;

    public ByteBufferAnimatedBitmapDecoder(AnimatedWebpBitmapDecoder animatedWebpBitmapDecoder) {
        this.bitmapDecoder = animatedWebpBitmapDecoder;
    }

    public boolean handles(@AbstractC0208af ByteBuffer byteBuffer, @AbstractC0208af Options options) throws IOException {
        return this.bitmapDecoder.handles(byteBuffer, options);
    }

    @AbstractC0209ag
    public Resource<Bitmap> decode(@AbstractC0208af ByteBuffer byteBuffer, int i, int i2, @AbstractC0208af Options options) throws IOException {
        return this.bitmapDecoder.decode(byteBuffer, i, i2, options);
    }
}
