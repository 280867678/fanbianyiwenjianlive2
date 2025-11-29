package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.C18526g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableWithLatestFromMany<T, R> extends AbstractC17985a<T, R> {
    @AbstractC17759f

    /* renamed from: c */
    final AbstractC20359b<?>[] f57078c;
    @AbstractC17759f

    /* renamed from: d */
    final Iterable<? extends AbstractC20359b<?>> f57079d;

    /* renamed from: e */
    final AbstractC17774h<? super Object[], R> f57080e;

    public FlowableWithLatestFromMany(@AbstractC17758e AbstractC18536j<T> jVar, @AbstractC17758e AbstractC20359b<?>[] bVarArr, AbstractC17774h<? super Object[], R> hVar) {
        super(jVar);
        this.f57078c = bVarArr;
        this.f57079d = null;
        this.f57080e = hVar;
    }

    public FlowableWithLatestFromMany(@AbstractC17758e AbstractC18536j<T> jVar, @AbstractC17758e Iterable<? extends AbstractC20359b<?>> iterable, @AbstractC17758e AbstractC17774h<? super Object[], R> hVar) {
        super(jVar);
        this.f57078c = null;
        this.f57079d = iterable;
        this.f57080e = hVar;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        int i;
        AbstractC20359b<?>[] bVarArr = this.f57078c;
        if (bVarArr == null) {
            bVarArr = new AbstractC20359b[8];
            try {
                i = 0;
                for (AbstractC20359b<?> bVar : this.f57079d) {
                    if (i == bVarArr.length) {
                        bVarArr = (AbstractC20359b[]) Arrays.copyOf(bVarArr, (i >> 1) + i);
                    }
                    i++;
                    bVarArr[i] = bVar;
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                EmptySubscription.error(th, cVar);
                return;
            }
        } else {
            i = bVarArr.length;
        }
        if (i == 0) {
            new C18011aq(this.f57088b, new C17984a()).mo15812d((AbstractC20360c) cVar);
            return;
        }
        WithLatestFromSubscriber withLatestFromSubscriber = new WithLatestFromSubscriber(cVar, this.f57080e, i);
        cVar.onSubscribe(withLatestFromSubscriber);
        withLatestFromSubscriber.subscribe(bVarArr, i);
        this.f57088b.m16385a((AbstractC18541o) withLatestFromSubscriber);
    }

    /* loaded from: classes.dex */
    static final class WithLatestFromSubscriber<T, R> extends AtomicInteger implements AbstractC17817a<T>, AbstractC20361d {
        private static final long serialVersionUID = 1577321883966341961L;
        final AbstractC20360c<? super R> actual;
        final AbstractC17774h<? super Object[], R> combiner;
        volatile boolean done;
        final AtomicThrowable error;
        final AtomicLong requested;

        /* renamed from: s */
        final AtomicReference<AbstractC20361d> f57081s;
        final WithLatestInnerSubscriber[] subscribers;
        final AtomicReferenceArray<Object> values;

        WithLatestFromSubscriber(AbstractC20360c<? super R> cVar, AbstractC17774h<? super Object[], R> hVar, int i) {
            this.actual = cVar;
            this.combiner = hVar;
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = new WithLatestInnerSubscriber[i];
            for (int i2 = 0; i2 < i; i2++) {
                withLatestInnerSubscriberArr[i2] = new WithLatestInnerSubscriber(this, i2);
            }
            this.subscribers = withLatestInnerSubscriberArr;
            this.values = new AtomicReferenceArray<>(i);
            this.f57081s = new AtomicReference<>();
            this.requested = new AtomicLong();
            this.error = new AtomicThrowable();
        }

        void subscribe(AbstractC20359b<?>[] bVarArr, int i) {
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = this.subscribers;
            AtomicReference<AbstractC20361d> atomicReference = this.f57081s;
            for (int i2 = 0; i2 < i && !SubscriptionHelper.isCancelled(atomicReference.get()); i2++) {
                bVarArr[i2].subscribe(withLatestInnerSubscriberArr[i2]);
            }
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.deferredSetOnce(this.f57081s, this.requested, dVar);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!tryOnNext(t) && !this.done) {
                this.f57081s.get().request(1L);
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17817a
        public boolean tryOnNext(T t) {
            if (this.done) {
                return false;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.values;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            objArr[0] = t;
            int i = 0;
            while (i < length) {
                Object obj = atomicReferenceArray.get(i);
                if (obj == null) {
                    return false;
                }
                i++;
                objArr[i] = obj;
            }
            try {
                C18526g.m16559a(this.actual, C17871a.m16931a(this.combiner.apply(objArr), "The combiner returned a null value"), this, this.error);
                return true;
            } catch (Throwable th) {
                C17797a.m17024b(th);
                cancel();
                onError(th);
                return false;
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.done) {
                C17793a.m17090a(th);
                return;
            }
            this.done = true;
            cancelAllBut(-1);
            C18526g.m16558a((AbstractC20360c<?>) this.actual, th, (AtomicInteger) this, this.error);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.done) {
                this.done = true;
                cancelAllBut(-1);
                C18526g.m16557a(this.actual, this, this.error);
            }
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this.f57081s, this.requested, j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            SubscriptionHelper.cancel(this.f57081s);
            for (WithLatestInnerSubscriber withLatestInnerSubscriber : this.subscribers) {
                withLatestInnerSubscriber.dispose();
            }
        }

        void innerNext(int i, Object obj) {
            this.values.set(i, obj);
        }

        void innerError(int i, Throwable th) {
            this.done = true;
            SubscriptionHelper.cancel(this.f57081s);
            cancelAllBut(i);
            C18526g.m16558a((AbstractC20360c<?>) this.actual, th, (AtomicInteger) this, this.error);
        }

        void innerComplete(int i, boolean z) {
            if (!z) {
                this.done = true;
                SubscriptionHelper.cancel(this.f57081s);
                cancelAllBut(i);
                C18526g.m16557a(this.actual, this, this.error);
            }
        }

        void cancelAllBut(int i) {
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = this.subscribers;
            for (int i2 = 0; i2 < withLatestInnerSubscriberArr.length; i2++) {
                if (i2 != i) {
                    withLatestInnerSubscriberArr[i2].dispose();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class WithLatestInnerSubscriber extends AtomicReference<AbstractC20361d> implements AbstractC18541o<Object> {
        private static final long serialVersionUID = 3256684027868224024L;
        boolean hasValue;
        final int index;
        final WithLatestFromSubscriber<?, ?> parent;

        WithLatestInnerSubscriber(WithLatestFromSubscriber<?, ?> withLatestFromSubscriber, int i) {
            this.parent = withLatestFromSubscriber;
            this.index = i;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            SubscriptionHelper.setOnce(this, dVar, Long.MAX_VALUE);
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(Object obj) {
            if (!this.hasValue) {
                this.hasValue = true;
            }
            this.parent.innerNext(this.index, obj);
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            this.parent.innerError(this.index, th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            this.parent.innerComplete(this.index, this.hasValue);
        }

        void dispose() {
            SubscriptionHelper.cancel(this);
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.FlowableWithLatestFromMany$a */
    /* loaded from: classes.dex */
    final class C17984a implements AbstractC17774h<T, R> {
        C17984a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.p468c.AbstractC17774h
        public R apply(T t) throws Exception {
            return (R) C17871a.m16931a(FlowableWithLatestFromMany.this.f57080e.apply(new Object[]{t}), "The combiner returned a null value");
        }
    }
}
