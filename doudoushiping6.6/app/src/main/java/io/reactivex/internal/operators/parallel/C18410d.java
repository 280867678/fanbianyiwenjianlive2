package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17784r;
import io.reactivex.p470e.C17793a;
import io.reactivex.parallel.AbstractC18562a;
import io.reactivex.parallel.ParallelFailureHandling;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.parallel.d */
/* loaded from: classes.dex */
public final class C18410d<T> extends AbstractC18562a<T> {

    /* renamed from: a */
    final AbstractC18562a<T> f58565a;

    /* renamed from: b */
    final AbstractC17784r<? super T> f58566b;

    /* renamed from: c */
    final AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> f58567c;

    public C18410d(AbstractC18562a<T> aVar, AbstractC17784r<? super T> rVar, AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
        this.f58565a = aVar;
        this.f58566b = rVar;
        this.f58567c = cVar;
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
                    cVarArr2[i] = new C18413b((AbstractC17817a) cVar, this.f58566b, this.f58567c);
                } else {
                    cVarArr2[i] = new C18414c(cVar, this.f58566b, this.f58567c);
                }
            }
            this.f58565a.mo15909a(cVarArr2);
        }
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public int mo15940a() {
        return this.f58565a.mo15940a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.parallel.d$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC18412a<T> implements AbstractC17817a<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC17784r<? super T> f58569a;

        /* renamed from: b */
        final AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> f58570b;

        /* renamed from: c */
        AbstractC20361d f58571c;

        /* renamed from: d */
        boolean f58572d;

        AbstractC18412a(AbstractC17784r<? super T> rVar, AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
            this.f58569a = rVar;
            this.f58570b = cVar;
        }

        @Override // org.p551b.AbstractC20361d
        public final void request(long j) {
            this.f58571c.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public final void cancel() {
            this.f58571c.cancel();
        }

        @Override // org.p551b.AbstractC20360c
        public final void onNext(T t) {
            if (!tryOnNext(t) && !this.f58572d) {
                this.f58571c.request(1L);
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.parallel.d$c */
    /* loaded from: classes.dex */
    static final class C18414c<T> extends AbstractC18412a<T> {

        /* renamed from: e */
        final AbstractC20360c<? super T> f58574e;

        C18414c(AbstractC20360c<? super T> cVar, AbstractC17784r<? super T> rVar, AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> cVar2) {
            super(rVar, cVar2);
            this.f58574e = cVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58571c, dVar)) {
                this.f58571c = dVar;
                this.f58574e.onSubscribe(this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
        @Override // io.reactivex.internal.p472a.AbstractC17817a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean tryOnNext(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f58572d
                r1 = 0
                if (r0 != 0) goto L63
                r2 = 0
            L7:
                r0 = 1
                io.reactivex.c.r<? super T> r4 = r9.f58569a     // Catch: java.lang.Throwable -> L17
                boolean r2 = r4.test(r10)     // Catch: java.lang.Throwable -> L17
                if (r2 == 0) goto L16
                org.b.c<? super T> r1 = r9.f58574e
                r1.onNext(r10)
                return r0
            L16:
                return r1
            L17:
                r4 = move-exception
                io.reactivex.exceptions.C17797a.m17024b(r4)
                r5 = 2
                io.reactivex.c.c<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f58570b     // Catch: java.lang.Throwable -> L4e
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L4e
                java.lang.Object r6 = r6.apply(r7, r4)     // Catch: java.lang.Throwable -> L4e
                java.lang.String r7 = "The errorHandler returned a null item"
                java.lang.Object r6 = io.reactivex.internal.functions.C17871a.m16931a(r6, r7)     // Catch: java.lang.Throwable -> L4e
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch: java.lang.Throwable -> L4e
                int[] r7 = io.reactivex.internal.operators.parallel.C18410d.C184111.f58568a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r0) goto L7
                if (r6 == r5) goto L4d
                r10 = 3
                if (r6 == r10) goto L47
                r9.cancel()
                r9.onError(r4)
                return r1
            L47:
                r9.cancel()
                r9.onComplete()
            L4d:
                return r1
            L4e:
                r10 = move-exception
                io.reactivex.exceptions.C17797a.m17024b(r10)
                r9.cancel()
                io.reactivex.exceptions.CompositeException r2 = new io.reactivex.exceptions.CompositeException
                java.lang.Throwable[] r3 = new java.lang.Throwable[r5]
                r3[r1] = r4
                r3[r0] = r10
                r2.<init>(r3)
                r9.onError(r2)
            L63:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.C18410d.C18414c.tryOnNext(java.lang.Object):boolean");
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58572d) {
                C17793a.m17090a(th);
                return;
            }
            this.f58572d = true;
            this.f58574e.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58572d) {
                this.f58572d = true;
                this.f58574e.onComplete();
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.parallel.d$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C184111 {

        /* renamed from: a */
        static final /* synthetic */ int[] f58568a = new int[ParallelFailureHandling.values().length];

        static {
            try {
                f58568a[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58568a[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58568a[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.parallel.d$b */
    /* loaded from: classes.dex */
    static final class C18413b<T> extends AbstractC18412a<T> {

        /* renamed from: e */
        final AbstractC17817a<? super T> f58573e;

        C18413b(AbstractC17817a<? super T> aVar, AbstractC17784r<? super T> rVar, AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
            super(rVar, cVar);
            this.f58573e = aVar;
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58571c, dVar)) {
                this.f58571c = dVar;
                this.f58573e.onSubscribe(this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
        @Override // io.reactivex.internal.p472a.AbstractC17817a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean tryOnNext(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f58572d
                r1 = 0
                if (r0 != 0) goto L67
                r2 = 0
            L7:
                r0 = 1
                io.reactivex.c.r<? super T> r4 = r9.f58569a     // Catch: java.lang.Throwable -> L1b
                boolean r2 = r4.test(r10)     // Catch: java.lang.Throwable -> L1b
                if (r2 == 0) goto L19
                io.reactivex.internal.a.a<? super T> r2 = r9.f58573e
                boolean r10 = r2.tryOnNext(r10)
                if (r10 == 0) goto L19
                goto L1a
            L19:
                r0 = 0
            L1a:
                return r0
            L1b:
                r4 = move-exception
                io.reactivex.exceptions.C17797a.m17024b(r4)
                r5 = 2
                io.reactivex.c.c<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f58570b     // Catch: java.lang.Throwable -> L52
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L52
                java.lang.Object r6 = r6.apply(r7, r4)     // Catch: java.lang.Throwable -> L52
                java.lang.String r7 = "The errorHandler returned a null item"
                java.lang.Object r6 = io.reactivex.internal.functions.C17871a.m16931a(r6, r7)     // Catch: java.lang.Throwable -> L52
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch: java.lang.Throwable -> L52
                int[] r7 = io.reactivex.internal.operators.parallel.C18410d.C184111.f58568a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r0) goto L7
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
            L67:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.C18410d.C18413b.tryOnNext(java.lang.Object):boolean");
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58572d) {
                C17793a.m17090a(th);
                return;
            }
            this.f58572d = true;
            this.f58573e.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58572d) {
                this.f58572d = true;
                this.f58573e.onComplete();
            }
        }
    }
}
