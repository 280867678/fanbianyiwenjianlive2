package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;
import io.reactivex.parallel.AbstractC18562a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.parallel.c */
/* loaded from: classes.dex */
public final class C18406c<T> extends AbstractC18562a<T> {

    /* renamed from: a */
    final AbstractC18562a<T> f58558a;

    /* renamed from: b */
    final AbstractC17784r<? super T> f58559b;

    public C18406c(AbstractC18562a<T> aVar, AbstractC17784r<? super T> rVar) {
        this.f58558a = aVar;
        this.f58559b = rVar;
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public void mo15909a(AbstractC20360c<? super T>[] cVarArr) {
        if (m15900b(cVarArr)) {
            int length = cVarArr.length;
            AbstractC20360c<? super T>[] cVarArr2 = new AbstractC20360c[length];
            for (int i = 0; i < length; i++) {
                AbstractC20360c<? super T> cVar = cVarArr[i];
                if (cVar instanceof AbstractC17817a) {
                    cVarArr2[i] = new C18408b((AbstractC17817a) cVar, this.f58559b);
                } else {
                    cVarArr2[i] = new C18409c(cVar, this.f58559b);
                }
            }
            this.f58558a.mo15909a(cVarArr2);
        }
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public int mo15940a() {
        return this.f58558a.mo15940a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.parallel.c$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC18407a<T> implements AbstractC17817a<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC17784r<? super T> f58560a;

        /* renamed from: b */
        AbstractC20361d f58561b;

        /* renamed from: c */
        boolean f58562c;

        AbstractC18407a(AbstractC17784r<? super T> rVar) {
            this.f58560a = rVar;
        }

        @Override // org.p551b.AbstractC20361d
        public final void request(long j) {
            this.f58561b.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public final void cancel() {
            this.f58561b.cancel();
        }

        @Override // org.p551b.AbstractC20360c
        public final void onNext(T t) {
            if (!tryOnNext(t) && !this.f58562c) {
                this.f58561b.request(1L);
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.parallel.c$c */
    /* loaded from: classes.dex */
    static final class C18409c<T> extends AbstractC18407a<T> {

        /* renamed from: d */
        final AbstractC20360c<? super T> f58564d;

        C18409c(AbstractC20360c<? super T> cVar, AbstractC17784r<? super T> rVar) {
            super(rVar);
            this.f58564d = cVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58561b, dVar)) {
                this.f58561b = dVar;
                this.f58564d.onSubscribe(this);
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17817a
        public boolean tryOnNext(T t) {
            if (!this.f58562c) {
                try {
                    if (this.f58560a.test(t)) {
                        this.f58564d.onNext(t);
                        return true;
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    cancel();
                    onError(th);
                }
            }
            return false;
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58562c) {
                C17793a.m17090a(th);
                return;
            }
            this.f58562c = true;
            this.f58564d.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58562c) {
                this.f58562c = true;
                this.f58564d.onComplete();
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.parallel.c$b */
    /* loaded from: classes.dex */
    static final class C18408b<T> extends AbstractC18407a<T> {

        /* renamed from: d */
        final AbstractC17817a<? super T> f58563d;

        C18408b(AbstractC17817a<? super T> aVar, AbstractC17784r<? super T> rVar) {
            super(rVar);
            this.f58563d = aVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58561b, dVar)) {
                this.f58561b = dVar;
                this.f58563d.onSubscribe(this);
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17817a
        public boolean tryOnNext(T t) {
            if (!this.f58562c) {
                try {
                    if (this.f58560a.test(t)) {
                        return this.f58563d.tryOnNext(t);
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    cancel();
                    onError(th);
                }
            }
            return false;
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58562c) {
                C17793a.m17090a(th);
                return;
            }
            this.f58562c = true;
            this.f58563d.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58562c) {
                this.f58562c = true;
                this.f58563d.onComplete();
            }
        }
    }
}
