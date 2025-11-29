package com.facebook.imagepipeline.producers;

import com.facebook.cache.common.CacheKey;
import com.facebook.common.logging.FLog;
import com.facebook.common.memory.ByteArrayPool;
import com.facebook.common.memory.PooledByteBufferFactory;
import com.facebook.common.memory.PooledByteBufferOutputStream;
import com.facebook.common.references.CloseableReference;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.image.EncodedImage;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.annotation.Nullable;

class PartialDiskCacheProducer$PartialDiskCacheConsumer extends DelegatingConsumer<EncodedImage, EncodedImage> {
    private static final int READ_SIZE = 16384;
    private final ByteArrayPool mByteArrayPool;
    private final BufferedDiskCache mDefaultBufferedDiskCache;
    @Nullable
    private final EncodedImage mPartialEncodedImageFromCache;
    private final CacheKey mPartialImageCacheKey;
    private final PooledByteBufferFactory mPooledByteBufferFactory;

    private PartialDiskCacheProducer$PartialDiskCacheConsumer(Consumer<EncodedImage> consumer, BufferedDiskCache bufferedDiskCache, CacheKey cacheKey, PooledByteBufferFactory pooledByteBufferFactory, ByteArrayPool byteArrayPool, @Nullable EncodedImage encodedImage) {
        super(consumer);
        this.mDefaultBufferedDiskCache = bufferedDiskCache;
        this.mPartialImageCacheKey = cacheKey;
        this.mPooledByteBufferFactory = pooledByteBufferFactory;
        this.mByteArrayPool = byteArrayPool;
        this.mPartialEncodedImageFromCache = encodedImage;
    }

    public void onNewResultImpl(EncodedImage encodedImage, int i) {
        if (!BaseConsumer.isNotLast(i)) {
            if (this.mPartialEncodedImageFromCache != null && encodedImage.getBytesRange() != null) {
                try {
                    sendFinalResultToConsumer(merge(this.mPartialEncodedImageFromCache, encodedImage));
                } catch (int i2) {
                    FLog.e(PartialDiskCacheProducer.PRODUCER_NAME, "Error while merging image data", i2);
                    getConsumer().onFailure(i2);
                } catch (Throwable th) {
                    encodedImage.close();
                    this.mPartialEncodedImageFromCache.close();
                }
                encodedImage.close();
                this.mPartialEncodedImageFromCache.close();
                this.mDefaultBufferedDiskCache.remove(this.mPartialImageCacheKey);
            } else if (BaseConsumer.statusHasFlag(i2, 8) && BaseConsumer.isLast(i2) && encodedImage.getImageFormat() != ImageFormat.UNKNOWN) {
                this.mDefaultBufferedDiskCache.put(this.mPartialImageCacheKey, encodedImage);
                getConsumer().onNewResult(encodedImage, i2);
            } else {
                getConsumer().onNewResult(encodedImage, i2);
            }
        }
    }

    private PooledByteBufferOutputStream merge(EncodedImage encodedImage, EncodedImage encodedImage2) throws IOException {
        OutputStream newOutputStream = this.mPooledByteBufferFactory.newOutputStream(encodedImage2.getSize() + encodedImage2.getBytesRange().from);
        copy(encodedImage.getInputStream(), newOutputStream, encodedImage2.getBytesRange().from);
        copy(encodedImage2.getInputStream(), newOutputStream, encodedImage2.getSize());
        return newOutputStream;
    }

    private void copy(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = (byte[]) this.mByteArrayPool.get(16384);
        int i2 = i;
        while (i2 > 0) {
            try {
                int read = inputStream.read(bArr, 0, Math.min(16384, i2));
                if (read < 0) {
                    break;
                } else if (read > 0) {
                    outputStream.write(bArr, 0, read);
                    i2 -= read;
                }
            } catch (Throwable th) {
                this.mByteArrayPool.release(bArr);
            }
        }
        this.mByteArrayPool.release(bArr);
        if (i2 > 0) {
            throw new IOException(String.format(null, "Failed to read %d bytes - finished %d short", new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}));
        }
    }

    private void sendFinalResultToConsumer(PooledByteBufferOutputStream pooledByteBufferOutputStream) {
        EncodedImage encodedImage;
        Throwable th;
        pooledByteBufferOutputStream = CloseableReference.of(pooledByteBufferOutputStream.toByteBuffer());
        try {
            encodedImage = new EncodedImage(pooledByteBufferOutputStream);
            try {
                encodedImage.parseMetaData();
                getConsumer().onNewResult(encodedImage, 1);
                EncodedImage.closeSafely(encodedImage);
                CloseableReference.closeSafely(pooledByteBufferOutputStream);
            } catch (Throwable th2) {
                th = th2;
                EncodedImage.closeSafely(encodedImage);
                CloseableReference.closeSafely(pooledByteBufferOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            Throwable th4 = th3;
            encodedImage = null;
            th = th4;
            EncodedImage.closeSafely(encodedImage);
            CloseableReference.closeSafely(pooledByteBufferOutputStream);
            throw th;
        }
    }
}
