package p477jc.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import p477jc.glide.gifdecoder.GifDecoder;
import p477jc.glide.load.Options;
import p477jc.glide.load.ResourceDecoder;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPool;
import p477jc.glide.load.resource.bitmap.BitmapResource;

/* renamed from: jc.glide.load.resource.gif.GifFrameResourceDecoder */
/* loaded from: classes.dex */
public final class GifFrameResourceDecoder implements ResourceDecoder<GifDecoder, Bitmap> {
    private final BitmapPool bitmapPool;

    public boolean handles(@AbstractC0208af GifDecoder gifDecoder, @AbstractC0208af Options options) {
        return true;
    }

    public GifFrameResourceDecoder(BitmapPool bitmapPool) {
        this.bitmapPool = bitmapPool;
    }

    public Resource<Bitmap> decode(@AbstractC0208af GifDecoder gifDecoder, int i, int i2, @AbstractC0208af Options options) {
        return BitmapResource.obtain(gifDecoder.getNextFrame(), this.bitmapPool);
    }
}
