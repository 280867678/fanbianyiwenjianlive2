package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.p470e.C17793a;
import java.util.NoSuchElementException;

/* renamed from: io.reactivex.internal.operators.observable.ac */
/* loaded from: classes.dex */
public final class C18242ac<T> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final long f58063b;

    /* renamed from: c */
    final T f58064c;

    /* renamed from: d */
    final boolean f58065d;

    public C18242ac(AbstractC17740ae<T> aeVar, long j, T t, boolean z) {
        super(aeVar);
        this.f58063b = j;
        this.f58064c = t;
        this.f58065d = z;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18243a(agVar, this.f58063b, this.f58064c, this.f58065d));
    }

    /* renamed from: io.reactivex.internal.operators.observable.ac$a */
    /* loaded from: classes.dex */
    static final class C18243a<T> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58066a;

        /* renamed from: b */
        final long f58067b;

        /* renamed from: c */
        final T f58068c;

        /* renamed from: d */
        final boolean f58069d;

        /* renamed from: e */
        AbstractC17789b f58070e;

        /* renamed from: f */
        long f58071f;

        /* renamed from: g */
        boolean f58072g;

        C18243a(AbstractC17742ag<? super T> agVar, long j, T t, boolean z) {
            this.f58066a = agVar;
            this.f58067b = j;
            this.f58068c = t;
            this.f58069d = z;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58070e, bVar)) {
                this.f58070e = bVar;
                this.f58066a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58070e.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58070e.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58072g) {
                long j = this.f58071f;
                if (j == this.f58067b) {
                    this.f58072g = true;
                    this.f58070e.dispose();
                    this.f58066a.onNext(t);
                    this.f58066a.onComplete();
                    return;
                }
                this.f58071f = j + 1;
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            if (this.f58072g) {
                C17793a.m17090a(th);
                return;
            }
            this.f58072g = true;
            this.f58066a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58072g) {
                this.f58072g = true;
                T t = this.f58068c;
                if (t != null || !this.f58069d) {
                    if (t != null) {
                        this.f58066a.onNext(t);
                    }
                    this.f58066a.onComplete();
                    return;
                }
                this.f58066a.onError(new NoSuchElementException());
            }
        }
    }
}
