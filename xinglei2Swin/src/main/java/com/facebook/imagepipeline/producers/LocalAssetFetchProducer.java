package com.facebook.imagepipeline.producers;

import android.content.res.AssetManager;
import com.facebook.common.memory.PooledByteBufferFactory;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.IOException;
import java.util.concurrent.Executor;

public class LocalAssetFetchProducer extends LocalFetchProducer {
    public static final String PRODUCER_NAME = "LocalAssetFetchProducer";
    private final AssetManager mAssetManager;

    protected String getProducerName() {
        return PRODUCER_NAME;
    }

    public LocalAssetFetchProducer(Executor executor, PooledByteBufferFactory pooledByteBufferFactory, AssetManager assetManager) {
        super(executor, pooledByteBufferFactory);
        this.mAssetManager = assetManager;
    }

    protected EncodedImage getEncodedImage(ImageRequest imageRequest) throws IOException {
        return getEncodedImage(this.mAssetManager.open(getAssetName(imageRequest), 2), getLength(imageRequest));
    }

    private int getLength(com.facebook.imagepipeline.request.ImageRequest r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        r1 = r3.mAssetManager;	 Catch:{ IOException -> 0x001d, all -> 0x0016 }
        r4 = getAssetName(r4);	 Catch:{ IOException -> 0x001d, all -> 0x0016 }
        r0 = r1.openFd(r4);	 Catch:{ IOException -> 0x001d, all -> 0x0016 }
        r1 = r0.getLength();	 Catch:{ IOException -> 0x001d, all -> 0x0016 }
        r4 = (int) r1;
        if (r0 == 0) goto L_0x0015;
    L_0x0012:
        r0.close();	 Catch:{ IOException -> 0x0015 }
    L_0x0015:
        return r4;
    L_0x0016:
        r4 = move-exception;
        if (r0 == 0) goto L_0x001c;
    L_0x0019:
        r0.close();	 Catch:{ IOException -> 0x001c }
    L_0x001c:
        throw r4;
    L_0x001d:
        r4 = -1;
        if (r0 == 0) goto L_0x0023;
    L_0x0020:
        r0.close();	 Catch:{ IOException -> 0x0023 }
    L_0x0023:
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.LocalAssetFetchProducer.getLength(com.facebook.imagepipeline.request.ImageRequest):int");
    }

    private static String getAssetName(ImageRequest imageRequest) {
        return imageRequest.getSourceUri().getPath().substring(1);
    }
}
