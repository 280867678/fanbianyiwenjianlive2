package rxc.internal.util;

import java.util.Queue;
import rxc.Observer;
import rxc.Subscription;
import rxc.exceptions.MissingBackpressureException;
import rxc.internal.operators.CryptoBox;
import rxc.internal.operators.NotificationLite;
import rxc.internal.util.unsafe.SpmcArrayQueue;
import rxc.internal.util.unsafe.SpscArrayQueue;
import rxc.internal.util.unsafe.UnsafeAccess;

/* loaded from: classes6.dex */
public class RxRingBuffer implements Subscription {

    /* renamed from: ON */
    private static final NotificationLite<Object> f67632ON = NotificationLite.instance();
    public static final int SIZE;
    public static final ObjectPool<Queue<Object>> SPMC_POOL;
    public static final ObjectPool<Queue<Object>> SPSC_POOL;
    private final ObjectPool<Queue<Object>> pool;
    private Queue<Object> queue;
    private final int size;
    public volatile Object terminalState;

    static {
        int i = PlatformDependent.isAndroid() ? 16 : 128;
        String property = System.getProperty(CryptoBox.decrypt("278875880CA93DA331DB77321091586EB93F6FC462991AE2"));
        if (property != null) {
            try {
                i = Integer.parseInt(property);
            } catch (NumberFormatException e) {
                System.err.println("Failed to set 'rxc.buffer.size' with value " + property + CryptoBox.decrypt("335B9B4A3635DF23") + e.getMessage());
            }
        }
        SIZE = i;
        SPSC_POOL = new ObjectPool<Queue<Object>>() { // from class: rxc.internal.util.RxRingBuffer.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // rxc.internal.util.ObjectPool
            public Queue<Object> createObject() {
                return new SpscArrayQueue(RxRingBuffer.SIZE);
            }
        };
        SPMC_POOL = new ObjectPool<Queue<Object>>() { // from class: rxc.internal.util.RxRingBuffer.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // rxc.internal.util.ObjectPool
            public Queue<Object> createObject() {
                return new SpmcArrayQueue(RxRingBuffer.SIZE);
            }
        };
    }

    public static RxRingBuffer getSpscInstance() {
        if (UnsafeAccess.isUnsafeAvailable()) {
            return new RxRingBuffer(SPSC_POOL, SIZE);
        }
        return new RxRingBuffer();
    }

    public static RxRingBuffer getSpmcInstance() {
        if (UnsafeAccess.isUnsafeAvailable()) {
            return new RxRingBuffer(SPMC_POOL, SIZE);
        }
        return new RxRingBuffer();
    }

    private RxRingBuffer(Queue<Object> queue, int i) {
        this.queue = queue;
        this.pool = null;
        this.size = i;
    }

    private RxRingBuffer(ObjectPool<Queue<Object>> objectPool, int i) {
        this.pool = objectPool;
        this.queue = objectPool.borrowObject();
        this.size = i;
    }

    public synchronized void release() {
        Queue<Object> queue = this.queue;
        ObjectPool<Queue<Object>> objectPool = this.pool;
        if (!(objectPool == null || queue == null)) {
            queue.clear();
            this.queue = null;
            objectPool.returnObject(queue);
        }
    }

    @Override // rxc.Subscription
    public void unsubscribe() {
        release();
    }

    RxRingBuffer() {
        this(new SynchronizedQueue(SIZE), SIZE);
    }

    public void onNext(Object obj) throws MissingBackpressureException {
        boolean z;
        boolean z2;
        synchronized (this) {
            Queue<Object> queue = this.queue;
            z = true;
            if (queue != null) {
                z2 = !queue.offer(f67632ON.next(obj));
                z = false;
            } else {
                z2 = false;
            }
        }
        if (z) {
            throw new IllegalStateException(CryptoBox.decrypt("69E1E823333EFAF435611802A6520B6B2968BE1A641B83FF59376B5A0FD821D84739F3AB42F21B9FC4DBAF2398BE40B200D952397F95053327B7E64882F84D60F78B71DEC2BF5692"));
        } else if (z2) {
            throw new MissingBackpressureException();
        }
    }

    public void onCompleted() {
        if (this.terminalState == null) {
            this.terminalState = f67632ON.completed();
        }
    }

    public void onError(Throwable th) {
        if (this.terminalState == null) {
            this.terminalState = f67632ON.error(th);
        }
    }

    public int available() {
        return this.size - count();
    }

    public int capacity() {
        return this.size;
    }

    public int count() {
        Queue<Object> queue = this.queue;
        if (queue == null) {
            return 0;
        }
        return queue.size();
    }

    public boolean isEmpty() {
        Queue<Object> queue = this.queue;
        return queue == null || queue.isEmpty();
    }

    public Object poll() {
        synchronized (this) {
            Queue<Object> queue = this.queue;
            if (queue == null) {
                return null;
            }
            Object poll = queue.poll();
            Object obj = this.terminalState;
            if (poll == null && obj != null && queue.peek() == null) {
                this.terminalState = null;
                poll = obj;
            }
            return poll;
        }
    }

    public Object peek() {
        synchronized (this) {
            Queue<Object> queue = this.queue;
            if (queue == null) {
                return null;
            }
            Object peek = queue.peek();
            Object obj = this.terminalState;
            if (peek == null && obj != null && queue.peek() == null) {
                peek = obj;
            }
            return peek;
        }
    }

    public boolean isCompleted(Object obj) {
        return f67632ON.isCompleted(obj);
    }

    public boolean isError(Object obj) {
        return f67632ON.isError(obj);
    }

    public Object getValue(Object obj) {
        return f67632ON.getValue(obj);
    }

    public boolean accept(Object obj, Observer observer) {
        return f67632ON.accept(observer, obj);
    }

    public Throwable asError(Object obj) {
        return f67632ON.getError(obj);
    }

    @Override // rxc.Subscription
    public boolean isUnsubscribed() {
        return this.queue == null;
    }
}
