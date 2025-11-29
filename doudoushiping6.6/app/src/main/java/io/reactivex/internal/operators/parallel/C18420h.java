package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import io.reactivex.parallel.AbstractC18562a;
import io.reactivex.parallel.ParallelFailureHandling;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.parallel.h */
/* loaded from: classes.dex */
public final class C18420h<T, R> extends AbstractC18562a<R> {

    /* renamed from: a */
    final AbstractC18562a<T> f58591a;

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends R> f58592b;

    /* renamed from: c */
    final AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> f58593c;

    public C18420h(AbstractC18562a<T> aVar, AbstractC17774h<? super T, ? extends R> hVar, AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
        this.f58591a = aVar;
        this.f58592b = hVar;
        this.f58593c = cVar;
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
                    cVarArr2[i] = new C18422a((AbstractC17817a) cVar, this.f58592b, this.f58593c);
                } else {
                    cVarArr2[i] = new C18423b(cVar, this.f58592b, this.f58593c);
                }
            }
            this.f58591a.mo15909a(cVarArr2);
        }
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public int mo15940a() {
        return this.f58591a.mo15940a();
    }

    /* renamed from: io.reactivex.internal.operators.parallel.h$b */
    /* loaded from: classes.dex */
    static final class C18423b<T, R> implements AbstractC17817a<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super R> f58600a;

        /* renamed from: b */
        final AbstractC17774h<? super T, ? extends R> f58601b;

        /* renamed from: c */
        final AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> f58602c;

        /* renamed from: d */
        AbstractC20361d f58603d;

        /* renamed from: e */
        boolean f58604e;

        C18423b(AbstractC20360c<? super R> cVar, AbstractC17774h<? super T, ? extends R> hVar, AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> cVar2) {
            this.f58600a = cVar;
            this.f58601b = hVar;
            this.f58602c = cVar2;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f58603d.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f58603d.cancel();
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58603d, dVar)) {
                this.f58603d = dVar;
                this.f58600a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!tryOnNext(t) && !this.f58604e) {
                this.f58603d.request(1L);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
        @Override // io.reactivex.internal.p472a.AbstractC17817a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean tryOnNext(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f58604e
                r1 = 0
                if (r0 == 0) goto L6
                return r1
            L6:
                r2 = 0
            L8:
                r0 = 1
                io.reactivex.c.h<? super T, ? extends R> r4 = r9.f58601b     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r4 = r4.apply(r10)     // Catch: java.lang.Throwable -> L1b
                java.lang.String r5 = "The mapper returned a null value"
                java.lang.Object r10 = io.reactivex.internal.functions.C17871a.m16931a(r4, r5)     // Catch: java.lang.Throwable -> L1b
                org.b.c<? super R> r1 = r9.f58600a
                r1.onNext(r10)
                return r0
            L1b:
                r4 = move-exception
                io.reactivex.exceptions.C17797a.m17024b(r4)
                r5 = 2
                io.reactivex.c.c<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f58602c     // Catch: java.lang.Throwable -> L52
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L52
                java.lang.Object r6 = r6.apply(r7, r4)     // Catch: java.lang.Throwable -> L52
                java.lang.String r7 = "The errorHandler returned a null item"
                java.lang.Object r6 = io.reactivex.internal.functions.C17871a.m16931a(r6, r7)     // Catch: java.lang.Throwable -> L52
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch: java.lang.Throwable -> L52
                int[] r7 = io.reactivex.internal.operators.parallel.C18420h.C184211.f58594a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r0) goto L8
                if (r6 == r5) goto L51
                r10 = 3
                if (r6 == r10) goto L4b
                r9.cancel()
                r9.onError(r4)
                return r1
            L4b:
                r9.cancel()
                r9.onComplete()
            L51:
                return r1
            L52:
                r10 = move-exception
                io.reactivex.exceptions.C17797a.m17024b(r10)
                r9.cancel()
                io.reactivex.exceptions.CompositeException r2 = new io.reactivex.exceptions.CompositeException
                java.lang.Throwable[] r3 = new java.lang.Throwable[r5]
                r3[r1] = r4
                r3[r0] = r10
                r2.<init>(r3)
                r9.onError(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.C18420h.C18423b.tryOnNext(java.lang.Object):boolean");
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58604e) {
                C17793a.m17090a(th);
                return;
            }
            this.f58604e = true;
            this.f58600a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58604e) {
                this.f58604e = true;
                this.f58600a.onComplete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.parallel.h$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C184211 {

        /* renamed from: a */
        static final /* synthetic */ int[] f58594a = new int[ParallelFailureHandling.values().length];

        static {
            try {
                f58594a[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58594a[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58594a[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.parallel.h$a */
    /* loaded from: classes.dex */
    static final class C18422a<T, R> implements AbstractC17817a<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC17817a<? super R> f58595a;

        /* renamed from: b */
        final AbstractC17774h<? super T, ? extends R> f58596b;

        /* renamed from: c */
        final AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> f58597c;

        /* renamed from: d */
        AbstractC20361d f58598d;

        /* renamed from: e */
        boolean f58599e;

        C18422a(AbstractC17817a<? super R> aVar, AbstractC17774h<? super T, ? extends R> hVar, AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
            this.f58595a = aVar;
            this.f58596b = hVar;
            this.f58597c = cVar;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f58598d.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f58598d.cancel();
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58598d, dVar)) {
                this.f58598d = dVar;
                this.f58595a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!tryOnNext(t) && !this.f58599e) {
                this.f58598d.request(1L);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
        @Override // io.reactivex.internal.p472a.AbstractC17817a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean tryOnNext(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f58599e
                r1 = 0
                if (r0 == 0) goto L6
                return r1
            L6:
                r2 = 0
            L8:
                io.reactivex.c.h<? super T, ? extends R> r0 = r9.f58596b     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r0 = r0.apply(r10)     // Catch: java.lang.Throwable -> L1b
                java.lang.String r4 = "The mapper returned a null value"
                java.lang.Object r10 = io.reactivex.internal.functions.C17871a.m16931a(r0, r4)     // Catch: java.lang.Throwable -> L1b
                io.reactivex.internal.a.a<? super R> r0 = r9.f58595a
                boolean r10 = r0.tryOnNext(r10)
                return r10
            L1b:
                r0 = move-exception
                io.reactivex.exceptions.C17797a.m17024b(r0)
                r4 = 1
                r5 = 2
                io.reactivex.c.c<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f58597c     // Catch: java.lang.Throwable -> L53
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L53
                java.lang.Object r6 = r6.apply(r7, r0)     // Catch: java.lang.Throwable -> L53
                java.lang.String r7 = "The errorHandler returned a null item"
                java.lang.Object r6 = io.reactivex.internal.functions.C17871a.m16931a(r6, r7)     // Catch: java.lang.Throwable -> L53
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch: java.lang.Throwable -> L53
                int[] r7 = io.reactivex.internal.operators.parallel.C18420h.C184211.f58594a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r4) goto L8
                if (r6 == r5) goto L52
                r10 = 3
                if (r6 == r10) goto L4c
                r9.cancel()
                r9.onError(r0)
                return r1
            L4c:
                r9.cancel()
                r9.onComplete()
            L52:
                return r1
            L53:
                r10 = move-exception
                io.reactivex.exceptions.C17797a.m17024b(r10)
                r9.cancel()
                io.reactivex.exceptions.CompositeException r2 = new io.reactivex.exceptions.CompositeException
                java.lang.Throwable[] r3 = new java.lang.Throwable[r5]
                r3[r1] = r0
                r3[r4] = r10
                r2.<init>(r3)
                r9.onError(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.C18420h.C18422a.tryOnNext(java.lang.Object):boolean");
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58599e) {
                C17793a.m17090a(th);
                return;
            }
            this.f58599e = true;
            this.f58595a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58599e) {
                this.f58599e = true;
                this.f58595a.onComplete();
            }
        }
    }
}
