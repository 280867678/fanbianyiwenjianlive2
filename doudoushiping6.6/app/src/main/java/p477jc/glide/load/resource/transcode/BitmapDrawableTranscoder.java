package p477jc.glide.load.resource.transcode;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import p477jc.glide.load.Options;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPool;
import p477jc.glide.load.resource.bitmap.LazyBitmapDrawableResource;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.load.resource.transcode.BitmapDrawableTranscoder */
/* loaded from: classes.dex */
public class BitmapDrawableTranscoder implements ResourceTranscoder<Bitmap, BitmapDrawable> {
    private final Resources resources;

    public BitmapDrawableTranscoder(@AbstractC0208af Context context) {
        this(context.getResources());
    }

    @Deprecated
    public BitmapDrawableTranscoder(@AbstractC0208af Resources resources, BitmapPool bitmapPool) {
        this(resources);
    }

    public BitmapDrawableTranscoder(@AbstractC0208af Resources resources) {
        this.resources = (Resources) Preconditions.checkNotNull(resources);
    }

    @Override // p477jc.glide.load.resource.transcode.ResourceTranscoder
    @AbstractC0209ag
    public Resource<BitmapDrawable> transcode(@AbstractC0208af Resource<Bitmap> resource, @AbstractC0208af Options options) {
        return LazyBitmapDrawableResource.obtain(this.resources, resource);
    }
}
