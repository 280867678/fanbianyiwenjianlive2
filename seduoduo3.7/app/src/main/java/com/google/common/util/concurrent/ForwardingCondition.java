package com.google.common.util.concurrent;

import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;

/* loaded from: classes2.dex */
public abstract class ForwardingCondition implements Condition {
    /* renamed from: a */
    public abstract Condition mo16724a();

    @Override // java.util.concurrent.locks.Condition
    public void await() throws InterruptedException {
        mo16724a().await();
    }

    @Override // java.util.concurrent.locks.Condition
    public long awaitNanos(long j) throws InterruptedException {
        return mo16724a().awaitNanos(j);
    }

    @Override // java.util.concurrent.locks.Condition
    public void awaitUninterruptibly() {
        mo16724a().awaitUninterruptibly();
    }

    @Override // java.util.concurrent.locks.Condition
    public boolean awaitUntil(Date date) throws InterruptedException {
        return mo16724a().awaitUntil(date);
    }

    @Override // java.util.concurrent.locks.Condition
    public void signal() {
        mo16724a().signal();
    }

    @Override // java.util.concurrent.locks.Condition
    public void signalAll() {
        mo16724a().signalAll();
    }

    @Override // java.util.concurrent.locks.Condition
    public boolean await(long j, TimeUnit timeUnit) throws InterruptedException {
        return mo16724a().await(j, timeUnit);
    }
}
