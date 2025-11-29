package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.Callable;

/* renamed from: io.reactivex.internal.operators.observable.ay */
/* loaded from: classes3.dex */
public final class C18279ay<T, R> extends AbstractC18238a<T, AbstractC17740ae<? extends R>> {

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> f58149b;

    /* renamed from: c */
    final AbstractC17774h<? super Throwable, ? extends AbstractC17740ae<? extends R>> f58150c;

    /* renamed from: d */
    final Callable<? extends AbstractC17740ae<? extends R>> f58151d;

    public C18279ay(AbstractC17740ae<T> aeVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, AbstractC17774h<? super Throwable, ? extends AbstractC17740ae<? extends R>> hVar2, Callable<? extends AbstractC17740ae<? extends R>> callable) {
        super(aeVar);
        this.f58149b = hVar;
        this.f58150c = hVar2;
        this.f58151d = callable;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super AbstractC17740ae<? extends R>> agVar) {
        this.f58049a.subscribe(new C18280a(agVar, this.f58149b, this.f58150c, this.f58151d));
    }

    /* renamed from: io.reactivex.internal.operators.observable.ay$a */
    /* loaded from: classes.dex */
    static final class C18280a<T, R> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super AbstractC17740ae<? extends R>> f58152a;

        /* renamed from: b */
        final AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> f58153b;

        /* renamed from: c */
        final AbstractC17774h<? super Throwable, ? extends AbstractC17740ae<? extends R>> f58154c;

        /* renamed from: d */
        final Callable<? extends AbstractC17740ae<? extends R>> f58155d;

        /* renamed from: e */
        AbstractC17789b f58156e;

        C18280a(AbstractC17742ag<? super AbstractC17740ae<? extends R>> agVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends R>> hVar, AbstractC17774h<? super Throwable, ? extends AbstractC17740ae<? extends R>> hVar2, Callable<? extends AbstractC17740ae<? extends R>> callable) {
            this.f58152a = agVar;
            this.f58153b = hVar;
            this.f58154c = hVar2;
            this.f58155d = callable;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58156e, bVar)) {
                this.f58156e = bVar;
                this.f58152a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58156e.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58156e.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            try {
                this.f58152a.onNext((AbstractC17740ae) C17871a.m16931a(this.f58153b.apply(t), "The onNext ObservableSource returned is null"));
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f58152a.onError(th);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            try {
                this.f58152a.onNext((AbstractC17740ae) C17871a.m16931a(this.f58154c.apply(th), "The onError ObservableSource returned is null"));
                this.f58152a.onComplete();
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.f58152a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            try {
                this.f58152a.onNext((AbstractC17740ae) C17871a.m16931a(this.f58155d.call(), "The onComplete ObservableSource returned is null"));
                this.f58152a.onComplete();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f58152a.onError(th);
            }
        }
    }
}
