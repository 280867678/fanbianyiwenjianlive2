package p393d.p394a.p401r.p402a;

import p393d.p394a.AbstractC6879c;
import p393d.p394a.AbstractC6882f;
import p393d.p394a.AbstractC6887j;
import p393d.p394a.AbstractC6892m;
import p393d.p394a.p401r.p404c.AbstractC6943a;

/* renamed from: d.a.r.a.c */
/* loaded from: classes2.dex */
public enum EnumC6923c implements AbstractC6943a<Object> {
    INSTANCE,
    NEVER;

    public static void complete(AbstractC6879c abstractC6879c) {
        abstractC6879c.mo24585b(INSTANCE);
        abstractC6879c.onComplete();
    }

    public static void complete(AbstractC6882f<?> abstractC6882f) {
        abstractC6882f.mo24592b(INSTANCE);
        abstractC6882f.onComplete();
    }

    public static void complete(AbstractC6887j<?> abstractC6887j) {
        abstractC6887j.mo10573b(INSTANCE);
        abstractC6887j.onComplete();
    }

    public static void error(Throwable th, AbstractC6879c abstractC6879c) {
        abstractC6879c.mo24585b(INSTANCE);
        abstractC6879c.mo24584a(th);
    }

    public static void error(Throwable th, AbstractC6882f<?> abstractC6882f) {
        abstractC6882f.mo24592b(INSTANCE);
        abstractC6882f.mo24591a(th);
    }

    public static void error(Throwable th, AbstractC6887j<?> abstractC6887j) {
        abstractC6887j.mo10573b(INSTANCE);
        abstractC6887j.mo10572a(th);
    }

    public static void error(Throwable th, AbstractC6892m<?> abstractC6892m) {
        abstractC6892m.mo24623b(INSTANCE);
        abstractC6892m.mo24622a(th);
    }

    @Override // p393d.p394a.p401r.p404c.AbstractC6945c
    public void clear() {
    }

    @Override // p393d.p394a.p398o.AbstractC6901b
    public void dispose() {
    }

    public boolean isDisposed() {
        return this == INSTANCE;
    }

    @Override // p393d.p394a.p401r.p404c.AbstractC6945c
    public boolean isEmpty() {
        return true;
    }

    @Override // p393d.p394a.p401r.p404c.AbstractC6945c
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p393d.p394a.p401r.p404c.AbstractC6945c
    public Object poll() {
        return null;
    }

    @Override // p393d.p394a.p401r.p404c.AbstractC6944b
    public int requestFusion(int i) {
        return i & 2;
    }
}
