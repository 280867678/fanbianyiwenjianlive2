package com.facebook.imagepipeline.producers;

import android.content.res.Resources;
import com.facebook.common.memory.PooledByteBufferFactory;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.IOException;
import java.util.concurrent.Executor;

public class LocalResourceFetchProducer extends LocalFetchProducer {
    public static final String PRODUCER_NAME = "LocalResourceFetchProducer";
    private final Resources mResources;

    protected String getProducerName() {
        return PRODUCER_NAME;
    }

    public LocalResourceFetchProducer(Executor executor, PooledByteBufferFactory pooledByteBufferFactory, Resources resources) {
        super(executor, pooledByteBufferFactory);
        this.mResources = resources;
    }

    protected EncodedImage getEncodedImage(ImageRequest imageRequest) throws IOException {
        return getEncodedImage(this.mResources.openRawResource(getResourceId(imageRequest)), getLength(imageRequest));
    }

    private int getLength(com.facebook.imagepipeline.request.ImageRequest r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 0;
        r1 = r3.mResources;	 Catch:{ NotFoundException -> 0x001d, all -> 0x0016 }
        r4 = getResourceId(r4);	 Catch:{ NotFoundException -> 0x001d, all -> 0x0016 }
        r0 = r1.openRawResourceFd(r4);	 Catch:{ NotFoundException -> 0x001d, all -> 0x0016 }
        r1 = r0.getLength();	 Catch:{ NotFoundException -> 0x001d, all -> 0x0016 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.LocalResourceFetchProducer.getLength(com.facebook.imagepipeline.request.ImageRequest):int");
    }

    private static int getResourceId(ImageRequest imageRequest) {
        return Integer.parseInt(imageRequest.getSourceUri().getPath().substring(1));
    }
}
