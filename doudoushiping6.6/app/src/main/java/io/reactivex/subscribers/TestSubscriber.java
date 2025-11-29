package io.reactivex.subscribers;

import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.p472a.AbstractC17828l;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.BaseTestConsumer;
import io.reactivex.p468c.AbstractC17773g;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.eclipse.jetty.util.security.Constraint;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public class TestSubscriber<T> extends BaseTestConsumer<T, TestSubscriber<T>> implements AbstractC17789b, AbstractC18541o<T>, AbstractC20361d {

    /* renamed from: k */
    private final AbstractC20360c<? super T> f59189k;

    /* renamed from: l */
    private volatile boolean f59190l;

    /* renamed from: m */
    private final AtomicReference<AbstractC20361d> f59191m;

    /* renamed from: n */
    private final AtomicLong f59192n;

    /* renamed from: o */
    private AbstractC17828l<T> f59193o;

    /* loaded from: classes.dex */
    enum EmptySubscriber implements AbstractC18541o<Object> {
        INSTANCE;

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(Object obj) {
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
        }
    }

    /* renamed from: y */
    protected void m15554y() {
    }

    /* renamed from: x */
    public static <T> TestSubscriber<T> m15555x() {
        return new TestSubscriber<>();
    }

    /* renamed from: a */
    public static <T> TestSubscriber<T> m15564a(long j) {
        return new TestSubscriber<>(j);
    }

    /* renamed from: a */
    public static <T> TestSubscriber<T> m15562a(AbstractC20360c<? super T> cVar) {
        return new TestSubscriber<>(cVar);
    }

    public TestSubscriber() {
        this(EmptySubscriber.INSTANCE, Long.MAX_VALUE);
    }

    public TestSubscriber(long j) {
        this(EmptySubscriber.INSTANCE, j);
    }

    public TestSubscriber(AbstractC20360c<? super T> cVar) {
        this(cVar, Long.MAX_VALUE);
    }

    public TestSubscriber(AbstractC20360c<? super T> cVar, long j) {
        if (j >= 0) {
            this.f59189k = cVar;
            this.f59191m = new AtomicReference<>();
            this.f59192n = new AtomicLong(j);
            return;
        }
        throw new IllegalArgumentException("Negative initial request not allowed");
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        this.f59017e = Thread.currentThread();
        if (dVar == null) {
            this.f59015c.add(new NullPointerException("onSubscribe received a null Subscription"));
        } else if (!this.f59191m.compareAndSet(null, dVar)) {
            dVar.cancel();
            if (this.f59191m.get() != SubscriptionHelper.CANCELLED) {
                this.f59015c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + dVar));
            }
        } else {
            if (this.f59019g != 0 && (dVar instanceof AbstractC17828l)) {
                this.f59193o = (AbstractC17828l) dVar;
                int requestFusion = this.f59193o.requestFusion(this.f59019g);
                this.f59020h = requestFusion;
                if (requestFusion == 1) {
                    this.f59018f = true;
                    this.f59017e = Thread.currentThread();
                    while (true) {
                        try {
                            T poll = this.f59193o.poll();
                            if (poll != null) {
                                this.f59014b.add(poll);
                            } else {
                                this.f59016d++;
                                return;
                            }
                        } catch (Throwable th) {
                            this.f59015c.add(th);
                            return;
                        }
                    }
                }
            }
            this.f59189k.onSubscribe(dVar);
            long andSet = this.f59192n.getAndSet(0L);
            if (andSet != 0) {
                dVar.request(andSet);
            }
            m15554y();
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        if (!this.f59018f) {
            this.f59018f = true;
            if (this.f59191m.get() == null) {
                this.f59015c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f59017e = Thread.currentThread();
        if (this.f59020h == 2) {
            while (true) {
                try {
                    T poll = this.f59193o.poll();
                    if (poll != null) {
                        this.f59014b.add(poll);
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    this.f59015c.add(th);
                    this.f59193o.cancel();
                    return;
                }
            }
        } else {
            this.f59014b.add(t);
            if (t == null) {
                this.f59015c.add(new NullPointerException("onNext received a null value"));
            }
            this.f59189k.onNext(t);
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        if (!this.f59018f) {
            this.f59018f = true;
            if (this.f59191m.get() == null) {
                this.f59015c.add(new NullPointerException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f59017e = Thread.currentThread();
            this.f59015c.add(th);
            if (th == null) {
                this.f59015c.add(new IllegalStateException("onError received a null Throwable"));
            }
            this.f59189k.onError(th);
        } finally {
            this.f59013a.countDown();
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        if (!this.f59018f) {
            this.f59018f = true;
            if (this.f59191m.get() == null) {
                this.f59015c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f59017e = Thread.currentThread();
            this.f59016d++;
            this.f59189k.onComplete();
        } finally {
            this.f59013a.countDown();
        }
    }

    @Override // org.p551b.AbstractC20361d
    public final void request(long j) {
        SubscriptionHelper.deferredRequest(this.f59191m, this.f59192n, j);
    }

    @Override // org.p551b.AbstractC20361d
    public final void cancel() {
        if (!this.f59190l) {
            this.f59190l = true;
            SubscriptionHelper.cancel(this.f59191m);
        }
    }

    /* renamed from: z */
    public final boolean m15553z() {
        return this.f59190l;
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final void dispose() {
        cancel();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final boolean isDisposed() {
        return this.f59190l;
    }

    /* renamed from: A */
    public final boolean m15569A() {
        return this.f59191m.get() != null;
    }

    /* renamed from: B */
    public final TestSubscriber<T> mo15557q() {
        if (this.f59191m.get() != null) {
            return this;
        }
        throw m16003a("Not subscribed!");
    }

    /* renamed from: C */
    public final TestSubscriber<T> mo15556r() {
        if (this.f59191m.get() != null) {
            throw m16003a("Subscribed!");
        } else if (this.f59015c.isEmpty()) {
            return this;
        } else {
            throw m16003a("Not subscribed but errors found");
        }
    }

    /* renamed from: c */
    final TestSubscriber<T> m15560c(int i) {
        this.f59019g = i;
        return this;
    }

    /* renamed from: d */
    final TestSubscriber<T> m15559d(int i) {
        int i2 = this.f59020h;
        if (i2 == i) {
            return this;
        }
        if (this.f59193o != null) {
            throw new AssertionError("Fusion mode different. Expected: " + m15558e(i) + ", actual: " + m15558e(i2));
        }
        throw m16003a("Upstream is not fuseable");
    }

    /* renamed from: e */
    static String m15558e(int i) {
        if (i == 0) {
            return Constraint.NONE;
        }
        if (i == 1) {
            return "SYNC";
        }
        if (i == 2) {
            return "ASYNC";
        }
        return "Unknown(" + i + ")";
    }

    /* renamed from: D */
    final TestSubscriber<T> m15566D() {
        if (this.f59193o != null) {
            return this;
        }
        throw new AssertionError("Upstream is not fuseable.");
    }

    /* renamed from: E */
    final TestSubscriber<T> m15565E() {
        if (this.f59193o == null) {
            return this;
        }
        throw new AssertionError("Upstream is fuseable.");
    }

    /* renamed from: a */
    public final TestSubscriber<T> m15563a(AbstractC17773g<? super TestSubscriber<T>> gVar) {
        try {
            gVar.accept(this);
            return this;
        } catch (Throwable th) {
            throw ExceptionHelper.m16589a(th);
        }
    }

    /* renamed from: b */
    public final TestSubscriber<T> m15561b(long j) {
        request(j);
        return this;
    }
}
