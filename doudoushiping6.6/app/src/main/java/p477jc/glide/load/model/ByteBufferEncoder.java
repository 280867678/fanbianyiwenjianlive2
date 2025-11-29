package p477jc.glide.load.model;

import android.support.annotation.AbstractC0208af;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p477jc.glide.load.Encoder;
import p477jc.glide.load.Options;
import p477jc.glide.util.ByteBufferUtil;

/* renamed from: jc.glide.load.model.ByteBufferEncoder */
/* loaded from: classes.dex */
public class ByteBufferEncoder implements Encoder<ByteBuffer> {
    private static final String TAG = "ByteBufferEncoder";

    public boolean encode(@AbstractC0208af ByteBuffer byteBuffer, @AbstractC0208af File file, @AbstractC0208af Options options) {
        try {
            ByteBufferUtil.toFile(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable(TAG, 3)) {
                Log.d(TAG, "Failed to write data", e);
            }
            return false;
        }
    }
}
