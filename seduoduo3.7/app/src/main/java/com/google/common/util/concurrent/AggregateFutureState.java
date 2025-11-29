package com.google.common.util.concurrent;

import com.google.common.collect.Sets;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public abstract class AggregateFutureState {

    /* renamed from: a */
    public static final AtomicHelper f26484a;

    /* renamed from: b */
    public static final Logger f26485b = Logger.getLogger(AggregateFutureState.class.getName());

    /* renamed from: c */
    public volatile Set<Throwable> f26486c;

    /* renamed from: d */
    public volatile int f26487d;

    /* loaded from: classes2.dex */
    private static abstract class AtomicHelper {
        public AtomicHelper() {
        }

        /* renamed from: a */
        public abstract int mo16846a(AggregateFutureState aggregateFutureState);

        /* renamed from: a */
        public abstract void mo16845a(AggregateFutureState aggregateFutureState, Set<Throwable> set, Set<Throwable> set2);
    }

    /* loaded from: classes2.dex */
    private static final class SafeAtomicHelper extends AtomicHelper {

        /* renamed from: a */
        public final AtomicReferenceFieldUpdater<AggregateFutureState, Set<Throwable>> f26488a;

        /* renamed from: b */
        public final AtomicIntegerFieldUpdater<AggregateFutureState> f26489b;

        public SafeAtomicHelper(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
            super();
            this.f26488a = atomicReferenceFieldUpdater;
            this.f26489b = atomicIntegerFieldUpdater;
        }

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        /* renamed from: a */
        public void mo16845a(AggregateFutureState aggregateFutureState, Set<Throwable> set, Set<Throwable> set2) {
            this.f26488a.compareAndSet(aggregateFutureState, set, set2);
        }

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        /* renamed from: a */
        public int mo16846a(AggregateFutureState aggregateFutureState) {
            return this.f26489b.decrementAndGet(aggregateFutureState);
        }
    }

    static {
        AtomicHelper atomicHelper;
        Throwable th = null;
        try {
            atomicHelper = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(AggregateFutureState.class, Set.class, "c"), AtomicIntegerFieldUpdater.newUpdater(AggregateFutureState.class, "d"));
        } catch (Throwable th2) {
            th = th2;
            atomicHelper = new SynchronizedAtomicHelper();
        }
        f26484a = atomicHelper;
        if (th != null) {
            f26485b.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ int m16847c(AggregateFutureState aggregateFutureState) {
        int i = aggregateFutureState.f26487d;
        aggregateFutureState.f26487d = i - 1;
        return i;
    }

    /* renamed from: a */
    public abstract void mo16850a(Set<Throwable> set);

    /* renamed from: b */
    public final Set<Throwable> m16849b() {
        Set<Throwable> set = this.f26486c;
        if (set != null) {
            return set;
        }
        Set<Throwable> a = Sets.m17751a();
        mo16850a(a);
        f26484a.mo16845a(this, null, a);
        return this.f26486c;
    }

    /* renamed from: a */
    public final int m16853a() {
        return f26484a.mo16846a(this);
    }

    /* loaded from: classes2.dex */
    private static final class SynchronizedAtomicHelper extends AtomicHelper {
        public SynchronizedAtomicHelper() {
            super();
        }

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        /* renamed from: a */
        public void mo16845a(AggregateFutureState aggregateFutureState, Set<Throwable> set, Set<Throwable> set2) {
            synchronized (aggregateFutureState) {
                if (aggregateFutureState.f26486c == set) {
                    aggregateFutureState.f26486c = set2;
                }
            }
        }

        @Override // com.google.common.util.concurrent.AggregateFutureState.AtomicHelper
        /* renamed from: a */
        public int mo16846a(AggregateFutureState aggregateFutureState) {
            int i;
            synchronized (aggregateFutureState) {
                AggregateFutureState.m16847c(aggregateFutureState);
                i = aggregateFutureState.f26487d;
            }
            return i;
        }
    }
}
