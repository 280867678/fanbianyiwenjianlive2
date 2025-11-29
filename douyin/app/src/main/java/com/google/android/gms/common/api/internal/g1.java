package com.google.android.gms.common.api.internal;

import java.util.concurrent.locks.Lock;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class g1 {

    /* renamed from: a  reason: collision with root package name */
    private final e1 f5819a;

    /* JADX INFO: Access modifiers changed from: protected */
    public g1(e1 e1Var) {
        this.f5819a = e1Var;
    }

    protected abstract void a();

    public final void a(f1 f1Var) {
        Lock lock;
        Lock lock2;
        e1 e1Var;
        lock = f1Var.f5806c;
        lock.lock();
        try {
            e1Var = f1Var.m;
            if (e1Var == this.f5819a) {
                a();
            }
        } finally {
            lock2 = f1Var.f5806c;
            lock2.unlock();
        }
    }
}
