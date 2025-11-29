package tencent.p733wr;

import tencent.p795yr.QueueDisposable;

/* renamed from: tencent.wr.c */
/* loaded from: classes.dex */
public enum EmptyDisposable implements QueueDisposable<Object> {
    INSTANCE,
    NEVER;

    @Override // tencent.p795yr.SimpleQueue
    public void clear() {
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: f */
    public void mo21f() {
    }

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: g */
    public Object mo487g() {
        return null;
    }

    @Override // tencent.p795yr.SimpleQueue
    /* renamed from: h */
    public boolean mo32h(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // tencent.p640tr.Disposable
    /* renamed from: i */
    public boolean mo20i() {
        return this == INSTANCE;
    }

    @Override // tencent.p795yr.SimpleQueue
    public boolean isEmpty() {
        return true;
    }

    @Override // tencent.p795yr.QueueFuseable
    /* renamed from: j */
    public int mo488j(int i) {
        return i & 2;
    }
}
