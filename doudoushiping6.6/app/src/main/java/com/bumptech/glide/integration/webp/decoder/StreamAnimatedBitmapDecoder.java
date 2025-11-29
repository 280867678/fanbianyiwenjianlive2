package com.bumptech.glide.integration.webp.decoder;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class StreamAnimatedBitmapDecoder implements ResourceDecoder<InputStream, Bitmap> {
    private final AnimatedWebpBitmapDecoder bitmapDecoder;

    public StreamAnimatedBitmapDecoder(AnimatedWebpBitmapDecoder animatedWebpBitmapDecoder) {
        this.bitmapDecoder = animatedWebpBitmapDecoder;
    }

    public boolean handles(@AbstractC0208af InputStream inputStream, @AbstractC0208af Options options) throws IOException {
        return this.bitmapDecoder.handles(inputStream, options);
    }

    @AbstractC0209ag
    public Resource<Bitmap> decode(@AbstractC0208af InputStream inputStream, int i, int i2, @AbstractC0208af Options options) throws IOException {
        return this.bitmapDecoder.decode(inputStream, i, i2, options);
    }
}
