package com.facebook.imagepipeline.platform;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import androidx.core.util.Pools;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.internal.VisibleForTesting;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.streams.LimitedInputStream;
import com.facebook.common.streams.TailAppendingInputStream;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.memory.BitmapPool;
import java.io.InputStream;
import java.nio.ByteBuffer;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

@ThreadSafe
@TargetApi(21)
/* loaded from: classes6.dex */
public abstract class DefaultDecoder implements PlatformDecoder {
    private static final int DECODE_BUFFER_SIZE = 16384;
    private final BitmapPool mBitmapPool;
    @VisibleForTesting
    final Pools.SynchronizedPool<ByteBuffer> mDecodeBuffers;
    private static final Class<?> TAG = DefaultDecoder.class;
    private static final byte[] EOI_TAIL = {-1, -39};

    public abstract int getBitmapSize(int i, int i2, BitmapFactory.Options options);

    public DefaultDecoder(BitmapPool bitmapPool, int i, Pools.SynchronizedPool synchronizedPool) {
        this.mBitmapPool = bitmapPool;
        this.mDecodeBuffers = synchronizedPool;
        for (int i2 = 0; i2 < i; i2++) {
            this.mDecodeBuffers.release(ByteBuffer.allocate(16384));
        }
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    public CloseableReference<Bitmap> decodeFromEncodedImage(EncodedImage encodedImage, Bitmap.Config config, @Nullable Rect rect) {
        return decodeFromEncodedImageWithColorSpace(encodedImage, config, rect, false);
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    public CloseableReference<Bitmap> decodeJPEGFromEncodedImage(EncodedImage encodedImage, Bitmap.Config config, @Nullable Rect rect, int i) {
        return decodeJPEGFromEncodedImageWithColorSpace(encodedImage, config, rect, i, false);
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    public CloseableReference<Bitmap> decodeFromEncodedImageWithColorSpace(EncodedImage encodedImage, Bitmap.Config config, @Nullable Rect rect, boolean z) {
        BitmapFactory.Options decodeOptionsForStream = getDecodeOptionsForStream(encodedImage, config);
        boolean z2 = decodeOptionsForStream.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return decodeFromStream(encodedImage.getInputStream(), decodeOptionsForStream, rect, z);
        } catch (RuntimeException e) {
            if (z2) {
                return decodeFromEncodedImageWithColorSpace(encodedImage, Bitmap.Config.ARGB_8888, rect, z);
            }
            throw e;
        }
    }

    @Override // com.facebook.imagepipeline.platform.PlatformDecoder
    public CloseableReference<Bitmap> decodeJPEGFromEncodedImageWithColorSpace(EncodedImage encodedImage, Bitmap.Config config, @Nullable Rect rect, int i, boolean z) {
        boolean isCompleteAt = encodedImage.isCompleteAt(i);
        BitmapFactory.Options decodeOptionsForStream = getDecodeOptionsForStream(encodedImage, config);
        InputStream inputStream = encodedImage.getInputStream();
        Preconditions.checkNotNull(inputStream);
        if (encodedImage.getSize() > i) {
            inputStream = new LimitedInputStream(inputStream, i);
        }
        InputStream tailAppendingInputStream = !isCompleteAt ? new TailAppendingInputStream(inputStream, EOI_TAIL) : inputStream;
        boolean z2 = decodeOptionsForStream.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return decodeFromStream(tailAppendingInputStream, decodeOptionsForStream, rect, z);
        } catch (RuntimeException e) {
            if (z2) {
                return decodeJPEGFromEncodedImageWithColorSpace(encodedImage, Bitmap.Config.ARGB_8888, rect, i, z);
            }
            throw e;
        }
    }

    protected CloseableReference<Bitmap> decodeStaticImageFromStream(InputStream inputStream, BitmapFactory.Options options, @Nullable Rect rect) {
        return decodeFromStream(inputStream, options, rect, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007d A[Catch: all -> 0x00a4, RuntimeException -> 0x00a6, IllegalArgumentException -> 0x00ad, TryCatch #8 {IllegalArgumentException -> 0x00ad, RuntimeException -> 0x00a6, blocks: (B:14:0x0047, B:21:0x0060, B:27:0x0076, B:30:0x007d, B:31:0x0080, B:34:0x0084), top: B:61:0x0047, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0084 A[Catch: all -> 0x00a4, RuntimeException -> 0x00a6, IllegalArgumentException -> 0x00ad, TRY_LEAVE, TryCatch #8 {IllegalArgumentException -> 0x00ad, RuntimeException -> 0x00a6, blocks: (B:14:0x0047, B:21:0x0060, B:27:0x0076, B:30:0x007d, B:31:0x0080, B:34:0x0084), top: B:61:0x0047, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.facebook.common.references.CloseableReference<android.graphics.Bitmap> decodeFromStream(java.io.InputStream r8, android.graphics.BitmapFactory.Options r9, @javax.annotation.Nullable android.graphics.Rect r10, boolean r11) {
        /*
            r7 = this;
            com.facebook.common.internal.Preconditions.checkNotNull(r8)
            int r0 = r9.outWidth
            int r1 = r9.outHeight
            if (r10 == 0) goto L_0x0017
            int r0 = r10.width()
            int r1 = r9.inSampleSize
            int r0 = r0 / r1
            int r1 = r10.height()
            int r2 = r9.inSampleSize
            int r1 = r1 / r2
        L_0x0017:
            int r2 = r7.getBitmapSize(r0, r1, r9)
            com.facebook.imagepipeline.memory.BitmapPool r3 = r7.mBitmapPool
            java.lang.Object r2 = r3.get(r2)
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            if (r2 == 0) goto L_0x00d2
            r9.inBitmap = r2
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 26
            if (r3 < r4) goto L_0x0037
            if (r11 == 0) goto L_0x0037
            android.graphics.ColorSpace$Named r11 = android.graphics.ColorSpace.Named.SRGB
            android.graphics.ColorSpace r11 = android.graphics.ColorSpace.get(r11)
            r9.inPreferredColorSpace = r11
        L_0x0037:
            androidx.core.util.Pools$SynchronizedPool<java.nio.ByteBuffer> r11 = r7.mDecodeBuffers
            java.lang.Object r11 = r11.acquire()
            java.nio.ByteBuffer r11 = (java.nio.ByteBuffer) r11
            if (r11 != 0) goto L_0x0047
            r11 = 16384(0x4000, float:2.2959E-41)
            java.nio.ByteBuffer r11 = java.nio.ByteBuffer.allocate(r11)
        L_0x0047:
            byte[] r3 = r11.array()     // Catch: all -> 0x00a4, RuntimeException -> 0x00a6, IllegalArgumentException -> 0x00ad
            r9.inTempStorage = r3     // Catch: all -> 0x00a4, RuntimeException -> 0x00a6, IllegalArgumentException -> 0x00ad
            r3 = 0
            if (r10 == 0) goto L_0x0081
            r4 = 1
            android.graphics.Bitmap$Config r5 = r9.inPreferredConfig     // Catch: all -> 0x0064, IOException -> 0x0067
            r2.reconfigure(r0, r1, r5)     // Catch: all -> 0x0064, IOException -> 0x0067
            android.graphics.BitmapRegionDecoder r0 = android.graphics.BitmapRegionDecoder.newInstance(r8, r4)     // Catch: all -> 0x0064, IOException -> 0x0067
            android.graphics.Bitmap r10 = r0.decodeRegion(r10, r9)     // Catch: IOException -> 0x0068, all -> 0x007a
            if (r0 == 0) goto L_0x0082
            r0.recycle()     // Catch: all -> 0x00a4, RuntimeException -> 0x00a6, IllegalArgumentException -> 0x00ad
            goto L_0x0082
        L_0x0064:
            r9 = move-exception
            r0 = r3
            goto L_0x007b
        L_0x0067:
            r0 = r3
        L_0x0068:
            java.lang.Class<?> r1 = com.facebook.imagepipeline.platform.DefaultDecoder.TAG     // Catch: all -> 0x007a
            java.lang.String r5 = "Could not decode region %s, decoding full bitmap instead."
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: all -> 0x007a
            r6 = 0
            r4[r6] = r10     // Catch: all -> 0x007a
            com.facebook.common.logging.FLog.e(r1, r5, r4)     // Catch: all -> 0x007a
            if (r0 == 0) goto L_0x0081
            r0.recycle()     // Catch: all -> 0x00a4, RuntimeException -> 0x00a6, IllegalArgumentException -> 0x00ad
            goto L_0x0081
        L_0x007a:
            r9 = move-exception
        L_0x007b:
            if (r0 == 0) goto L_0x0080
            r0.recycle()     // Catch: all -> 0x00a4, RuntimeException -> 0x00a6, IllegalArgumentException -> 0x00ad
        L_0x0080:
            throw r9     // Catch: all -> 0x00a4, RuntimeException -> 0x00a6, IllegalArgumentException -> 0x00ad
        L_0x0081:
            r10 = r3
        L_0x0082:
            if (r10 != 0) goto L_0x0088
            android.graphics.Bitmap r10 = android.graphics.BitmapFactory.decodeStream(r8, r3, r9)     // Catch: all -> 0x00a4, RuntimeException -> 0x00a6, IllegalArgumentException -> 0x00ad
        L_0x0088:
            androidx.core.util.Pools$SynchronizedPool<java.nio.ByteBuffer> r8 = r7.mDecodeBuffers
            r8.release(r11)
            if (r2 != r10) goto L_0x0096
            com.facebook.imagepipeline.memory.BitmapPool r8 = r7.mBitmapPool
            com.facebook.common.references.CloseableReference r8 = com.facebook.common.references.CloseableReference.of(r10, r8)
            return r8
        L_0x0096:
            com.facebook.imagepipeline.memory.BitmapPool r8 = r7.mBitmapPool
            r8.release(r2)
            r10.recycle()
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
        L_0x00a4:
            r8 = move-exception
            goto L_0x00cc
        L_0x00a6:
            r8 = move-exception
            com.facebook.imagepipeline.memory.BitmapPool r9 = r7.mBitmapPool     // Catch: all -> 0x00a4
            r9.release(r2)     // Catch: all -> 0x00a4
            throw r8     // Catch: all -> 0x00a4
        L_0x00ad:
            r9 = move-exception
            com.facebook.imagepipeline.memory.BitmapPool r10 = r7.mBitmapPool     // Catch: all -> 0x00a4
            r10.release(r2)     // Catch: all -> 0x00a4
            r8.reset()     // Catch: all -> 0x00a4, IOException -> 0x00cb
            android.graphics.Bitmap r8 = android.graphics.BitmapFactory.decodeStream(r8)     // Catch: all -> 0x00a4, IOException -> 0x00cb
            if (r8 == 0) goto L_0x00ca
            com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser r10 = com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser.getInstance()     // Catch: all -> 0x00a4, IOException -> 0x00cb
            com.facebook.common.references.CloseableReference r8 = com.facebook.common.references.CloseableReference.of(r8, r10)     // Catch: all -> 0x00a4, IOException -> 0x00cb
            androidx.core.util.Pools$SynchronizedPool<java.nio.ByteBuffer> r9 = r7.mDecodeBuffers
            r9.release(r11)
            return r8
        L_0x00ca:
            throw r9     // Catch: all -> 0x00a4, IOException -> 0x00cb
        L_0x00cb:
            throw r9     // Catch: all -> 0x00a4
        L_0x00cc:
            androidx.core.util.Pools$SynchronizedPool<java.nio.ByteBuffer> r9 = r7.mDecodeBuffers
            r9.release(r11)
            throw r8
        L_0x00d2:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = "BitmapPool.get returned null"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.platform.DefaultDecoder.decodeFromStream(java.io.InputStream, android.graphics.BitmapFactory$Options, android.graphics.Rect, boolean):com.facebook.common.references.CloseableReference");
    }

    private static BitmapFactory.Options getDecodeOptionsForStream(EncodedImage encodedImage, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = encodedImage.getSampleSize();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(encodedImage.getInputStream(), null, options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            throw new IllegalArgumentException();
        }
        options.inJustDecodeBounds = false;
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inMutable = true;
        return options;
    }
}
