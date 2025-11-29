package p477jc.glide.load;

import android.support.annotation.AbstractC0208af;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p477jc.glide.load.engine.bitmap_recycle.ArrayPool;

/* renamed from: jc.glide.load.ImageHeaderParser */
/* loaded from: classes.dex */
public interface ImageHeaderParser {
    public static final int UNKNOWN_ORIENTATION = -1;

    int getOrientation(@AbstractC0208af InputStream inputStream, @AbstractC0208af ArrayPool arrayPool) throws IOException;

    int getOrientation(@AbstractC0208af ByteBuffer byteBuffer, @AbstractC0208af ArrayPool arrayPool) throws IOException;

    @AbstractC0208af
    ImageType getType(@AbstractC0208af InputStream inputStream) throws IOException;

    @AbstractC0208af
    ImageType getType(@AbstractC0208af ByteBuffer byteBuffer) throws IOException;

    /* renamed from: jc.glide.load.ImageHeaderParser$ImageType */
    /* loaded from: classes.dex */
    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        UNKNOWN(false);
        
        private final boolean hasAlpha;

        ImageType(boolean z) {
            this.hasAlpha = z;
        }

        public boolean hasAlpha() {
            return this.hasAlpha;
        }
    }
}
