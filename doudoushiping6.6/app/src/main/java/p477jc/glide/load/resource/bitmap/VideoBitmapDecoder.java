package p477jc.glide.load.resource.bitmap;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import p477jc.glide.Glide;
import p477jc.glide.load.engine.bitmap_recycle.BitmapPool;
import p477jc.glide.load.resource.bitmap.VideoDecoder;

@Deprecated
/* renamed from: jc.glide.load.resource.bitmap.VideoBitmapDecoder */
/* loaded from: classes.dex */
public class VideoBitmapDecoder extends VideoDecoder<ParcelFileDescriptor> {
    public VideoBitmapDecoder(Context context) {
        this(Glide.get(context).getBitmapPool());
    }

    public VideoBitmapDecoder(BitmapPool bitmapPool) {
        super(bitmapPool, new VideoDecoder.ParcelFileDescriptorInitializer());
    }
}
