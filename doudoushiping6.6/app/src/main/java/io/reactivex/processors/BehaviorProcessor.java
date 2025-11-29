package io.reactivex.processors;

import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17757d;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18519a;
import io.reactivex.internal.util.C18521b;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.p470e.C17793a;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class BehaviorProcessor<T> extends AbstractC18569a<T> {

    /* renamed from: c */
    static final Object[] f59057c = new Object[0];

    /* renamed from: d */
    static final BehaviorSubscription[] f59058d = new BehaviorSubscription[0];

    /* renamed from: e */
    static final BehaviorSubscription[] f59059e = new BehaviorSubscription[0];

    /* renamed from: b */
    final AtomicReference<BehaviorSubscription<T>[]> f59060b;

    /* renamed from: f */
    final ReadWriteLock f59061f;

    /* renamed from: g */
    final Lock f59062g;

    /* renamed from: h */
    final Lock f59063h;

    /* renamed from: i */
    final AtomicReference<Object> f59064i;

    /* renamed from: j */
    final AtomicReference<Throwable> f59065j;

    /* renamed from: k */
    long f59066k;

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: T */
    public static <T> BehaviorProcessor<T> m15884T() {
        return new BehaviorProcessor<>();
    }

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: m */
    public static <T> BehaviorProcessor<T> m15876m(T t) {
        C17871a.m16931a((Object) t, "defaultValue is null");
        return new BehaviorProcessor<>(t);
    }

    BehaviorProcessor() {
        this.f59064i = new AtomicReference<>();
        this.f59061f = new ReentrantReadWriteLock();
        this.f59062g = this.f59061f.readLock();
        this.f59063h = this.f59061f.writeLock();
        this.f59060b = new AtomicReference<>(f59058d);
        this.f59065j = new AtomicReference<>();
    }

    BehaviorProcessor(T t) {
        this();
        this.f59064i.lazySet(C17871a.m16931a((Object) t, "defaultValue is null"));
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        BehaviorSubscription<T> behaviorSubscription = new BehaviorSubscription<>(cVar, this);
        cVar.onSubscribe(behaviorSubscription);
        if (!m15881a((BehaviorSubscription) behaviorSubscription)) {
            Throwable th = this.f59065j.get();
            if (th == ExceptionHelper.f58984a) {
                cVar.onComplete();
            } else {
                cVar.onError(th);
            }
        } else if (behaviorSubscription.cancelled) {
            m15878b((BehaviorSubscription) behaviorSubscription);
        } else {
            behaviorSubscription.emitFirst();
        }
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        if (this.f59065j.get() != null) {
            dVar.cancel();
        } else {
            dVar.request(Long.MAX_VALUE);
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        C17871a.m16931a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59065j.get() == null) {
            Object next = NotificationLite.next(t);
            m15873p(next);
            for (BehaviorSubscription<T> behaviorSubscription : this.f59060b.get()) {
                behaviorSubscription.emitNext(next, this.f59066k);
            }
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        C17871a.m16931a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f59065j.compareAndSet(null, th)) {
            C17793a.m17090a(th);
            return;
        }
        Object error = NotificationLite.error(th);
        for (BehaviorSubscription<T> behaviorSubscription : m15874o(error)) {
            behaviorSubscription.emitNext(error, this.f59066k);
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        if (this.f59065j.compareAndSet(null, ExceptionHelper.f58984a)) {
            Object complete = NotificationLite.complete();
            for (BehaviorSubscription<T> behaviorSubscription : m15874o(complete)) {
                behaviorSubscription.emitNext(complete, this.f59066k);
            }
        }
    }

    @AbstractC17757d
    /* renamed from: n */
    public boolean m15875n(T t) {
        if (t == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        BehaviorSubscription<T>[] behaviorSubscriptionArr = this.f59060b.get();
        for (BehaviorSubscription<T> behaviorSubscription : behaviorSubscriptionArr) {
            if (behaviorSubscription.isFull()) {
                return false;
            }
        }
        Object next = NotificationLite.next(t);
        m15873p(next);
        for (BehaviorSubscription<T> behaviorSubscription2 : behaviorSubscriptionArr) {
            behaviorSubscription2.emitNext(next, this.f59066k);
        }
        return true;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: U */
    public boolean mo15816U() {
        return this.f59060b.get().length != 0;
    }

    /* renamed from: Y */
    int m15883Y() {
        return this.f59060b.get().length;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    @AbstractC17759f
    /* renamed from: X */
    public Throwable mo15813X() {
        Object obj = this.f59064i.get();
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    @AbstractC17759f
    /* renamed from: Z */
    public T m15882Z() {
        Object obj = this.f59064i.get();
        if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            return null;
        }
        return (T) NotificationLite.getValue(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /* renamed from: aa */
    public Object[] m15880aa() {
        Object[] c = m15877c(f59057c);
        return c == f59057c ? new Object[0] : c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    /* renamed from: c */
    public T[] m15877c(T[] tArr) {
        Object obj = this.f59064i.get();
        if (obj == null || NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            if (tArr.length != 0) {
                tArr[0] = 0;
            }
            return tArr;
        }
        Object value = NotificationLite.getValue(obj);
        if (tArr.length != 0) {
            tArr[0] = value;
            if (tArr.length == 1) {
                return tArr;
            }
            tArr[1] = 0;
            return tArr;
        }
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
        tArr2[0] = value;
        return tArr2;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: W */
    public boolean mo15814W() {
        return NotificationLite.isComplete(this.f59064i.get());
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: V */
    public boolean mo15815V() {
        return NotificationLite.isError(this.f59064i.get());
    }

    /* renamed from: ab */
    public boolean m15879ab() {
        Object obj = this.f59064i.get();
        return obj != null && !NotificationLite.isComplete(obj) && !NotificationLite.isError(obj);
    }

    /* renamed from: a */
    boolean m15881a(BehaviorSubscription<T> behaviorSubscription) {
        BehaviorSubscription<T>[] behaviorSubscriptionArr;
        BehaviorSubscription<T>[] behaviorSubscriptionArr2;
        do {
            behaviorSubscriptionArr = this.f59060b.get();
            if (behaviorSubscriptionArr == f59059e) {
                return false;
            }
            int length = behaviorSubscriptionArr.length;
            behaviorSubscriptionArr2 = new BehaviorSubscription[length + 1];
            System.arraycopy(behaviorSubscriptionArr, 0, behaviorSubscriptionArr2, 0, length);
            behaviorSubscriptionArr2[length] = behaviorSubscription;
        } while (!this.f59060b.compareAndSet(behaviorSubscriptionArr, behaviorSubscriptionArr2));
        return true;
    }

    /* renamed from: b */
    void m15878b(BehaviorSubscription<T> behaviorSubscription) {
        BehaviorSubscription<T>[] behaviorSubscriptionArr;
        BehaviorSubscription<T>[] behaviorSubscriptionArr2;
        do {
            behaviorSubscriptionArr = this.f59060b.get();
            int length = behaviorSubscriptionArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (behaviorSubscriptionArr[i2] == behaviorSubscription) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        behaviorSubscriptionArr2 = f59058d;
                    } else {
                        BehaviorSubscription<T>[] behaviorSubscriptionArr3 = new BehaviorSubscription[length - 1];
                        System.arraycopy(behaviorSubscriptionArr, 0, behaviorSubscriptionArr3, 0, i);
                        System.arraycopy(behaviorSubscriptionArr, i + 1, behaviorSubscriptionArr3, i, (length - i) - 1);
                        behaviorSubscriptionArr2 = behaviorSubscriptionArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f59060b.compareAndSet(behaviorSubscriptionArr, behaviorSubscriptionArr2));
    }

    /* renamed from: o */
    BehaviorSubscription<T>[] m15874o(Object obj) {
        BehaviorSubscription<T>[] behaviorSubscriptionArr = this.f59060b.get();
        BehaviorSubscription<T>[] behaviorSubscriptionArr2 = f59059e;
        if (!(behaviorSubscriptionArr == behaviorSubscriptionArr2 || (behaviorSubscriptionArr = this.f59060b.getAndSet(behaviorSubscriptionArr2)) == f59059e)) {
            m15873p(obj);
        }
        return behaviorSubscriptionArr;
    }

    /* renamed from: p */
    void m15873p(Object obj) {
        Lock lock = this.f59063h;
        lock.lock();
        this.f59066k++;
        this.f59064i.lazySet(obj);
        lock.unlock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class BehaviorSubscription<T> extends AtomicLong implements C18519a.AbstractC18520a<Object>, AbstractC20361d {
        private static final long serialVersionUID = 3293175281126227086L;
        final AbstractC20360c<? super T> actual;
        volatile boolean cancelled;
        boolean emitting;
        boolean fastPath;
        long index;
        boolean next;
        C18519a<Object> queue;
        final BehaviorProcessor<T> state;

        BehaviorSubscription(AbstractC20360c<? super T> cVar, BehaviorProcessor<T> behaviorProcessor) {
            this.actual = cVar;
            this.state = behaviorProcessor;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                C18521b.m16577a(this, j);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.state.m15878b((BehaviorSubscription) this);
            }
        }

        void emitFirst() {
            if (!this.cancelled) {
                synchronized (this) {
                    if (!this.cancelled) {
                        if (!this.next) {
                            BehaviorProcessor<T> behaviorProcessor = this.state;
                            Lock lock = behaviorProcessor.f59062g;
                            lock.lock();
                            this.index = behaviorProcessor.f59066k;
                            Object obj = behaviorProcessor.f59064i.get();
                            lock.unlock();
                            this.emitting = obj != null;
                            this.next = true;
                            if (obj != null && !test(obj)) {
                                emitLoop();
                            }
                        }
                    }
                }
            }
        }

        void emitNext(Object obj, long j) {
            if (!this.cancelled) {
                if (!this.fastPath) {
                    synchronized (this) {
                        if (!this.cancelled) {
                            if (this.index != j) {
                                if (this.emitting) {
                                    C18519a<Object> aVar = this.queue;
                                    if (aVar == null) {
                                        aVar = new C18519a<>(4);
                                        this.queue = aVar;
                                    }
                                    aVar.m16582a((C18519a<Object>) obj);
                                    return;
                                }
                                this.next = true;
                                this.fastPath = true;
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
                test(obj);
            }
        }

        @Override // io.reactivex.internal.util.C18519a.AbstractC18520a, io.reactivex.p468c.AbstractC17784r
        public boolean test(Object obj) {
            if (this.cancelled) {
                return true;
            }
            if (NotificationLite.isComplete(obj)) {
                this.actual.onComplete();
                return true;
            } else if (NotificationLite.isError(obj)) {
                this.actual.onError(NotificationLite.getError(obj));
                return true;
            } else {
                long j = get();
                if (j != 0) {
                    this.actual.onNext((Object) NotificationLite.getValue(obj));
                    if (j == Long.MAX_VALUE) {
                        return false;
                    }
                    decrementAndGet();
                    return false;
                }
                cancel();
                this.actual.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                return true;
            }
        }

        void emitLoop() {
            C18519a<Object> aVar;
            while (!this.cancelled) {
                synchronized (this) {
                    aVar = this.queue;
                    if (aVar == null) {
                        this.emitting = false;
                        return;
                    }
                    this.queue = null;
                }
                aVar.m16583a((C18519a.AbstractC18520a<? super Object>) this);
            }
        }

        public boolean isFull() {
            return get() == 0;
        }
    }
}
