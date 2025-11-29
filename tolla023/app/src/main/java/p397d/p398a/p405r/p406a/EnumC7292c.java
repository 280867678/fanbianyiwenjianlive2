package p397d.p398a.p405r.p406a;

import p397d.p398a.AbstractC7248c;
import p397d.p398a.AbstractC7251f;
import p397d.p398a.AbstractC7256j;
import p397d.p398a.AbstractC7261m;
import p397d.p398a.p405r.p408c.AbstractC7312a;

/* renamed from: d.a.r.a.c */
/* loaded from: classes2.dex */
public enum EnumC7292c implements AbstractC7312a<Object> {
    INSTANCE,
    NEVER;

    public static void complete(AbstractC7248c abstractC7248c) {
        abstractC7248c.m2600b(INSTANCE);
        abstractC7248c.onComplete();
    }

    public static void complete(AbstractC7251f<?> abstractC7251f) {
        abstractC7251f.m2593b(INSTANCE);
        abstractC7251f.onComplete();
    }

    public static void complete(AbstractC7256j<?> abstractC7256j) {
        abstractC7256j.mo247b(INSTANCE);
        abstractC7256j.onComplete();
    }

    public static void error(Throwable th, AbstractC7248c abstractC7248c) {
        abstractC7248c.m2600b(INSTANCE);
        abstractC7248c.m2601a(th);
    }

    public static void error(Throwable th, AbstractC7251f<?> abstractC7251f) {
        abstractC7251f.m2593b(INSTANCE);
        abstractC7251f.m2594a(th);
    }

    public static void error(Throwable th, AbstractC7256j<?> abstractC7256j) {
        abstractC7256j.mo247b(INSTANCE);
        abstractC7256j.mo248a(th);
    }

    public static void error(Throwable th, AbstractC7261m<?> abstractC7261m) {
        abstractC7261m.m2565b(INSTANCE);
        abstractC7261m.m2566a(th);
    }

    @Override // p397d.p398a.p405r.p408c.AbstractC7314c
    public void clear() {
    }

    @Override // p397d.p398a.p402o.AbstractC7270b
    public void dispose() {
    }

    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // p397d.p398a.p405r.p408c.AbstractC7314c
    public boolean isEmpty() {
        return true;
    }

    @Override // p397d.p398a.p405r.p408c.AbstractC7314c
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p397d.p398a.p405r.p408c.AbstractC7314c
    public Object poll() {
        return null;
    }

    @Override // p397d.p398a.p405r.p408c.AbstractC7313b
    public int requestFusion(int i) {
        return i & 2;
    }
}
