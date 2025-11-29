package io.reactivex.observers;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17785d;
import io.reactivex.AbstractC18584t;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.p472a.AbstractC17826j;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p468c.AbstractC17773g;
import java.util.concurrent.atomic.AtomicReference;
import org.eclipse.jetty.util.security.Constraint;

/* loaded from: classes3.dex */
public class TestObserver<T> extends BaseTestConsumer<T, TestObserver<T>> implements AbstractC17742ag<T>, AbstractC17751al<T>, AbstractC17785d, AbstractC17789b, AbstractC18584t<T> {

    /* renamed from: k */
    private final AbstractC17742ag<? super T> f59024k;

    /* renamed from: l */
    private final AtomicReference<AbstractC17789b> f59025l;

    /* renamed from: m */
    private AbstractC17826j<T> f59026m;

    /* loaded from: classes.dex */
    enum EmptyObserver implements AbstractC17742ag<Object> {
        INSTANCE;

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(Object obj) {
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
        }
    }

    /* renamed from: x */
    public static <T> TestObserver<T> m15957x() {
        return new TestObserver<>();
    }

    /* renamed from: a */
    public static <T> TestObserver<T> m15962a(AbstractC17742ag<? super T> agVar) {
        return new TestObserver<>(agVar);
    }

    public TestObserver() {
        this(EmptyObserver.INSTANCE);
    }

    public TestObserver(AbstractC17742ag<? super T> agVar) {
        this.f59025l = new AtomicReference<>();
        this.f59024k = agVar;
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onSubscribe(AbstractC17789b bVar) {
        this.f59017e = Thread.currentThread();
        if (bVar == null) {
            this.f59015c.add(new NullPointerException("onSubscribe received a null Subscription"));
        } else if (!this.f59025l.compareAndSet(null, bVar)) {
            bVar.dispose();
            if (this.f59025l.get() != DisposableHelper.DISPOSED) {
                this.f59015c.add(new IllegalStateException("onSubscribe received multiple subscriptions: " + bVar));
            }
        } else {
            if (this.f59019g != 0 && (bVar instanceof AbstractC17826j)) {
                this.f59026m = (AbstractC17826j) bVar;
                int requestFusion = this.f59026m.requestFusion(this.f59019g);
                this.f59020h = requestFusion;
                if (requestFusion == 1) {
                    this.f59018f = true;
                    this.f59017e = Thread.currentThread();
                    while (true) {
                        try {
                            T poll = this.f59026m.poll();
                            if (poll != null) {
                                this.f59014b.add(poll);
                            } else {
                                this.f59016d++;
                                this.f59025l.lazySet(DisposableHelper.DISPOSED);
                                return;
                            }
                        } catch (Throwable th) {
                            this.f59015c.add(th);
                            return;
                        }
                    }
                }
            }
            this.f59024k.onSubscribe(bVar);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onNext(T t) {
        if (!this.f59018f) {
            this.f59018f = true;
            if (this.f59025l.get() == null) {
                this.f59015c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.f59017e = Thread.currentThread();
        if (this.f59020h == 2) {
            while (true) {
                try {
                    T poll = this.f59026m.poll();
                    if (poll != null) {
                        this.f59014b.add(poll);
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    this.f59015c.add(th);
                    this.f59026m.dispose();
                    return;
                }
            }
        } else {
            this.f59014b.add(t);
            if (t == null) {
                this.f59015c.add(new NullPointerException("onNext received a null value"));
            }
            this.f59024k.onNext(t);
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onError(Throwable th) {
        if (!this.f59018f) {
            this.f59018f = true;
            if (this.f59025l.get() == null) {
                this.f59015c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f59017e = Thread.currentThread();
            if (th == null) {
                this.f59015c.add(new NullPointerException("onError received a null Throwable"));
            } else {
                this.f59015c.add(th);
            }
            this.f59024k.onError(th);
        } finally {
            this.f59013a.countDown();
        }
    }

    @Override // io.reactivex.AbstractC17742ag
    public void onComplete() {
        if (!this.f59018f) {
            this.f59018f = true;
            if (this.f59025l.get() == null) {
                this.f59015c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.f59017e = Thread.currentThread();
            this.f59016d++;
            this.f59024k.onComplete();
        } finally {
            this.f59013a.countDown();
        }
    }

    /* renamed from: y */
    public final boolean m15956y() {
        return isDisposed();
    }

    /* renamed from: z */
    public final void m15955z() {
        dispose();
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final void dispose() {
        DisposableHelper.dispose(this.f59025l);
    }

    @Override // io.reactivex.disposables.AbstractC17789b
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.f59025l.get());
    }

    /* renamed from: A */
    public final boolean m15967A() {
        return this.f59025l.get() != null;
    }

    /* renamed from: B */
    public final TestObserver<T> mo15557q() {
        if (this.f59025l.get() != null) {
            return this;
        }
        throw m16003a("Not subscribed!");
    }

    /* renamed from: C */
    public final TestObserver<T> mo15556r() {
        if (this.f59025l.get() != null) {
            throw m16003a("Subscribed!");
        } else if (this.f59015c.isEmpty()) {
            return this;
        } else {
            throw m16003a("Not subscribed but errors found");
        }
    }

    /* renamed from: a */
    public final TestObserver<T> m15961a(AbstractC17773g<? super TestObserver<T>> gVar) {
        try {
            gVar.accept(this);
            return this;
        } catch (Throwable th) {
            throw ExceptionHelper.m16589a(th);
        }
    }

    /* renamed from: c */
    final TestObserver<T> m15960c(int i) {
        this.f59019g = i;
        return this;
    }

    /* renamed from: d */
    final TestObserver<T> m15959d(int i) {
        int i2 = this.f59020h;
        if (i2 == i) {
            return this;
        }
        if (this.f59026m != null) {
            throw new AssertionError("Fusion mode different. Expected: " + m15958e(i) + ", actual: " + m15958e(i2));
        }
        throw m16003a("Upstream is not fuseable");
    }

    /* renamed from: e */
    static String m15958e(int i) {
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
    final TestObserver<T> m15964D() {
        if (this.f59026m != null) {
            return this;
        }
        throw new AssertionError("Upstream is not fuseable.");
    }

    /* renamed from: E */
    final TestObserver<T> m15963E() {
        if (this.f59026m == null) {
            return this;
        }
        throw new AssertionError("Upstream is fuseable.");
    }

    @Override // io.reactivex.AbstractC17751al
    public void onSuccess(T t) {
        onNext(t);
        onComplete();
    }
}
