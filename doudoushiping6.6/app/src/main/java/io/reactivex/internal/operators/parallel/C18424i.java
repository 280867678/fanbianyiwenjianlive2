package io.reactivex.internal.operators.parallel;

import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17783q;
import io.reactivex.p470e.C17793a;
import io.reactivex.parallel.AbstractC18562a;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.parallel.i */
/* loaded from: classes.dex */
public final class C18424i<T> extends AbstractC18562a<T> {

    /* renamed from: a */
    final AbstractC18562a<T> f58605a;

    /* renamed from: b */
    final AbstractC17773g<? super T> f58606b;

    /* renamed from: c */
    final AbstractC17773g<? super T> f58607c;

    /* renamed from: d */
    final AbstractC17773g<? super Throwable> f58608d;

    /* renamed from: e */
    final AbstractC17767a f58609e;

    /* renamed from: f */
    final AbstractC17767a f58610f;

    /* renamed from: g */
    final AbstractC17773g<? super AbstractC20361d> f58611g;

    /* renamed from: h */
    final AbstractC17783q f58612h;

    /* renamed from: i */
    final AbstractC17767a f58613i;

    public C18424i(AbstractC18562a<T> aVar, AbstractC17773g<? super T> gVar, AbstractC17773g<? super T> gVar2, AbstractC17773g<? super Throwable> gVar3, AbstractC17767a aVar2, AbstractC17767a aVar3, AbstractC17773g<? super AbstractC20361d> gVar4, AbstractC17783q qVar, AbstractC17767a aVar4) {
        this.f58605a = aVar;
        this.f58606b = (AbstractC17773g) C17871a.m16931a(gVar, "onNext is null");
        this.f58607c = (AbstractC17773g) C17871a.m16931a(gVar2, "onAfterNext is null");
        this.f58608d = (AbstractC17773g) C17871a.m16931a(gVar3, "onError is null");
        this.f58609e = (AbstractC17767a) C17871a.m16931a(aVar2, "onComplete is null");
        this.f58610f = (AbstractC17767a) C17871a.m16931a(aVar3, "onAfterTerminated is null");
        this.f58611g = (AbstractC17773g) C17871a.m16931a(gVar4, "onSubscribe is null");
        this.f58612h = (AbstractC17783q) C17871a.m16931a(qVar, "onRequest is null");
        this.f58613i = (AbstractC17767a) C17871a.m16931a(aVar4, "onCancel is null");
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public void mo15909a(AbstractC20360c<? super T>[] cVarArr) {
        if (m15900b(cVarArr)) {
            int length = cVarArr.length;
            AbstractC20360c<? super T>[] cVarArr2 = new AbstractC20360c[length];
            for (int i = 0; i < length; i++) {
                cVarArr2[i] = new C18425a(cVarArr[i], this);
            }
            this.f58605a.mo15909a(cVarArr2);
        }
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public int mo15940a() {
        return this.f58605a.mo15940a();
    }

    /* renamed from: io.reactivex.internal.operators.parallel.i$a */
    /* loaded from: classes.dex */
    static final class C18425a<T> implements AbstractC18541o<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super T> f58614a;

        /* renamed from: b */
        final C18424i<T> f58615b;

        /* renamed from: c */
        AbstractC20361d f58616c;

        /* renamed from: d */
        boolean f58617d;

        C18425a(AbstractC20360c<? super T> cVar, C18424i<T> iVar) {
            this.f58614a = cVar;
            this.f58615b = iVar;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            try {
                this.f58615b.f58612h.mo16942a(j);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
            this.f58616c.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            try {
                this.f58615b.f58613i.run();
            } catch (Throwable th) {
                C17797a.m17024b(th);
                C17793a.m17090a(th);
            }
            this.f58616c.cancel();
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58616c, dVar)) {
                this.f58616c = dVar;
                try {
                    this.f58615b.f58611g.accept(dVar);
                    this.f58614a.onSubscribe(this);
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    dVar.cancel();
                    this.f58614a.onSubscribe(EmptySubscription.INSTANCE);
                    onError(th);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f58617d) {
                try {
                    this.f58615b.f58606b.accept(t);
                    this.f58614a.onNext(t);
                    try {
                        this.f58615b.f58607c.accept(t);
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        onError(th);
                    }
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    onError(th2);
                }
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58617d) {
                C17793a.m17090a(th);
                return;
            }
            this.f58617d = true;
            try {
                this.f58615b.f58608d.accept(th);
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                th = new CompositeException(th, th2);
            }
            this.f58614a.onError(th);
            try {
                this.f58615b.f58610f.run();
            } catch (Throwable th3) {
                C17797a.m17024b(th3);
                C17793a.m17090a(th3);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58617d) {
                this.f58617d = true;
                try {
                    this.f58615b.f58609e.run();
                    this.f58614a.onComplete();
                    try {
                        this.f58615b.f58610f.run();
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        C17793a.m17090a(th);
                    }
                } catch (Throwable th2) {
                    C17797a.m17024b(th2);
                    this.f58614a.onError(th2);
                }
            }
        }
    }
}
