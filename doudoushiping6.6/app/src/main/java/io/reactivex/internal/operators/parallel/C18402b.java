package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p470e.C17793a;
import io.reactivex.parallel.AbstractC18562a;
import io.reactivex.parallel.ParallelFailureHandling;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* renamed from: io.reactivex.internal.operators.parallel.b */
/* loaded from: classes.dex */
public final class C18402b<T> extends AbstractC18562a<T> {

    /* renamed from: a */
    final AbstractC18562a<T> f58544a;

    /* renamed from: b */
    final AbstractC17773g<? super T> f58545b;

    /* renamed from: c */
    final AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> f58546c;

    public C18402b(AbstractC18562a<T> aVar, AbstractC17773g<? super T> gVar, AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
        this.f58544a = aVar;
        this.f58545b = gVar;
        this.f58546c = cVar;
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
                    cVarArr2[i] = new C18404a((AbstractC17817a) cVar, this.f58545b, this.f58546c);
                } else {
                    cVarArr2[i] = new C18405b(cVar, this.f58545b, this.f58546c);
                }
            }
            this.f58544a.mo15909a(cVarArr2);
        }
    }

    @Override // io.reactivex.parallel.AbstractC18562a
    /* renamed from: a */
    public int mo15940a() {
        return this.f58544a.mo15940a();
    }

    /* renamed from: io.reactivex.internal.operators.parallel.b$b */
    /* loaded from: classes.dex */
    static final class C18405b<T> implements AbstractC17817a<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC20360c<? super T> f58553a;

        /* renamed from: b */
        final AbstractC17773g<? super T> f58554b;

        /* renamed from: c */
        final AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> f58555c;

        /* renamed from: d */
        AbstractC20361d f58556d;

        /* renamed from: e */
        boolean f58557e;

        C18405b(AbstractC20360c<? super T> cVar, AbstractC17773g<? super T> gVar, AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> cVar2) {
            this.f58553a = cVar;
            this.f58554b = gVar;
            this.f58555c = cVar2;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f58556d.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f58556d.cancel();
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58556d, dVar)) {
                this.f58556d = dVar;
                this.f58553a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!tryOnNext(t)) {
                this.f58556d.request(1L);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
        @Override // io.reactivex.internal.p472a.AbstractC17817a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean tryOnNext(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f58557e
                r1 = 0
                if (r0 == 0) goto L6
                return r1
            L6:
                r2 = 0
            L8:
                r0 = 1
                io.reactivex.c.g<? super T> r4 = r9.f58554b     // Catch: java.lang.Throwable -> L14
                r4.accept(r10)     // Catch: java.lang.Throwable -> L14
                org.b.c<? super T> r1 = r9.f58553a
                r1.onNext(r10)
                return r0
            L14:
                r4 = move-exception
                io.reactivex.exceptions.C17797a.m17024b(r4)
                r5 = 2
                io.reactivex.c.c<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f58555c     // Catch: java.lang.Throwable -> L4b
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L4b
                java.lang.Object r6 = r6.apply(r7, r4)     // Catch: java.lang.Throwable -> L4b
                java.lang.String r7 = "The errorHandler returned a null item"
                java.lang.Object r6 = io.reactivex.internal.functions.C17871a.m16931a(r6, r7)     // Catch: java.lang.Throwable -> L4b
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch: java.lang.Throwable -> L4b
                int[] r7 = io.reactivex.internal.operators.parallel.C18402b.C184031.f58547a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r0) goto L8
                if (r6 == r5) goto L4a
                r10 = 3
                if (r6 == r10) goto L44
                r9.cancel()
                r9.onError(r4)
                return r1
            L44:
                r9.cancel()
                r9.onComplete()
            L4a:
                return r1
            L4b:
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.C18402b.C18405b.tryOnNext(java.lang.Object):boolean");
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58557e) {
                C17793a.m17090a(th);
                return;
            }
            this.f58557e = true;
            this.f58553a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58557e) {
                this.f58557e = true;
                this.f58553a.onComplete();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.parallel.b$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C184031 {

        /* renamed from: a */
        static final /* synthetic */ int[] f58547a = new int[ParallelFailureHandling.values().length];

        static {
            try {
                f58547a[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58547a[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58547a[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: io.reactivex.internal.operators.parallel.b$a */
    /* loaded from: classes.dex */
    static final class C18404a<T> implements AbstractC17817a<T>, AbstractC20361d {

        /* renamed from: a */
        final AbstractC17817a<? super T> f58548a;

        /* renamed from: b */
        final AbstractC17773g<? super T> f58549b;

        /* renamed from: c */
        final AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> f58550c;

        /* renamed from: d */
        AbstractC20361d f58551d;

        /* renamed from: e */
        boolean f58552e;

        C18404a(AbstractC17817a<? super T> aVar, AbstractC17773g<? super T> gVar, AbstractC17769c<? super Long, ? super Throwable, ParallelFailureHandling> cVar) {
            this.f58548a = aVar;
            this.f58549b = gVar;
            this.f58550c = cVar;
        }

        @Override // org.p551b.AbstractC20361d
        public void request(long j) {
            this.f58551d.request(j);
        }

        @Override // org.p551b.AbstractC20361d
        public void cancel() {
            this.f58551d.cancel();
        }

        @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
        public void onSubscribe(AbstractC20361d dVar) {
            if (SubscriptionHelper.validate(this.f58551d, dVar)) {
                this.f58551d = dVar;
                this.f58548a.onSubscribe(this);
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!tryOnNext(t) && !this.f58552e) {
                this.f58551d.request(1L);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
        @Override // io.reactivex.internal.p472a.AbstractC17817a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean tryOnNext(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f58552e
                r1 = 0
                if (r0 == 0) goto L6
                return r1
            L6:
                r2 = 0
            L8:
                io.reactivex.c.g<? super T> r0 = r9.f58549b     // Catch: java.lang.Throwable -> L14
                r0.accept(r10)     // Catch: java.lang.Throwable -> L14
                io.reactivex.internal.a.a<? super T> r0 = r9.f58548a
                boolean r10 = r0.tryOnNext(r10)
                return r10
            L14:
                r0 = move-exception
                io.reactivex.exceptions.C17797a.m17024b(r0)
                r4 = 1
                r5 = 2
                io.reactivex.c.c<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f58550c     // Catch: java.lang.Throwable -> L4c
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L4c
                java.lang.Object r6 = r6.apply(r7, r0)     // Catch: java.lang.Throwable -> L4c
                java.lang.String r7 = "The errorHandler returned a null item"
                java.lang.Object r6 = io.reactivex.internal.functions.C17871a.m16931a(r6, r7)     // Catch: java.lang.Throwable -> L4c
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch: java.lang.Throwable -> L4c
                int[] r7 = io.reactivex.internal.operators.parallel.C18402b.C184031.f58547a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r4) goto L8
                if (r6 == r5) goto L4b
                r10 = 3
                if (r6 == r10) goto L45
                r9.cancel()
                r9.onError(r0)
                return r1
            L45:
                r9.cancel()
                r9.onComplete()
            L4b:
                return r1
            L4c:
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.C18402b.C18404a.tryOnNext(java.lang.Object):boolean");
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            if (this.f58552e) {
                C17793a.m17090a(th);
                return;
            }
            this.f58552e = true;
            this.f58548a.onError(th);
        }

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            if (!this.f58552e) {
                this.f58552e = true;
                this.f58548a.onComplete();
            }
        }
    }
}
