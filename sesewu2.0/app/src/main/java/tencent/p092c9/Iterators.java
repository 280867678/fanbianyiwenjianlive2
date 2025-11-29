package tencent.p092c9;

import java.util.NoSuchElementException;

/* renamed from: tencent.c9.x */
/* loaded from: classes.dex */
public final class Iterators extends UnmodifiableIterator<T> {

    /* renamed from: a */
    public boolean f6766a;

    /* renamed from: b */
    public final /* synthetic */ Object f6767b;

    public Iterators(Object obj) {
        this.f6767b = obj;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return !this.f6766a;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    @Override // java.util.Iterator
    public T next() {
        if (!this.f6766a) {
            this.f6766a = true;
            return this.f6767b;
        }
        throw new NoSuchElementException();
    }
}
