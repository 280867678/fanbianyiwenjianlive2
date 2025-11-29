package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.util.concurrent.AbstractFuture;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Logger;

@GwtCompatible
/* loaded from: classes2.dex */
public abstract class AggregateFuture<InputT, OutputT> extends AbstractFuture.TrustedFuture<OutputT> {

    /* renamed from: h */
    public static final Logger f26477h = Logger.getLogger(AggregateFuture.class.getName());

    /* renamed from: i */
    public AggregateFuture<InputT, OutputT>.RunningState f26478i;

    /* loaded from: classes2.dex */
    abstract class RunningState extends AggregateFutureState implements Runnable {

        /* renamed from: e */
        public ImmutableCollection<? extends ListenableFuture<? extends InputT>> f26479e;

        /* renamed from: f */
        public final boolean f26480f;

        /* renamed from: g */
        public final boolean f26481g;
        public final /* synthetic */ AggregateFuture this$0;

        /* renamed from: com.google.common.util.concurrent.AggregateFuture$RunningState$1 */
        /* loaded from: classes2.dex */
        public class RunnableC38961 implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ int f26482a;

            /* renamed from: b */
            public final /* synthetic */ ListenableFuture f26483b;
            public final /* synthetic */ RunningState this$1;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.this$1.m16860a(this.f26482a, this.f26483b);
                } finally {
                    this.this$1.m16855c();
                }
            }
        }

        /* renamed from: a */
        public abstract void mo16834a(boolean z, int i, InputT inputt);

        /* renamed from: c */
        public final void m16855c() {
            int a = m16853a();
            Preconditions.m19018b(a >= 0, "Less than 0 remaining futures");
            if (a == 0) {
                m16854f();
            }
        }

        /* renamed from: d */
        public abstract void mo16833d();

        /* renamed from: e */
        public void mo16832e() {
        }

        /* renamed from: f */
        public final void m16854f() {
            if (this.f26481g && (!this.f26480f)) {
                int i = 0;
                UnmodifiableIterator<? extends ListenableFuture<? extends InputT>> it = this.f26479e.iterator();
                while (it.hasNext()) {
                    i++;
                    m16860a(i, it.next());
                }
            }
            mo16833d();
        }

        /* renamed from: g */
        public void mo16831g() {
            this.f26479e = null;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m16855c();
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m16857a(java.lang.Throwable r7) {
            /*
                r6 = this;
                com.google.common.base.Preconditions.m19035a(r7)
                boolean r0 = r6.f26480f
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L1e
                com.google.common.util.concurrent.AggregateFuture r0 = r6.this$0
                boolean r0 = r0.mo16734a(r7)
                if (r0 == 0) goto L15
                r6.mo16831g()
                goto L1f
            L15:
                java.util.Set r3 = r6.m16849b()
                boolean r3 = com.google.common.util.concurrent.AggregateFuture.m16863a(r3, r7)
                goto L20
            L1e:
                r0 = 0
            L1f:
                r3 = 1
            L20:
                boolean r4 = r7 instanceof java.lang.Error
                boolean r5 = r6.f26480f
                if (r0 != 0) goto L27
                goto L28
            L27:
                r1 = 0
            L28:
                r0 = r5 & r1
                r0 = r0 & r3
                r0 = r0 | r4
                if (r0 == 0) goto L3e
                if (r4 == 0) goto L33
                java.lang.String r0 = "Input Future failed with Error"
                goto L35
            L33:
                java.lang.String r0 = "Got more than one input Future failure. Logging failures after the first"
            L35:
                java.util.logging.Logger r1 = com.google.common.util.concurrent.AggregateFuture.m16861i()
                java.util.logging.Level r2 = java.util.logging.Level.SEVERE
                r1.log(r2, r0, r7)
            L3e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.AggregateFuture.RunningState.m16857a(java.lang.Throwable):void");
        }

        @Override // com.google.common.util.concurrent.AggregateFutureState
        /* renamed from: a */
        public final void mo16850a(Set<Throwable> set) {
            if (!this.this$0.isCancelled()) {
                AggregateFuture.m16862b(set, this.this$0.mo16699a());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public final void m16860a(int i, Future<? extends InputT> future) {
            Preconditions.m19018b(this.f26480f || !this.this$0.isDone() || this.this$0.isCancelled(), "Future was done before all dependencies completed");
            try {
                Preconditions.m19018b(future.isDone(), "Tried to set value from future which is not done");
                if (this.f26480f) {
                    if (future.isCancelled()) {
                        this.this$0.f26478i = null;
                        this.this$0.cancel(false);
                    } else {
                        Object a = Futures.m16808a((Future<Object>) future);
                        if (this.f26481g) {
                            mo16834a(this.f26480f, i, (int) a);
                        }
                    }
                } else if (this.f26481g && !future.isCancelled()) {
                    mo16834a(this.f26480f, i, (int) Futures.m16808a((Future<Object>) future));
                }
            } catch (ExecutionException e) {
                m16857a(e.getCause());
            } catch (Throwable th) {
                m16857a(th);
            }
        }
    }

    /* renamed from: b */
    public static boolean m16862b(Set<Throwable> set, Throwable th) {
        while (th != null) {
            if (!set.add(th)) {
                return false;
            }
            th = th.getCause();
        }
        return true;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: d */
    public final void mo16711d() {
        super.mo16711d();
        AggregateFuture<InputT, OutputT>.RunningState runningState = this.f26478i;
        if (runningState != null) {
            this.f26478i = null;
            ImmutableCollection immutableCollection = runningState.f26479e;
            boolean h = m16917h();
            if (h) {
                runningState.mo16832e();
            }
            if (isCancelled() && (immutableCollection != null)) {
                UnmodifiableIterator it = immutableCollection.iterator();
                while (it.hasNext()) {
                    ((ListenableFuture) it.next()).cancel(h);
                }
            }
        }
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    /* renamed from: f */
    public String mo16710f() {
        ImmutableCollection immutableCollection;
        AggregateFuture<InputT, OutputT>.RunningState runningState = this.f26478i;
        if (runningState == null || (immutableCollection = runningState.f26479e) == null) {
            return null;
        }
        return "futures=[" + immutableCollection + "]";
    }
}
