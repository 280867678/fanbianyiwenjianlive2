package com.bumptech.glide.integration.webp.decoder;

import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.File;

public class WebpDrawableEncoder implements ResourceEncoder<WebpDrawable> {
    private static final String TAG = "WebpEncoder";

    public EncodeStrategy getEncodeStrategy(Options options) {
        return EncodeStrategy.SOURCE;
    }

    public boolean encode(Resource<WebpDrawable> resource, File file, Options options) {
        try {
            ByteBufferUtil.toFile(((WebpDrawable) resource.get()).getBuffer(), file);
            return true;
        } catch (Resource<WebpDrawable> resource2) {
            options = TAG;
            if (Log.isLoggable(options, 5) != null) {
                Log.w(options, "Failed to encode WebP drawable data", resource2);
            }
            return null;
        }
    }
}
