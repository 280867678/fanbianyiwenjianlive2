package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public final class Monitor {

    /* renamed from: a */
    public final boolean f26600a;

    /* renamed from: b */
    public final ReentrantLock f26601b;

    /* renamed from: c */
    public Guard f26602c;

    @Beta
    /* loaded from: classes2.dex */
    public static abstract class Guard {

        /* renamed from: a */
        public final Monitor f26603a;

        /* renamed from: b */
        public final Condition f26604b;

        /* renamed from: c */
        public int f26605c = 0;

        /* renamed from: d */
        public Guard f26606d;

        public Guard(Monitor monitor) {
            Preconditions.m19034a(monitor, "monitor");
            this.f26603a = monitor;
            this.f26604b = monitor.f26601b.newCondition();
        }

        /* renamed from: a */
        public abstract boolean mo16735a();
    }

    public Monitor() {
        this(false);
    }

    /* renamed from: b */
    public boolean m16781b() {
        return this.f26601b.isHeldByCurrentThread();
    }

    /* renamed from: c */
    public void m16780c() {
        ReentrantLock reentrantLock = this.f26601b;
        try {
            if (reentrantLock.getHoldCount() == 1) {
                m16778e();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    /* renamed from: d */
    public final void m16779d() {
        for (Guard guard = this.f26602c; guard != null; guard = guard.f26606d) {
            guard.f26604b.signalAll();
        }
    }

    /* renamed from: e */
    public final void m16778e() {
        for (Guard guard = this.f26602c; guard != null; guard = guard.f26606d) {
            if (m16783a(guard)) {
                guard.f26604b.signal();
                return;
            }
        }
    }

    public Monitor(boolean z) {
        this.f26602c = null;
        this.f26600a = z;
        this.f26601b = new ReentrantLock(z);
    }

    /* renamed from: a */
    public void m16784a() {
        this.f26601b.lock();
    }

    /* renamed from: a */
    public final boolean m16783a(Guard guard) {
        try {
            return guard.mo16735a();
        } catch (Throwable th) {
            m16779d();
            throw th;
        }
    }
}
