package p477jc.glide.load.resource.transcode;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.load.Options;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPool;
import p477jc.glide.load.resource.bitmap.BitmapResource;
import p477jc.glide.load.resource.gif.GifDrawable;

/* renamed from: jc.glide.load.resource.transcode.DrawableBytesTranscoder */
/* loaded from: classes.dex */
public final class DrawableBytesTranscoder implements ResourceTranscoder<Drawable, byte[]> {
    private final ResourceTranscoder<Bitmap, byte[]> bitmapBytesTranscoder;
    private final BitmapPool bitmapPool;
    private final ResourceTranscoder<GifDrawable, byte[]> gifDrawableBytesTranscoder;

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC0208af
    private static Resource<GifDrawable> toGifDrawableResource(@AbstractC0208af Resource<Drawable> resource) {
        return resource;
    }

    public DrawableBytesTranscoder(@AbstractC0208af BitmapPool bitmapPool, @AbstractC0208af ResourceTranscoder<Bitmap, byte[]> resourceTranscoder, @AbstractC0208af ResourceTranscoder<GifDrawable, byte[]> resourceTranscoder2) {
        this.bitmapPool = bitmapPool;
        this.bitmapBytesTranscoder = resourceTranscoder;
        this.gifDrawableBytesTranscoder = resourceTranscoder2;
    }

    @Override // p477jc.glide.load.resource.transcode.ResourceTranscoder
    @AbstractC0209ag
    public Resource<byte[]> transcode(@AbstractC0208af Resource<Drawable> resource, @AbstractC0208af Options options) {
        Drawable drawable = resource.get();
        if (drawable instanceof BitmapDrawable) {
            return this.bitmapBytesTranscoder.transcode(BitmapResource.obtain(((BitmapDrawable) drawable).getBitmap(), this.bitmapPool), options);
        }
        if (drawable instanceof GifDrawable) {
            return this.gifDrawableBytesTranscoder.transcode(toGifDrawableResource(resource), options);
        }
        return null;
    }
}
