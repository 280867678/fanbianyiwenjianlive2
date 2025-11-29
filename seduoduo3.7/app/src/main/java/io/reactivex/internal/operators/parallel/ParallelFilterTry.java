package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* loaded from: classes2.dex */
public final class ParallelFilterTry<T> extends ParallelFlowable<T> {

    /* renamed from: a */
    public final ParallelFlowable<T> f39215a;

    /* renamed from: b */
    public final Predicate<? super T> f39216b;

    /* renamed from: c */
    public final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> f39217c;

    /* renamed from: io.reactivex.internal.operators.parallel.ParallelFilterTry$1 */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C51631 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f39218a = new int[ParallelFailureHandling.values().length];

        static {
            try {
                f39218a[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39218a[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39218a[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static abstract class BaseFilterSubscriber<T> implements ConditionalSubscriber<T>, Subscription {

        /* renamed from: a */
        public final Predicate<? super T> f39219a;

        /* renamed from: b */
        public final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> f39220b;

        /* renamed from: c */
        public Subscription f39221c;

        /* renamed from: d */
        public boolean f39222d;

        public BaseFilterSubscriber(Predicate<? super T> predicate, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
            this.f39219a = predicate;
            this.f39220b = biFunction;
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public final void mo291a(T t) {
            if (!mo4858b(t) && !this.f39222d) {
                this.f39221c.mo287c(1L);
            }
        }

        @Override // org.reactivestreams.Subscription
        /* renamed from: c */
        public final void mo287c(long j) {
            this.f39221c.mo287c(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.f39221c.cancel();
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
                    subscriberArr2[i] = new ParallelFilterConditionalSubscriber((ConditionalSubscriber) subscriber, this.f39216b, this.f39217c);
                } else {
                    subscriberArr2[i] = new ParallelFilterSubscriber(subscriber, this.f39216b, this.f39217c);
                }
            }
            this.f39215a.mo4607a(subscriberArr2);
        }
    }

    /* loaded from: classes2.dex */
    static final class ParallelFilterConditionalSubscriber<T> extends BaseFilterSubscriber<T> {

        /* renamed from: e */
        public final ConditionalSubscriber<? super T> f39223e;

        public ParallelFilterConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Predicate<? super T> predicate, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
            super(predicate, biFunction);
            this.f39223e = conditionalSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39221c, subscription)) {
                this.f39221c = subscription;
                this.f39223e.mo289a((Subscription) this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo4858b(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f39222d
                r1 = 0
                if (r0 != 0) goto L66
                r2 = 0
            L7:
                r0 = 1
                io.reactivex.functions.Predicate<? super T> r4 = r9.f39219a     // Catch: java.lang.Throwable -> L1b
                boolean r2 = r4.test(r10)     // Catch: java.lang.Throwable -> L1b
                if (r2 == 0) goto L19
                io.reactivex.internal.fuseable.ConditionalSubscriber<? super T> r2 = r9.f39223e
                boolean r10 = r2.mo4858b(r10)
                if (r10 == 0) goto L19
                goto L1a
            L19:
                r0 = 0
            L1a:
                return r0
            L1b:
                r4 = move-exception
                io.reactivex.exceptions.Exceptions.m5628b(r4)
                r5 = 2
                io.reactivex.functions.BiFunction<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f39220b     // Catch: java.lang.Throwable -> L51
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L51
                java.lang.Object r6 = r6.apply(r7, r4)     // Catch: java.lang.Throwable -> L51
                java.lang.String r7 = "The errorHandler returned a null item"
                io.reactivex.internal.functions.ObjectHelper.m5573a(r6, r7)     // Catch: java.lang.Throwable -> L51
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch: java.lang.Throwable -> L51
                int[] r7 = io.reactivex.internal.operators.parallel.ParallelFilterTry.C51631.f39218a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r0) goto L7
                if (r6 == r5) goto L50
                r10 = 3
                if (r6 == r10) goto L4a
                r9.cancel()
                r9.mo290a(r4)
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
                r3[r1] = r4
                r3[r0] = r10
                r2.<init>(r3)
                r9.mo290a(r2)
            L66:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFilterTry.ParallelFilterConditionalSubscriber.mo4858b(java.lang.Object):boolean");
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39222d) {
                this.f39222d = true;
                this.f39223e.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39222d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39222d = true;
            this.f39223e.mo290a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class ParallelFilterSubscriber<T> extends BaseFilterSubscriber<T> {

        /* renamed from: e */
        public final Subscriber<? super T> f39224e;

        public ParallelFilterSubscriber(Subscriber<? super T> subscriber, Predicate<? super T> predicate, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
            super(predicate, biFunction);
            this.f39224e = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo289a(Subscription subscription) {
            if (SubscriptionHelper.m4704a(this.f39221c, subscription)) {
                this.f39221c = subscription;
                this.f39224e.mo289a((Subscription) this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo4858b(T r10) {
            /*
                r9 = this;
                boolean r0 = r9.f39222d
                r1 = 0
                if (r0 != 0) goto L62
                r2 = 0
            L7:
                r0 = 1
                io.reactivex.functions.Predicate<? super T> r4 = r9.f39219a     // Catch: java.lang.Throwable -> L17
                boolean r2 = r4.test(r10)     // Catch: java.lang.Throwable -> L17
                if (r2 == 0) goto L16
                org.reactivestreams.Subscriber<? super T> r1 = r9.f39224e
                r1.mo291a(r10)
                return r0
            L16:
                return r1
            L17:
                r4 = move-exception
                io.reactivex.exceptions.Exceptions.m5628b(r4)
                r5 = 2
                io.reactivex.functions.BiFunction<? super java.lang.Long, ? super java.lang.Throwable, io.reactivex.parallel.ParallelFailureHandling> r6 = r9.f39220b     // Catch: java.lang.Throwable -> L4d
                r7 = 1
                long r2 = r2 + r7
                java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L4d
                java.lang.Object r6 = r6.apply(r7, r4)     // Catch: java.lang.Throwable -> L4d
                java.lang.String r7 = "The errorHandler returned a null item"
                io.reactivex.internal.functions.ObjectHelper.m5573a(r6, r7)     // Catch: java.lang.Throwable -> L4d
                io.reactivex.parallel.ParallelFailureHandling r6 = (io.reactivex.parallel.ParallelFailureHandling) r6     // Catch: java.lang.Throwable -> L4d
                int[] r7 = io.reactivex.internal.operators.parallel.ParallelFilterTry.C51631.f39218a
                int r6 = r6.ordinal()
                r6 = r7[r6]
                if (r6 == r0) goto L7
                if (r6 == r5) goto L4c
                r10 = 3
                if (r6 == r10) goto L46
                r9.cancel()
                r9.mo290a(r4)
                return r1
            L46:
                r9.cancel()
                r9.mo288c()
            L4c:
                return r1
            L4d:
                r10 = move-exception
                io.reactivex.exceptions.Exceptions.m5628b(r10)
                r9.cancel()
                io.reactivex.exceptions.CompositeException r2 = new io.reactivex.exceptions.CompositeException
                java.lang.Throwable[] r3 = new java.lang.Throwable[r5]
                r3[r1] = r4
                r3[r0] = r10
                r2.<init>(r3)
                r9.mo290a(r2)
            L62:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFilterTry.ParallelFilterSubscriber.mo4858b(java.lang.Object):boolean");
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
            if (!this.f39222d) {
                this.f39222d = true;
                this.f39224e.mo288c();
            }
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            if (this.f39222d) {
                RxJavaPlugins.m4582b(th);
                return;
            }
            this.f39222d = true;
            this.f39224e.mo290a(th);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    /* renamed from: a */
    public int mo4608a() {
        return this.f39215a.mo4608a();
    }
}
