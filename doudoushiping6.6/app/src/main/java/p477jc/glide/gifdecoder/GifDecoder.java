package p477jc.glide.gifdecoder;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* renamed from: jc.glide.gifdecoder.GifDecoder */
/* loaded from: classes.dex */
public interface GifDecoder {
    public static final int STATUS_FORMAT_ERROR = 1;
    public static final int STATUS_OK = 0;
    public static final int STATUS_OPEN_ERROR = 2;
    public static final int STATUS_PARTIAL_DECODE = 3;
    public static final int TOTAL_ITERATION_COUNT_FOREVER = 0;

    /* renamed from: jc.glide.gifdecoder.GifDecoder$BitmapProvider */
    /* loaded from: classes.dex */
    public interface BitmapProvider {
        @AbstractC0208af
        Bitmap obtain(int i, int i2, @AbstractC0208af Bitmap.Config config);

        @AbstractC0208af
        byte[] obtainByteArray(int i);

        @AbstractC0208af
        int[] obtainIntArray(int i);

        void release(@AbstractC0208af Bitmap bitmap);

        void release(@AbstractC0208af byte[] bArr);

        void release(@AbstractC0208af int[] iArr);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: jc.glide.gifdecoder.GifDecoder$GifDecodeStatus */
    /* loaded from: classes3.dex */
    public @interface GifDecodeStatus {
    }

    void advance();

    void clear();

    int getByteSize();

    int getCurrentFrameIndex();

    @AbstractC0208af
    ByteBuffer getData();

    int getDelay(int i);

    int getFrameCount();

    int getHeight();

    @Deprecated
    int getLoopCount();

    int getNetscapeLoopCount();

    int getNextDelay();

    @AbstractC0209ag
    Bitmap getNextFrame();

    int getStatus();

    int getTotalIterationCount();

    int getWidth();

    int read(@AbstractC0209ag InputStream inputStream, int i);

    int read(@AbstractC0209ag byte[] bArr);

    void resetFrameIndex();

    void setData(@AbstractC0208af GifHeader gifHeader, @AbstractC0208af ByteBuffer byteBuffer);

    void setData(@AbstractC0208af GifHeader gifHeader, @AbstractC0208af ByteBuffer byteBuffer, int i);

    void setData(@AbstractC0208af GifHeader gifHeader, @AbstractC0208af byte[] bArr);

    void setDefaultBitmapConfig(@AbstractC0208af Bitmap.Config config);
}
