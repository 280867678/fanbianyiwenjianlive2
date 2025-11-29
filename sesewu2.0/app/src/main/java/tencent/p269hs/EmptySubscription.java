package tencent.p269hs;

import tencent.p795yr.QueueSubscription;

/* renamed from: tencent.hs.d */
/* loaded from: classes.dex */
public enum EmptySubscription implements QueueSubscription<Object> {
    INSTANCE;

    @Override // tencent.p828zt.AbstractC7295c
    public void cancel() {
    }

    @Override // tencent.p795yr.SimpleQueue
    public void clear() {
    }

    @Override // tencent.p828zt.AbstractC7295c
    /* renamed from: f */
    public void mo14f(long j) {
        SubscriptionHelper.m8222g(j);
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

    @Override // tencent.p795yr.SimpleQueue
    public boolean isEmpty() {
        return true;
    }

    @Override // tencent.p795yr.QueueFuseable
    /* renamed from: j */
    public int mo488j(int i) {
        return i & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }
}
