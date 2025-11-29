package p477jc.glide.load.engine.bitmap_recycle;

import java.util.Queue;
import p477jc.glide.load.engine.bitmap_recycle.Poolable;
import p477jc.glide.util.Util;

/* renamed from: jc.glide.load.engine.bitmap_recycle.BaseKeyPool */
/* loaded from: classes.dex */
abstract class BaseKeyPool<T extends Poolable> {
    private static final int MAX_SIZE = 20;
    private final Queue<T> keyPool = Util.createQueue(20);

    abstract T create();

    /* JADX INFO: Access modifiers changed from: package-private */
    public T get() {
        T poll = this.keyPool.poll();
        return poll == null ? create() : poll;
    }

    public void offer(T t) {
        if (this.keyPool.size() < 20) {
            this.keyPool.offer(t);
        }
    }
}
