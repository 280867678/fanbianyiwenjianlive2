package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC18541o;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p470e.C17793a;
import java.util.NoSuchElementException;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.single.n */
/* loaded from: classes.dex */
public final class C18456n<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC20359b<? extends T> f58757a;

    public C18456n(AbstractC20359b<? extends T> bVar) {
        this.f58757a = bVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        this.f58757a.subscribe(new C18457a(alVar));
    }

    /* renamed from: io.reactivex.internal.operators.single.n$a */
    /* loaded from: classes.dex */
    static final class C18457a<T> implements AbstractC17789b, AbstractC18541o<T> {

        /* renamed from: a */
        final AbstractC17751al<? super T> f58758a;

        /* renamed from: b */
        AbstractC20361d f58759b;

        /* renamed from: c */
        T f58760c;

        /* renamed from: d */
        boolean f58761d;

        /* renamed from: e */
        volatile boolean f58762e;

        C18457a(AbstractC17751al<? super T> alVar) {
            this.f58758a = alVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58759b, dVar)) {
                this.f58759b = dVar;
                this.f58758a.onSubscribe(this);
                dVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f58761d) {
                if (this.f58760c != null) {
                    this.f58759b.cancel();
                    this.f58761d = true;
                    this.f58760c = null;
                    this.f58758a.onError(new IndexOutOfBoundsException("Too many elements in the Publisher"));
                    return;
                }
                this.f58760c = t;
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58761d) {
                C17793a.m17090a(th);
                return;
            }
            this.f58761d = true;
            this.f58760c = null;
            this.f58758a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58761d) {
                this.f58761d = true;
                T t = this.f58760c;
                this.f58760c = null;
                if (t == null) {
                    this.f58758a.onError(new NoSuchElementException("The source Publisher is empty"));
                } else {
                    this.f58758a.onSuccess(t);
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58762e;
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58762e = true;
            this.f58759b.cancel();
        }
    }
}
