package io.reactivex.processors;

import io.reactivex.annotations.AbstractC17756c;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.p470e.C17793a;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public final class AsyncProcessor<T> extends AbstractC18569a<T> {

    /* renamed from: b */
    static final AsyncSubscription[] f59052b = new AsyncSubscription[0];

    /* renamed from: c */
    static final AsyncSubscription[] f59053c = new AsyncSubscription[0];

    /* renamed from: d */
    final AtomicReference<AsyncSubscription<T>[]> f59054d = new AtomicReference<>(f59052b);

    /* renamed from: e */
    Throwable f59055e;

    /* renamed from: f */
    T f59056f;

    @AbstractC17756c
    @AbstractC17758e
    /* renamed from: T */
    public static <T> AsyncProcessor<T> m15891T() {
        return new AsyncProcessor<>();
    }

    AsyncProcessor() {
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        if (this.f59054d.get() == f59053c) {
            dVar.cancel();
        } else {
            dVar.request(Long.MAX_VALUE);
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onNext(T t) {
        C17871a.m16931a((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f59054d.get() != f59053c) {
            this.f59056f = t;
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onError(Throwable th) {
        C17871a.m16931a(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AsyncSubscription<T>[] asyncSubscriptionArr = this.f59054d.get();
        AsyncSubscription<T>[] asyncSubscriptionArr2 = f59053c;
        if (asyncSubscriptionArr == asyncSubscriptionArr2) {
            C17793a.m17090a(th);
            return;
        }
        this.f59056f = null;
        this.f59055e = th;
        for (AsyncSubscription<T> asyncSubscription : this.f59054d.getAndSet(asyncSubscriptionArr2)) {
            asyncSubscription.onError(th);
        }
    }

    @Override // org.p551b.AbstractC20360c
    public void onComplete() {
        AsyncSubscription<T>[] asyncSubscriptionArr = this.f59054d.get();
        AsyncSubscription<T>[] asyncSubscriptionArr2 = f59053c;
        if (asyncSubscriptionArr != asyncSubscriptionArr2) {
            T t = this.f59056f;
            AsyncSubscription<T>[] andSet = this.f59054d.getAndSet(asyncSubscriptionArr2);
            int i = 0;
            if (t == null) {
                int length = andSet.length;
                while (i < length) {
                    andSet[i].onComplete();
                    i++;
                }
                return;
            }
            int length2 = andSet.length;
            while (i < length2) {
                andSet[i].complete(t);
                i++;
            }
        }
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: U */
    public boolean mo15816U() {
        return this.f59054d.get().length != 0;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: V */
    public boolean mo15815V() {
        return this.f59054d.get() == f59053c && this.f59055e != null;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    /* renamed from: W */
    public boolean mo15814W() {
        return this.f59054d.get() == f59053c && this.f59055e == null;
    }

    @Override // io.reactivex.processors.AbstractC18569a
    @AbstractC17759f
    /* renamed from: X */
    public Throwable mo15813X() {
        if (this.f59054d.get() == f59053c) {
            return this.f59055e;
        }
        return null;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super T> cVar) {
        AsyncSubscription<T> asyncSubscription = new AsyncSubscription<>(cVar, this);
        cVar.onSubscribe(asyncSubscription);
        if (!m15888a((AsyncSubscription) asyncSubscription)) {
            Throwable th = this.f59055e;
            if (th != null) {
                cVar.onError(th);
                return;
            }
            T t = this.f59056f;
            if (t != null) {
                asyncSubscription.complete(t);
            } else {
                asyncSubscription.onComplete();
            }
        } else if (asyncSubscription.isCancelled()) {
            m15886b((AsyncSubscription) asyncSubscription);
        }
    }

    /* renamed from: a */
    boolean m15888a(AsyncSubscription<T> asyncSubscription) {
        AsyncSubscription<T>[] asyncSubscriptionArr;
        AsyncSubscription<T>[] asyncSubscriptionArr2;
        do {
            asyncSubscriptionArr = this.f59054d.get();
            if (asyncSubscriptionArr == f59053c) {
                return false;
            }
            int length = asyncSubscriptionArr.length;
            asyncSubscriptionArr2 = new AsyncSubscription[length + 1];
            System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr2, 0, length);
            asyncSubscriptionArr2[length] = asyncSubscription;
        } while (!this.f59054d.compareAndSet(asyncSubscriptionArr, asyncSubscriptionArr2));
        return true;
    }

    /* renamed from: b */
    void m15886b(AsyncSubscription<T> asyncSubscription) {
        AsyncSubscription<T>[] asyncSubscriptionArr;
        AsyncSubscription<T>[] asyncSubscriptionArr2;
        do {
            asyncSubscriptionArr = this.f59054d.get();
            int length = asyncSubscriptionArr.length;
            if (length != 0) {
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (asyncSubscriptionArr[i2] == asyncSubscription) {
                        i = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        asyncSubscriptionArr2 = f59052b;
                    } else {
                        AsyncSubscription<T>[] asyncSubscriptionArr3 = new AsyncSubscription[length - 1];
                        System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr3, 0, i);
                        System.arraycopy(asyncSubscriptionArr, i + 1, asyncSubscriptionArr3, i, (length - i) - 1);
                        asyncSubscriptionArr2 = asyncSubscriptionArr3;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        } while (!this.f59054d.compareAndSet(asyncSubscriptionArr, asyncSubscriptionArr2));
    }

    /* renamed from: Y */
    public boolean m15890Y() {
        return this.f59054d.get() == f59053c && this.f59056f != null;
    }

    @AbstractC17759f
    /* renamed from: Z */
    public T m15889Z() {
        if (this.f59054d.get() == f59053c) {
            return this.f59056f;
        }
        return null;
    }

    @Deprecated
    /* renamed from: aa */
    public Object[] m15887aa() {
        T Z = m15889Z();
        return Z != null ? new Object[]{Z} : new Object[0];
    }

    @Deprecated
    /* renamed from: c */
    public T[] m15885c(T[] tArr) {
        T Z = m15889Z();
        if (Z == null) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length == 0) {
            tArr = (T[]) Arrays.copyOf(tArr, 1);
        }
        tArr[0] = Z;
        if (tArr.length != 1) {
            tArr[1] = null;
        }
        return tArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class AsyncSubscription<T> extends DeferredScalarSubscription<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        final AsyncProcessor<T> parent;

        AsyncSubscription(AbstractC20360c<? super T> cVar, AsyncProcessor<T> asyncProcessor) {
            super(cVar);
            this.parent = asyncProcessor;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.p551b.AbstractC20361d
        public void cancel() {
            if (super.tryCancel()) {
                this.parent.m15886b((AsyncSubscription) this);
            }
        }

        void onComplete() {
            if (!isCancelled()) {
                this.actual.onComplete();
            }
        }

        void onError(Throwable th) {
            if (isCancelled()) {
                C17793a.m17090a(th);
            } else {
                this.actual.onError(th);
            }
        }
    }
}
