package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Function;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import java.util.Iterator;

/* loaded from: classes2.dex */
public abstract class FluentIterable<E> implements Iterable<E> {

    /* renamed from: a */
    public final Optional<Iterable<E>> f24952a;

    /* renamed from: com.google.common.collect.FluentIterable$2 */
    /* loaded from: classes2.dex */
    public final class C35602 extends FluentIterable<T> {

        /* renamed from: b */
        public final /* synthetic */ Iterable f24954b;

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.m18264c(Iterators.m18281a(this.f24954b.iterator(), Iterables.m18312a()));
        }
    }

    /* loaded from: classes2.dex */
    private static class FromIterableFunction<E> implements Function<Iterable<E>, FluentIterable<E>> {
        /* renamed from: a */
        public FluentIterable<E> apply(Iterable<E> iterable) {
            return FluentIterable.m18501a(iterable);
        }
    }

    public FluentIterable() {
        this.f24952a = Optional.m19049b();
    }

    /* renamed from: a */
    public final Iterable<E> m18504a() {
        return this.f24952a.mo18997c(this);
    }

    @GwtIncompatible
    /* renamed from: b */
    public final E[] m18498b(Class<E> cls) {
        return (E[]) Iterables.m18296b((Iterable) m18504a(), (Class) cls);
    }

    /* renamed from: e */
    public final ImmutableSet<E> m18497e() {
        return ImmutableSet.m18367a(m18504a());
    }

    public final Optional<E> first() {
        Iterator<E> it = m18504a().iterator();
        return it.hasNext() ? Optional.m19048b(it.next()) : Optional.m19049b();
    }

    public String toString() {
        return Iterables.m18292d(m18504a());
    }

    /* renamed from: a */
    public static <E> FluentIterable<E> m18501a(final Iterable<E> iterable) {
        return iterable instanceof FluentIterable ? (FluentIterable) iterable : new FluentIterable<E>(iterable) { // from class: com.google.common.collect.FluentIterable.1
            @Override // java.lang.Iterable
            public Iterator<E> iterator() {
                return iterable.iterator();
            }
        };
    }

    public FluentIterable(Iterable<E> iterable) {
        Preconditions.m19035a(iterable);
        this.f24952a = Optional.m19050a(this == iterable ? null : iterable);
    }

    @Beta
    /* renamed from: a */
    public static <T> FluentIterable<T> m18500a(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return m18499a(iterable, iterable2);
    }

    /* renamed from: a */
    public static <T> FluentIterable<T> m18499a(final Iterable<? extends T>... iterableArr) {
        for (Iterable<? extends T> iterable : iterableArr) {
            Preconditions.m19035a(iterable);
        }
        return new FluentIterable<T>() { // from class: com.google.common.collect.FluentIterable.3
            @Override // java.lang.Iterable
            public Iterator<T> iterator() {
                return Iterators.m18264c(new AbstractIndexedListIterator<Iterator<? extends T>>(iterableArr.length) { // from class: com.google.common.collect.FluentIterable.3.1
                    @Override // com.google.common.collect.AbstractIndexedListIterator
                    /* renamed from: a */
                    public Iterator<? extends T> mo17732a(int i) {
                        return iterableArr[i].iterator();
                    }
                });
            }
        };
    }

    /* renamed from: a */
    public final FluentIterable<E> m18503a(Predicate<? super E> predicate) {
        return m18501a(Iterables.m18297b((Iterable) m18504a(), (Predicate) predicate));
    }

    @GwtIncompatible
    /* renamed from: a */
    public final <T> FluentIterable<T> m18502a(Class<T> cls) {
        return m18501a(Iterables.m18306a((Iterable<?>) m18504a(), (Class) cls));
    }
}
