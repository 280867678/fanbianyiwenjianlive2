package p477jc.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.support.annotation.AbstractC0208af;
import java.io.File;
import p477jc.glide.load.EncodeStrategy;
import p477jc.glide.load.Options;
import p477jc.glide.load.ResourceEncoder;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPool;

/* renamed from: jc.glide.load.resource.bitmap.BitmapDrawableEncoder */
/* loaded from: classes.dex */
public class BitmapDrawableEncoder implements ResourceEncoder<BitmapDrawable> {
    private final BitmapPool bitmapPool;
    private final ResourceEncoder<Bitmap> encoder;

    public BitmapDrawableEncoder(BitmapPool bitmapPool, ResourceEncoder<Bitmap> resourceEncoder) {
        this.bitmapPool = bitmapPool;
        this.encoder = resourceEncoder;
    }

    public boolean encode(@AbstractC0208af Resource<BitmapDrawable> resource, @AbstractC0208af File file, @AbstractC0208af Options options) {
        return this.encoder.encode(new BitmapResource(resource.get().getBitmap(), this.bitmapPool), file, options);
    }

    @Override // p477jc.glide.load.ResourceEncoder
    @AbstractC0208af
    public EncodeStrategy getEncodeStrategy(@AbstractC0208af Options options) {
        return this.encoder.getEncodeStrategy(options);
    }
}
