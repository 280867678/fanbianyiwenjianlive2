package p477jc.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.support.annotation.AbstractC0208af;
import java.io.IOException;
import p477jc.glide.load.Options;
import p477jc.glide.load.ResourceDecoder;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPool;
import p477jc.glide.util.Preconditions;

/* renamed from: jc.glide.load.resource.bitmap.BitmapDrawableDecoder */
/* loaded from: classes.dex */
public class BitmapDrawableDecoder<DataType> implements ResourceDecoder<DataType, BitmapDrawable> {
    private final ResourceDecoder<DataType, Bitmap> decoder;
    private final Resources resources;

    public BitmapDrawableDecoder(Context context, ResourceDecoder<DataType, Bitmap> resourceDecoder) {
        this(context.getResources(), resourceDecoder);
    }

    @Deprecated
    public BitmapDrawableDecoder(Resources resources, BitmapPool bitmapPool, ResourceDecoder<DataType, Bitmap> resourceDecoder) {
        this(resources, resourceDecoder);
    }

    public BitmapDrawableDecoder(@AbstractC0208af Resources resources, @AbstractC0208af ResourceDecoder<DataType, Bitmap> resourceDecoder) {
        this.resources = (Resources) Preconditions.checkNotNull(resources);
        this.decoder = (ResourceDecoder) Preconditions.checkNotNull(resourceDecoder);
    }

    @Override // p477jc.glide.load.ResourceDecoder
    public boolean handles(@AbstractC0208af DataType datatype, @AbstractC0208af Options options) throws IOException {
        return this.decoder.handles(datatype, options);
    }

    @Override // p477jc.glide.load.ResourceDecoder
    public Resource<BitmapDrawable> decode(@AbstractC0208af DataType datatype, int i, int i2, @AbstractC0208af Options options) throws IOException {
        return LazyBitmapDrawableResource.obtain(this.resources, this.decoder.decode(datatype, i, i2, options));
    }
}
