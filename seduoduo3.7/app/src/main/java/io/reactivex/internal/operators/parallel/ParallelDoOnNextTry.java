package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ParallelDoOnNextTry<T> extends ParallelFlowable<T> {

    /* renamed from: a */
    public final ParallelFlowable<T> f39194a;

    /* renamed from: b */
    public final Consumer<? super T> f39195b;

    /* renamed from: c */
    public final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> f39196c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.parallel.ParallelDoOnNextTry$1 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C51621 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f39197a = new int[ParallelFailureHandling.values().length];

        static {
            try {
                f39197a[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39197a[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39197a[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class ParallelDoOnNextConditionalSubscriber<T> implements ConditionalSubscriber<T>, Subscription {

        /* renamed from: a */
        public final ConditionalSubscriber<? super T> f39198a;

        /* renamed from: b */
        public final Consumer<? super T> f39199b;

        /* renamed from: c */
        public final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> f39200c;

        /* renamed from: d */
        public Subscription f39201d;

        /* renamed from: e */
        public boolean f39202e;

        public ParallelDoOnNextConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Consumer<? super T> consumer, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
            this.f39198a = conditionalSubscriber;
            this.f39199b = consumer;
            this.f39200c = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39201d, subscription)) {
                this.f39201d = subscription;
                this.f39198a.mo289a((Subscription) this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo4858b(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f39202e
                r1 = 0
                if (r0 == 0) goto L6
                return r1
            L6:
                r2 = 0
            L8:
                io.reactivex.functions.Consumer<? super T> r0 = r9.f39199b     // Catch: java.lang.Throwable -> L14
                r0.accept(r10)     // Catch: java.lang.Throwable -> L14
                io.reactivex.internal.fuseable.ConditionalSubscriber<? super T> r0 = r9.f39198a
                boolean r10 = r0.mo4858b(r10)
                return r10
            L14:
                r0 = move-exception
                io.reactivex.exceptions.Exceptions.m5628b(r0)
                r4 = 1
                r5 = 2
                io.reactivex.functions.BiFunction<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f39200c     // Catch: java.lang.Throwable -> L4b
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L4b
                java.lang.Object r6 = r6.apply(r7, r0)     // Catch: java.lang.Throwable -> L4b
                java.lang.String r7 = "The errorHandler returned a null item"
                io.reactivex.internal.functions.ObjectHelper.m5573a(r6, r7)     // Catch: java.lang.Throwable -> L4b
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch: java.lang.Throwable -> L4b
                int[] r7 = io.reactivex.internal.operators.parallel.ParallelDoOnNextTry.C51621.f39197a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r4) goto L8
                if (r6 == r5) goto L4a
                r10 = 3
                if (r6 == r10) goto L44
                r9.cancel()
                r9.mo290a(r0)
                return r1
            L44:
                r9.cancel()
                r9.mo288c()
            L4a:
                return r1
            L4b:
                r10 = move-exception
                io.reactivex.exceptions.Exceptions.m5628b(r10)
                r9.cancel()
                io.reactivex.exceptions.CompositeException r2 = new io.reactivex.exceptions.CompositeException
                java.lang.Throwable[] r3 = new java.lang.Throwable[r5]
                r3[r1] = r0
                r3[r4] = r10
                r2.<init>(r3)
                r9.mo290a(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelDoOnNextTry.ParallelDoOnNextConditionalSubscriber.mo4858b(java.lang.Object):boolean");
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f39201d.mo287c(j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f39201d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39202e) {
                this.f39202e = true;
                this.f39198a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!mo4858b(t) && !this.f39202e) {
                this.f39201d.mo287c(1L);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39202e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39202e = true;
            this.f39198a.mo290a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class ParallelDoOnNextSubscriber<T> implements ConditionalSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super T> f39203a;

        /* renamed from: b */
        public final Consumer<? super T> f39204b;

        /* renamed from: c */
        public final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> f39205c;

        /* renamed from: d */
        public Subscription f39206d;

        /* renamed from: e */
        public boolean f39207e;

        public ParallelDoOnNextSubscriber(Subscriber<? super T> subscriber, Consumer<? super T> consumer, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
            this.f39203a = subscriber;
            this.f39204b = consumer;
            this.f39205c = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39206d, subscription)) {
                this.f39206d = subscription;
                this.f39203a.mo289a((Subscription) this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo4858b(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f39207e
                r1 = 0
                if (r0 == 0) goto L6
                return r1
            L6:
                r2 = 0
            L8:
                r0 = 1
                io.reactivex.functions.Consumer<? super T> r4 = r9.f39204b     // Catch: java.lang.Throwable -> L14
                r4.accept(r10)     // Catch: java.lang.Throwable -> L14
                org.reactivestreams.Subscriber<? super T> r1 = r9.f39203a
                r1.mo291a(r10)
                return r0
            L14:
                r4 = move-exception
                io.reactivex.exceptions.Exceptions.m5628b(r4)
                r5 = 2
                io.reactivex.functions.BiFunction<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f39205c     // Catch: java.lang.Throwable -> L4a
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L4a
                java.lang.Object r6 = r6.apply(r7, r4)     // Catch: java.lang.Throwable -> L4a
                java.lang.String r7 = "The errorHandler returned a null item"
                io.reactivex.internal.functions.ObjectHelper.m5573a(r6, r7)     // Catch: java.lang.Throwable -> L4a
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch: java.lang.Throwable -> L4a
                int[] r7 = io.reactivex.internal.operators.parallel.ParallelDoOnNextTry.C51621.f39197a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r0) goto L8
                if (r6 == r5) goto L49
                r10 = 3
                if (r6 == r10) goto L43
                r9.cancel()
                r9.mo290a(r4)
                return r1
            L43:
                r9.cancel()
                r9.mo288c()
            L49:
                return r1
            L4a:
                r10 = move-exception
                io.reactivex.exceptions.Exceptions.m5628b(r10)
                r9.cancel()
                io.reactivex.exceptions.CompositeException r2 = new io.reactivex.exceptions.CompositeException
                java.lang.Throwable[] r3 = new java.lang.Throwable[r5]
                r3[r1] = r4
                r3[r0] = r10
                r2.<init>(r3)
                r9.mo290a(r2)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelDoOnNextTry.ParallelDoOnNextSubscriber.mo4858b(java.lang.Object):boolean");
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f39206d.mo287c(j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f39206d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39207e) {
                this.f39207e = true;
                this.f39203a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!mo4858b(t)) {
                this.f39206d.mo287c(1L);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39207e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39207e = true;
            this.f39203a.mo290a(th);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public void mo4607a(Subscriber<? super T>[] subscriberArr) {
        if (m4606b(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                Subscriber<? super T> subscriber = subscriberArr[i];
                if (subscriber instanceof ConditionalSubscriber) {
                    subscriberArr2[i] = new ParallelDoOnNextConditionalSubscriber((ConditionalSubscriber) subscriber, this.f39195b, this.f39196c);
                } else {
                    subscriberArr2[i] = new ParallelDoOnNextSubscriber(subscriber, this.f39195b, this.f39196c);
                }
            }
            this.f39194a.mo4607a(subscriberArr2);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public int mo4608a() {
        return this.f39194a.mo4608a();
    }
}
