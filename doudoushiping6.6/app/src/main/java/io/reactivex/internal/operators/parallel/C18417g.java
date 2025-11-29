package io.reactivex.internal.operators.parallel;

import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import io.reactivex.parallel.AbstractC18562a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.parallel.g */
/* loaded from: classes.dex */
public final class C18417g<T, R> extends AbstractC18562a<R> {

    /* renamed from: a */
    final AbstractC18562a<T> f58581a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends R> f58582b;

    public C18417g(AbstractC18562a<T> aVar, AbstractC17774h<? super T, ? extends R> hVar) {
        this.f58581a = aVar;
        this.f58582b = hVar;
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public void mo15909a(AbstractC20360c<? super R>[] cVarArr) {
        if (m15900b(cVarArr)) {
            int length = cVarArr.length;
            AbstractC20360c<? super T>[] cVarArr2 = new AbstractC20360c[length];
            for (int i = 0; i < length; i++) {
                AbstractC20360c<? super R> cVar = cVarArr[i];
                if (cVar instanceof AbstractC17817a) {
                    cVarArr2[i] = new C18418a((AbstractC17817a) cVar, this.f58582b);
                } else {
                    cVarArr2[i] = new C18419b(cVar, this.f58582b);
                }
            }
            this.f58581a.mo15909a(cVarArr2);
        }
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public int mo15940a() {
        return this.f58581a.mo15940a();
    }

    /* renamed from: io.reactivex.internal.operators.parallel.g$b */
    /* loaded from: classes.dex */
    static final class C18419b<T, R> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super R> f58587a;

        /* renamed from: b */
        final AbstractC17774h<? super T, ? extends R> f58588b;

        /* renamed from: c */
        AbstractC20361d f58589c;

        /* renamed from: d */
        boolean f58590d;

        C18419b(AbstractC20360c<? super R> cVar, AbstractC17774h<? super T, ? extends R> hVar) {
            this.f58587a = cVar;
            this.f58588b = hVar;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f58589c.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f58589c.cancel();
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58589c, dVar)) {
                this.f58589c = dVar;
                this.f58587a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f58590d) {
                try {
                    this.f58587a.onNext(C17871a.m16931a(this.f58588b.apply(t), "The mapper returned a null value"));
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    cancel();
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58590d) {
                C17793a.m17090a(th);
                return;
            }
            this.f58590d = true;
            this.f58587a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58590d) {
                this.f58590d = true;
                this.f58587a.onComplete();
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.parallel.g$a */
    /* loaded from: classes.dex */
    static final class C18418a<T, R> implements AbstractC17817a<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC17817a<? super R> f58583a;

        /* renamed from: b */
        final AbstractC17774h<? super T, ? extends R> f58584b;

        /* renamed from: c */
        AbstractC20361d f58585c;

        /* renamed from: d */
        boolean f58586d;

        C18418a(AbstractC17817a<? super R> aVar, AbstractC17774h<? super T, ? extends R> hVar) {
            this.f58583a = aVar;
            this.f58584b = hVar;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f58585c.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f58585c.cancel();
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58585c, dVar)) {
                this.f58585c = dVar;
                this.f58583a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f58586d) {
                try {
                    this.f58583a.onNext(C17871a.m16931a(this.f58584b.apply(t), "The mapper returned a null value"));
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    cancel();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17817a
        public boolean tryOnNext(T t) {
            if (this.f58586d) {
                return false;
            }
            try {
                return this.f58583a.tryOnNext(C17871a.m16931a(this.f58584b.apply(t), "The mapper returned a null value"));
            } catch (Throwable th) {
                C17797a.m17024b(th);
                cancel();
                onError(th);
                return false;
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58586d) {
                C17793a.m17090a(th);
                return;
            }
            this.f58586d = true;
            this.f58583a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58586d) {
                this.f58586d = true;
                this.f58583a.onComplete();
            }
        }
    }
}
