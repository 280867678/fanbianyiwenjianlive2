package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ParallelMapTry<T, R> extends ParallelFlowable<R> {

    /* renamed from: a */
    public final ParallelFlowable<T> f39274a;

    /* renamed from: b */
    public final Function<? super T, ? extends R> f39275b;

    /* renamed from: c */
    public final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> f39276c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.parallel.ParallelMapTry$1 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C51641 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f39277a = new int[ParallelFailureHandling.values().length];

        static {
            try {
                f39277a[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39277a[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39277a[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class ParallelMapTryConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, Subscription {

        /* renamed from: a */
        public final ConditionalSubscriber<? super R> f39278a;

        /* renamed from: b */
        public final Function<? super T, ? extends R> f39279b;

        /* renamed from: c */
        public final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> f39280c;

        /* renamed from: d */
        public Subscription f39281d;

        /* renamed from: e */
        public boolean f39282e;

        public ParallelMapTryConditionalSubscriber(ConditionalSubscriber<? super R> conditionalSubscriber, Function<? super T, ? extends R> function, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
            this.f39278a = conditionalSubscriber;
            this.f39279b = function;
            this.f39280c = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39281d, subscription)) {
                this.f39281d = subscription;
                this.f39278a.mo289a((Subscription) this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo4858b(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f39282e
                r1 = 0
                if (r0 == 0) goto L6
                return r1
            L6:
                r2 = 0
            L8:
                io.reactivex.functions.Function<? super T, ? extends R> r0 = r9.f39279b     // Catch: java.lang.Throwable -> L1a
                java.lang.Object r0 = r0.apply(r10)     // Catch: java.lang.Throwable -> L1a
                java.lang.String r4 = "The mapper returned a null value"
                io.reactivex.internal.functions.ObjectHelper.m5573a(r0, r4)     // Catch: java.lang.Throwable -> L1a
                io.reactivex.internal.fuseable.ConditionalSubscriber<? super R> r10 = r9.f39278a
                boolean r10 = r10.mo4858b(r0)
                return r10
            L1a:
                r0 = move-exception
                io.reactivex.exceptions.Exceptions.m5628b(r0)
                r4 = 1
                r5 = 2
                io.reactivex.functions.BiFunction<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f39280c     // Catch: java.lang.Throwable -> L51
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L51
                java.lang.Object r6 = r6.apply(r7, r0)     // Catch: java.lang.Throwable -> L51
                java.lang.String r7 = "The errorHandler returned a null item"
                io.reactivex.internal.functions.ObjectHelper.m5573a(r6, r7)     // Catch: java.lang.Throwable -> L51
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch: java.lang.Throwable -> L51
                int[] r7 = io.reactivex.internal.operators.parallel.ParallelMapTry.C51641.f39277a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r4) goto L8
                if (r6 == r5) goto L50
                r10 = 3
                if (r6 == r10) goto L4a
                r9.cancel()
                r9.mo290a(r0)
                return r1
            L4a:
                r9.cancel()
                r9.mo288c()
            L50:
                return r1
            L51:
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelMapTry.ParallelMapTryConditionalSubscriber.mo4858b(java.lang.Object):boolean");
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f39281d.mo287c(j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f39281d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39282e) {
                this.f39282e = true;
                this.f39278a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!mo4858b(t) && !this.f39282e) {
                this.f39281d.mo287c(1L);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39282e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39282e = true;
            this.f39278a.mo290a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class ParallelMapTrySubscriber<T, R> implements ConditionalSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Subscriber<? super R> f39283a;

        /* renamed from: b */
        public final Function<? super T, ? extends R> f39284b;

        /* renamed from: c */
        public final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> f39285c;

        /* renamed from: d */
        public Subscription f39286d;

        /* renamed from: e */
        public boolean f39287e;

        public ParallelMapTrySubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends R> function, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
            this.f39283a = subscriber;
            this.f39284b = function;
            this.f39285c = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39286d, subscription)) {
                this.f39286d = subscription;
                this.f39283a.mo289a((Subscription) this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo4858b(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f39287e
                r1 = 0
                if (r0 == 0) goto L6
                return r1
            L6:
                r2 = 0
            L8:
                r0 = 1
                io.reactivex.functions.Function<? super T, ? extends R> r4 = r9.f39284b     // Catch: java.lang.Throwable -> L1a
                java.lang.Object r4 = r4.apply(r10)     // Catch: java.lang.Throwable -> L1a
                java.lang.String r5 = "The mapper returned a null value"
                io.reactivex.internal.functions.ObjectHelper.m5573a(r4, r5)     // Catch: java.lang.Throwable -> L1a
                org.reactivestreams.Subscriber<? super R> r10 = r9.f39283a
                r10.mo291a(r4)
                return r0
            L1a:
                r4 = move-exception
                io.reactivex.exceptions.Exceptions.m5628b(r4)
                r5 = 2
                io.reactivex.functions.BiFunction<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f39285c     // Catch: java.lang.Throwable -> L50
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L50
                java.lang.Object r6 = r6.apply(r7, r4)     // Catch: java.lang.Throwable -> L50
                java.lang.String r7 = "The errorHandler returned a null item"
                io.reactivex.internal.functions.ObjectHelper.m5573a(r6, r7)     // Catch: java.lang.Throwable -> L50
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch: java.lang.Throwable -> L50
                int[] r7 = io.reactivex.internal.operators.parallel.ParallelMapTry.C51641.f39277a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r0) goto L8
                if (r6 == r5) goto L4f
                r10 = 3
                if (r6 == r10) goto L49
                r9.cancel()
                r9.mo290a(r4)
                return r1
            L49:
                r9.cancel()
                r9.mo288c()
            L4f:
                return r1
            L50:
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
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelMapTry.ParallelMapTrySubscriber.mo4858b(java.lang.Object):boolean");
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public void mo287c(long j) {
            this.f39286d.mo287c(j);
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.f39286d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39287e) {
                this.f39287e = true;
                this.f39283a.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo291a(T t) {
            if (!mo4858b(t) && !this.f39287e) {
                this.f39286d.mo287c(1L);
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39287e) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39287e = true;
            this.f39283a.mo290a(th);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public void mo4607a(Subscriber<? super R>[] subscriberArr) {
        if (m4606b(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                Subscriber<? super R> subscriber = subscriberArr[i];
                if (subscriber instanceof ConditionalSubscriber) {
                    subscriberArr2[i] = new ParallelMapTryConditionalSubscriber((ConditionalSubscriber) subscriber, this.f39275b, this.f39276c);
                } else {
                    subscriberArr2[i] = new ParallelMapTrySubscriber(subscriber, this.f39275b, this.f39276c);
                }
            }
            this.f39274a.mo4607a(subscriberArr2);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public int mo4608a() {
        return this.f39274a.mo4608a();
    }
}
