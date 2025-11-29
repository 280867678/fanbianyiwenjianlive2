package com.facebook.imagepipeline.bitmaps;

import com.facebook.common.webp.BitmapCreator;
import com.facebook.imagepipeline.memory.PoolFactory;

public class HoneycombBitmapCreator implements BitmapCreator {
    public HoneycombBitmapCreator(PoolFactory poolFactory) {
        poolFactory.getFlexByteArrayPool();
        new EmptyJpegGenerator(poolFactory.getPooledByteBufferFactory());
    }
}
