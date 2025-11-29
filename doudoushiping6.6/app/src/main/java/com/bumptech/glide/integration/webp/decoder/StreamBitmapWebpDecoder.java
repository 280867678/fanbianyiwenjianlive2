package com.bumptech.glide.integration.webp.decoder;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public class StreamBitmapWebpDecoder implements ResourceDecoder<InputStream, Bitmap> {
    private final ArrayPool byteArrayPool;
    private final WebpDownsampler downsampler;

    public StreamBitmapWebpDecoder(WebpDownsampler webpDownsampler, ArrayPool arrayPool) {
        this.downsampler = webpDownsampler;
        this.byteArrayPool = arrayPool;
    }

    public boolean handles(@AbstractC0208af InputStream inputStream, @AbstractC0208af Options options) throws IOException {
        return this.downsampler.handles(inputStream, options);
    }

    public Resource<Bitmap> decode(@AbstractC0208af InputStream inputStream, int i, int i2, @AbstractC0208af Options options) throws IOException {
        return this.downsampler.decode(inputStream, i, i2, options);
    }
}
