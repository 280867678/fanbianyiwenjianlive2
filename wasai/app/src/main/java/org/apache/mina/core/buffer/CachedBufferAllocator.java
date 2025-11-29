package org.apache.mina.core.buffer;

import com.zhihu.matisse.filter.Filter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes2.dex */
public class CachedBufferAllocator implements IoBufferAllocator {
    private static final int DEFAULT_MAX_CACHED_BUFFER_SIZE = 262144;
    private static final int DEFAULT_MAX_POOL_SIZE = 8;
    private final ThreadLocal<Map<Integer, Queue<CachedBuffer>>> directBuffers;
    private final ThreadLocal<Map<Integer, Queue<CachedBuffer>>> heapBuffers;
    private final int maxCachedBufferSize;
    private final int maxPoolSize;

    @Override // org.apache.mina.core.buffer.IoBufferAllocator
    public void dispose() {
    }

    public CachedBufferAllocator() {
        this(8, 262144);
    }

    public CachedBufferAllocator(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("maxPoolSize: " + i);
        } else if (i2 >= 0) {
            this.maxPoolSize = i;
            this.maxCachedBufferSize = i2;
            this.heapBuffers = new ThreadLocal<Map<Integer, Queue<CachedBuffer>>>() { // from class: org.apache.mina.core.buffer.CachedBufferAllocator.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // java.lang.ThreadLocal
                public Map<Integer, Queue<CachedBuffer>> initialValue() {
                    return CachedBufferAllocator.this.newPoolMap();
                }
            };
            this.directBuffers = new ThreadLocal<Map<Integer, Queue<CachedBuffer>>>() { // from class: org.apache.mina.core.buffer.CachedBufferAllocator.2
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // java.lang.ThreadLocal
                public Map<Integer, Queue<CachedBuffer>> initialValue() {
                    return CachedBufferAllocator.this.newPoolMap();
                }
            };
        } else {
            throw new IllegalArgumentException("maxCachedBufferSize: " + i2);
        }
    }

    public int getMaxPoolSize() {
        return this.maxPoolSize;
    }

    public int getMaxCachedBufferSize() {
        return this.maxCachedBufferSize;
    }

    Map<Integer, Queue<CachedBuffer>> newPoolMap() {
        HashMap hashMap = new HashMap();
        for (int i = 0; i < 31; i++) {
            hashMap.put(Integer.valueOf(1 << i), new ConcurrentLinkedQueue());
        }
        hashMap.put(0, new ConcurrentLinkedQueue());
        hashMap.put(Integer.valueOf((int) Filter.MAX), new ConcurrentLinkedQueue());
        return hashMap;
    }

    @Override // org.apache.mina.core.buffer.IoBufferAllocator
    public IoBuffer allocate(int i, boolean z) {
        IoBuffer ioBuffer;
        Queue<CachedBuffer> queue;
        int normalizeCapacity = IoBuffer.normalizeCapacity(i);
        int i2 = this.maxCachedBufferSize;
        if (i2 == 0 || normalizeCapacity <= i2) {
            if (z) {
                queue = this.directBuffers.get().get(Integer.valueOf(normalizeCapacity));
            } else {
                queue = this.heapBuffers.get().get(Integer.valueOf(normalizeCapacity));
            }
            CachedBuffer poll = queue.poll();
            if (poll != null) {
                poll.clear();
                poll.setAutoExpand(false);
                poll.order(ByteOrder.BIG_ENDIAN);
                ioBuffer = poll;
            } else if (z) {
                ioBuffer = wrap(ByteBuffer.allocateDirect(normalizeCapacity));
            } else {
                ioBuffer = wrap(ByteBuffer.allocate(normalizeCapacity));
            }
        } else if (z) {
            ioBuffer = wrap(ByteBuffer.allocateDirect(normalizeCapacity));
        } else {
            ioBuffer = wrap(ByteBuffer.allocate(normalizeCapacity));
        }
        ioBuffer.limit(i);
        return ioBuffer;
    }

    @Override // org.apache.mina.core.buffer.IoBufferAllocator
    public ByteBuffer allocateNioBuffer(int i, boolean z) {
        return allocate(i, z).buf();
    }

    @Override // org.apache.mina.core.buffer.IoBufferAllocator
    public IoBuffer wrap(ByteBuffer byteBuffer) {
        return new CachedBuffer(byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class CachedBuffer extends AbstractIoBuffer {
        private ByteBuffer buf;
        private final Thread ownerThread = Thread.currentThread();

        protected CachedBuffer(ByteBuffer byteBuffer) {
            super(CachedBufferAllocator.this, byteBuffer.capacity());
            this.buf = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        protected CachedBuffer(CachedBuffer cachedBuffer, ByteBuffer byteBuffer) {
            super(cachedBuffer);
            this.buf = byteBuffer;
        }

        @Override // org.apache.mina.core.buffer.IoBuffer
        public ByteBuffer buf() {
            ByteBuffer byteBuffer = this.buf;
            if (byteBuffer != null) {
                return byteBuffer;
            }
            throw new IllegalStateException("Buffer has been freed already.");
        }

        @Override // org.apache.mina.core.buffer.AbstractIoBuffer
        protected void buf(ByteBuffer byteBuffer) {
            ByteBuffer byteBuffer2 = this.buf;
            this.buf = byteBuffer;
            free(byteBuffer2);
        }

        @Override // org.apache.mina.core.buffer.AbstractIoBuffer
        protected IoBuffer duplicate0() {
            return new CachedBuffer(this, buf().duplicate());
        }

        @Override // org.apache.mina.core.buffer.AbstractIoBuffer
        protected IoBuffer slice0() {
            return new CachedBuffer(this, buf().slice());
        }

        @Override // org.apache.mina.core.buffer.AbstractIoBuffer
        protected IoBuffer asReadOnlyBuffer0() {
            return new CachedBuffer(this, buf().asReadOnlyBuffer());
        }

        @Override // org.apache.mina.core.buffer.IoBuffer
        public byte[] array() {
            return buf().array();
        }

        @Override // org.apache.mina.core.buffer.IoBuffer
        public int arrayOffset() {
            return buf().arrayOffset();
        }

        @Override // org.apache.mina.core.buffer.IoBuffer
        public boolean hasArray() {
            return buf().hasArray();
        }

        @Override // org.apache.mina.core.buffer.IoBuffer
        public void free() {
            free(this.buf);
            this.buf = null;
        }

        private void free(ByteBuffer byteBuffer) {
            if (byteBuffer == null) {
                return;
            }
            if ((CachedBufferAllocator.this.maxCachedBufferSize == 0 || byteBuffer.capacity() <= CachedBufferAllocator.this.maxCachedBufferSize) && !byteBuffer.isReadOnly() && !isDerived() && Thread.currentThread() == this.ownerThread) {
                Queue queue = byteBuffer.isDirect() ? (Queue) ((Map) CachedBufferAllocator.this.directBuffers.get()).get(Integer.valueOf(byteBuffer.capacity())) : (Queue) ((Map) CachedBufferAllocator.this.heapBuffers.get()).get(Integer.valueOf(byteBuffer.capacity()));
                if (queue != null) {
                    if (CachedBufferAllocator.this.maxPoolSize == 0 || queue.size() < CachedBufferAllocator.this.maxPoolSize) {
                        queue.offer(new CachedBuffer(byteBuffer));
                    }
                }
            }
        }
    }
}
