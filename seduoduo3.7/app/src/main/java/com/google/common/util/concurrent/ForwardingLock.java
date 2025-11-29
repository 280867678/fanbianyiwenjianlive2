package com.google.common.util.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* loaded from: classes2.dex */
public abstract class ForwardingLock implements Lock {
    /* renamed from: a */
    public abstract Lock mo16723a();

    @Override // java.util.concurrent.locks.Lock
    public void lock() {
        mo16723a().lock();
    }

    @Override // java.util.concurrent.locks.Lock
    public void lockInterruptibly() throws InterruptedException {
        mo16723a().lockInterruptibly();
    }

    @Override // java.util.concurrent.locks.Lock
    public Condition newCondition() {
        return mo16723a().newCondition();
    }

    @Override // java.util.concurrent.locks.Lock
    public boolean tryLock() {
        return mo16723a().tryLock();
    }

    @Override // java.util.concurrent.locks.Lock
    public void unlock() {
        mo16723a().unlock();
    }

    @Override // java.util.concurrent.locks.Lock
    public boolean tryLock(long j, TimeUnit timeUnit) throws InterruptedException {
        return mo16723a().tryLock(j, timeUnit);
    }
}
