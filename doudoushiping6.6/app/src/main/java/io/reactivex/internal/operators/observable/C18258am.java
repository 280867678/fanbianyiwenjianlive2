package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.AbstractC17874b;
import java.util.Iterator;

/* renamed from: io.reactivex.internal.operators.observable.am */
/* loaded from: classes3.dex */
public final class C18258am<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    final Iterable<? extends T> f58107a;

    public C18258am(Iterable<? extends T> iterable) {
        this.f58107a = iterable;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        try {
            Iterator<? extends T> it2 = this.f58107a.iterator();
            try {
                if (!it2.hasNext()) {
                    EmptyDisposable.complete(agVar);
                    return;
                }
                C18259a aVar = new C18259a(agVar, it2);
                agVar.onSubscribe(aVar);
                if (!aVar.f58111i) {
                    aVar.m16721a();
                }
            } catch (Throwable th) {
                C17797a.m17024b(th);
                EmptyDisposable.error(th, agVar);
            }
        } catch (Throwable th2) {
            C17797a.m17024b(th2);
            EmptyDisposable.error(th2, agVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.am$a */
    /* loaded from: classes.dex */
    static final class C18259a<T> extends AbstractC17874b<T> {

        /* renamed from: d */
        final AbstractC17742ag<? super T> f58108d;

        /* renamed from: g */
        final Iterator<? extends T> f58109g;

        /* renamed from: h */
        volatile boolean f58110h;

        /* renamed from: i */
        boolean f58111i;

        /* renamed from: j */
        boolean f58112j;

        /* renamed from: k */
        boolean f58113k;

        C18259a(AbstractC17742ag<? super T> agVar, Iterator<? extends T> it2) {
            this.f58108d = agVar;
            this.f58109g = it2;
        }

        /* renamed from: a */
        void m16721a() {
            while (!isDisposed()) {
                try {
                    this.f58108d.onNext(C17871a.m16931a((Object) this.f58109g.next(), "The iterator returned a null value"));
                    if (!isDisposed()) {
                        try {
                            if (!this.f58109g.hasNext()) {
                                if (!isDisposed()) {
                                    this.f58108d.onComplete();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            C17797a.m17024b(th);
                            this.f58108d.onError(th);
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    this.f58108d.onError(th2);
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.f58111i = true;
            return 1;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() {
            if (this.f58112j) {
                return null;
            }
            if (!this.f58113k) {
                this.f58113k = true;
            } else if (!this.f58109g.hasNext()) {
                this.f58112j = true;
                return null;
            }
            return (T) C17871a.m16931a((Object) this.f58109g.next(), "The iterator returned a null value");
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.f58112j;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.f58112j = true;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58110h = true;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58110h;
        }
    }
}
