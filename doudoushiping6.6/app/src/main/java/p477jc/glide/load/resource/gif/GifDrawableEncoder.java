package p477jc.glide.load.resource.gif;

import android.support.annotation.AbstractC0208af;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import p477jc.glide.load.EncodeStrategy;
import p477jc.glide.load.Options;
import p477jc.glide.load.ResourceEncoder;
import p477jc.glide.load.engine.Resource;
import p477jc.glide.util.ByteBufferUtil;

/* renamed from: jc.glide.load.resource.gif.GifDrawableEncoder */
/* loaded from: classes.dex */
public class GifDrawableEncoder implements ResourceEncoder<GifDrawable> {
    private static final String TAG = "GifEncoder";

    @Override // p477jc.glide.load.ResourceEncoder
    @AbstractC0208af
    public EncodeStrategy getEncodeStrategy(@AbstractC0208af Options options) {
        return EncodeStrategy.SOURCE;
    }

    public boolean encode(@AbstractC0208af Resource<GifDrawable> resource, @AbstractC0208af File file, @AbstractC0208af Options options) {
        try {
            ByteBufferUtil.toFile(resource.get().getBuffer(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable(TAG, 5)) {
                Log.w(TAG, "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
