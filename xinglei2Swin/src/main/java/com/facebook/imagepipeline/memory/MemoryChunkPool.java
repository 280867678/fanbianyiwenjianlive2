package com.facebook.imagepipeline.memory;

import com.facebook.common.internal.Preconditions;
import com.facebook.common.memory.MemoryTrimmableRegistry;
import javax.annotation.concurrent.ThreadSafe;

@ThreadSafe
public abstract class MemoryChunkPool extends BasePool<MemoryChunk> {
    private final int[] mBucketSizes;

    protected abstract MemoryChunk alloc(int i);

    protected int getSizeInBytes(int i) {
        return i;
    }

    MemoryChunkPool(MemoryTrimmableRegistry memoryTrimmableRegistry, PoolParams poolParams, PoolStatsTracker poolStatsTracker) {
        super(memoryTrimmableRegistry, poolParams, poolStatsTracker);
        memoryTrimmableRegistry = poolParams.bucketSizes;
        this.mBucketSizes = new int[memoryTrimmableRegistry.size()];
        poolParams = null;
        while (true) {
            poolStatsTracker = this.mBucketSizes;
            if (poolParams < poolStatsTracker.length) {
                poolStatsTracker[poolParams] = memoryTrimmableRegistry.keyAt(poolParams);
                poolParams++;
            } else {
                initialize();
                return;
            }
        }
    }

    int getMinBufferSize() {
        return this.mBucketSizes[0];
    }

    protected void free(MemoryChunk memoryChunk) {
        Preconditions.checkNotNull(memoryChunk);
        memoryChunk.close();
    }

    protected int getBucketedSize(int i) {
        if (i > 0) {
            for (int i2 : this.mBucketSizes) {
                if (i2 >= i) {
                    return i2;
                }
            }
            return i;
        }
        throw new BasePool$InvalidSizeException(Integer.valueOf(i));
    }

    protected int getBucketedSizeForValue(MemoryChunk memoryChunk) {
        Preconditions.checkNotNull(memoryChunk);
        return memoryChunk.getSize();
    }

    protected boolean isReusable(MemoryChunk memoryChunk) {
        Preconditions.checkNotNull(memoryChunk);
        return memoryChunk.isClosed() ^ 1;
    }
}
