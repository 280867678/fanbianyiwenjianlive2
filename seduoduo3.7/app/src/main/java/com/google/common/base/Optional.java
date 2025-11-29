package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class Optional<T> implements Serializable {

    /* renamed from: com.google.common.base.Optional$1 */
    /* loaded from: classes.dex */
    public final class C34691 implements Iterable<T> {

        /* renamed from: a */
        public final /* synthetic */ Iterable f24449a;

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new AbstractIterator<T>() { // from class: com.google.common.base.Optional.1.1

                /* renamed from: c */
                public final Iterator<? extends Optional<? extends T>> f24450c;

                {
                    Iterator it = C34691.this.f24449a.iterator();
                    Preconditions.m19035a(it);
                    this.f24450c = (Iterator<T>) it;
                }

                @Override // com.google.common.base.AbstractIterator
                /* renamed from: a */
                public T mo18975a() {
                    while (this.f24450c.hasNext()) {
                        Optional<? extends T> next = this.f24450c.next();
                        if (next.mo18996d()) {
                            return next.mo18998c();
                        }
                    }
                    return m19145c();
                }
            };
        }
    }

    /* renamed from: a */
    public static <T> Optional<T> m19050a(T t) {
        return t == null ? m19049b() : new Present(t);
    }

    /* renamed from: b */
    public static <T> Optional<T> m19049b() {
        return Absent.m19146f();
    }

    /* renamed from: c */
    public abstract T mo18998c();

    /* renamed from: c */
    public abstract T mo18997c(T t);

    /* renamed from: d */
    public abstract boolean mo18996d();

    /* renamed from: e */
    public abstract T mo18995e();

    /* renamed from: b */
    public static <T> Optional<T> m19048b(T t) {
        Preconditions.m19035a(t);
        return new Present(t);
    }
}
