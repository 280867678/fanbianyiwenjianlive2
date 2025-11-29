package com.p042a.p043a.p044a;

import com.p042a.p043a.C2363i;
import java.util.Comparator;

@AbstractC2142n
/* renamed from: com.a.a.a.c */
/* loaded from: classes2.dex */
public interface AbstractC2107c<T> extends AbstractC2094b<T, T, T> {

    /* renamed from: com.a.a.a.c$a */
    /* loaded from: classes2.dex */
    public static class C2108a {
        private C2108a() {
        }

        /* renamed from: a */
        public static <T> AbstractC2107c<T> m68379a(final Comparator<? super T> comparator) {
            C2363i.m67994b(comparator);
            return new AbstractC2107c<T>() { // from class: com.a.a.a.c.a.1
                @Override // com.p042a.p043a.p044a.AbstractC2094b
                /* renamed from: a */
                public T mo68377a(T t, T t2) {
                    return comparator.compare(t, t2) <= 0 ? t : t2;
                }
            };
        }

        /* renamed from: b */
        public static <T> AbstractC2107c<T> m68378b(final Comparator<? super T> comparator) {
            C2363i.m67994b(comparator);
            return new AbstractC2107c<T>() { // from class: com.a.a.a.c.a.2
                @Override // com.p042a.p043a.p044a.AbstractC2094b
                /* renamed from: a */
                public T mo68377a(T t, T t2) {
                    return comparator.compare(t, t2) >= 0 ? t : t2;
                }
            };
        }
    }
}
