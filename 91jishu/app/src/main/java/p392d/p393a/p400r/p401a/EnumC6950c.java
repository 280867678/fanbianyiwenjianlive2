package p392d.p393a.p400r.p401a;

import p392d.p393a.AbstractC6906c;
import p392d.p393a.AbstractC6909f;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.AbstractC6919m;
import p392d.p393a.p400r.p403c.AbstractC6970a;

/* renamed from: d.a.r.a.c */
/* loaded from: classes2.dex */
public enum EnumC6950c implements AbstractC6970a<Object> {
    INSTANCE,
    NEVER;

    public static void complete(AbstractC6906c abstractC6906c) {
        abstractC6906c.m2471b(INSTANCE);
        abstractC6906c.onComplete();
    }

    public static void complete(AbstractC6909f<?> abstractC6909f) {
        abstractC6909f.m2464b(INSTANCE);
        abstractC6909f.onComplete();
    }

    public static void complete(AbstractC6914j<?> abstractC6914j) {
        abstractC6914j.mo215b(INSTANCE);
        abstractC6914j.onComplete();
    }

    public static void error(Throwable th, AbstractC6906c abstractC6906c) {
        abstractC6906c.m2471b(INSTANCE);
        abstractC6906c.m2472a(th);
    }

    public static void error(Throwable th, AbstractC6909f<?> abstractC6909f) {
        abstractC6909f.m2464b(INSTANCE);
        abstractC6909f.m2465a(th);
    }

    public static void error(Throwable th, AbstractC6914j<?> abstractC6914j) {
        abstractC6914j.mo215b(INSTANCE);
        abstractC6914j.mo216a(th);
    }

    public static void error(Throwable th, AbstractC6919m<?> abstractC6919m) {
        abstractC6919m.m2436b(INSTANCE);
        abstractC6919m.m2437a(th);
    }

    @Override // p392d.p393a.p400r.p403c.AbstractC6972c
    public void clear() {
    }

    @Override // p392d.p393a.p397o.AbstractC6928b
    public void dispose() {
    }

    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // p392d.p393a.p400r.p403c.AbstractC6972c
    public boolean isEmpty() {
        return true;
    }

    @Override // p392d.p393a.p400r.p403c.AbstractC6972c
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p392d.p393a.p400r.p403c.AbstractC6972c
    public Object poll() {
        return null;
    }

    @Override // p392d.p393a.p400r.p403c.AbstractC6971b
    public int requestFusion(int i) {
        return i & 2;
    }
}
