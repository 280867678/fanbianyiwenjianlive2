package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder.OnHeaderDecodedListener;
import android.graphics.ImageDecoder.Source;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPoolAdapter;
import com.bumptech.glide.load.resource.ImageDecoderResourceDecoder;
import java.io.IOException;

@RequiresApi(api = 28)
public final class BitmapImageDecoderResourceDecoder extends ImageDecoderResourceDecoder<Bitmap> {
    private static final String TAG = "BitmapImageDecoder";
    private final BitmapPool bitmapPool = new BitmapPoolAdapter();

    protected Resource<Bitmap> decode(Source source, int i, int i2, OnHeaderDecodedListener onHeaderDecodedListener) throws IOException {
        source = ImageDecoder.decodeBitmap(source, onHeaderDecodedListener);
        onHeaderDecodedListener = TAG;
        if (Log.isLoggable(onHeaderDecodedListener, 2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Decoded [");
            stringBuilder.append(source.getWidth());
            String str = "x";
            stringBuilder.append(str);
            stringBuilder.append(source.getHeight());
            stringBuilder.append("] for [");
            stringBuilder.append(i);
            stringBuilder.append(str);
            stringBuilder.append(i2);
            stringBuilder.append("]");
            Log.v(onHeaderDecodedListener, stringBuilder.toString());
        }
        return new BitmapResource(source, this.bitmapPool);
    }
}
