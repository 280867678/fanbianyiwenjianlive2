package tencent.p336k2;

import java.util.ArrayDeque;
import java.util.Queue;
import tencent.p118d3.C1479j;
import tencent.p336k2.Poolable;

/* renamed from: tencent.k2.c */
/* loaded from: classes.dex */
public abstract class BaseKeyPool<T extends Poolable> {

    /* renamed from: a */
    public final Queue<T> f12338a = new ArrayDeque(20);

    public BaseKeyPool() {
        char[] cArr = C1479j.f7212a;
    }

    /* renamed from: a */
    public abstract T mo7515a();

    /* renamed from: b */
    public T m7550b() {
        T poll = this.f12338a.poll();
        return poll == null ? mo7515a() : poll;
    }

    /* renamed from: c */
    public void m7549c(T t) {
        if (this.f12338a.size() < 20) {
            this.f12338a.offer(t);
        }
    }
}
