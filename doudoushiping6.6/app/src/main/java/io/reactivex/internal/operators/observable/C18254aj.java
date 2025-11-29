package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.observers.AbstractC17874b;

/* renamed from: io.reactivex.internal.operators.observable.aj */
/* loaded from: classes3.dex */
public final class C18254aj<T> extends AbstractC18590z<T> {

    /* renamed from: a */
    final T[] f58097a;

    public C18254aj(T[] tArr) {
        this.f58097a = tArr;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        C18255a aVar = new C18255a(agVar, this.f58097a);
        agVar.onSubscribe(aVar);
        if (!aVar.f58101i) {
            aVar.m16722a();
        }
    }

    /* renamed from: io.reactivex.internal.operators.observable.aj$a */
    /* loaded from: classes.dex */
    static final class C18255a<T> extends AbstractC17874b<T> {

        /* renamed from: d */
        final AbstractC17742ag<? super T> f58098d;

        /* renamed from: g */
        final T[] f58099g;

        /* renamed from: h */
        int f58100h;

        /* renamed from: i */
        boolean f58101i;

        /* renamed from: j */
        volatile boolean f58102j;

        C18255a(AbstractC17742ag<? super T> agVar, T[] tArr) {
            this.f58098d = agVar;
            this.f58099g = tArr;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.f58101i = true;
            return 1;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public T poll() {
            int i = this.f58100h;
            T[] tArr = this.f58099g;
            if (i == tArr.length) {
                return null;
            }
            this.f58100h = i + 1;
            return (T) C17871a.m16931a((Object) tArr[i], "The array element is null");
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.f58100h == this.f58099g.length;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.f58100h = this.f58099g.length;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58102j = true;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58102j;
        }

        /* renamed from: a */
        void m16722a() {
            T[] tArr = this.f58099g;
            int length = tArr.length;
            for (int i = 0; i < length && !isDisposed(); i++) {
                T t = tArr[i];
                if (t == null) {
                    AbstractC17742ag<? super T> agVar = this.f58098d;
                    agVar.onError(new NullPointerException("The " + i + "th element is null"));
                    return;
                }
                this.f58098d.onNext(t);
            }
            if (!isDisposed()) {
                this.f58098d.onComplete();
            }
        }
    }
}
