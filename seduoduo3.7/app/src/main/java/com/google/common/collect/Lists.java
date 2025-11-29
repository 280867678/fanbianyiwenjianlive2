package com.google.common.collect;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.AbstractList;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* loaded from: classes2.dex */
public final class Lists {

    /* renamed from: com.google.common.collect.Lists$1 */
    /* loaded from: classes2.dex */
    public final class C36121 extends RandomAccessListWrapper<E> {
        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator(int i) {
            return this.f25206a.listIterator(i);
        }
    }

    /* renamed from: com.google.common.collect.Lists$2 */
    /* loaded from: classes2.dex */
    public final class C36132 extends AbstractListWrapper<E> {
        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator(int i) {
            return this.f25206a.listIterator(i);
        }
    }

    /* loaded from: classes2.dex */
    private static class AbstractListWrapper<E> extends AbstractList<E> {

        /* renamed from: a */
        public final List<E> f25206a;

        @Override // java.util.AbstractList, java.util.List
        public void add(int i, E e) {
            this.f25206a.add(i, e);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i, Collection<? extends E> collection) {
            return this.f25206a.addAll(i, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return this.f25206a.contains(obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int i) {
            return this.f25206a.get(i);
        }

        @Override // java.util.AbstractList, java.util.List
        public E remove(int i) {
            return this.f25206a.remove(i);
        }

        @Override // java.util.AbstractList, java.util.List
        public E set(int i, E e) {
            return this.f25206a.set(i, e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f25206a.size();
        }
    }

    /* loaded from: classes2.dex */
    private static final class CharSequenceAsList extends AbstractList<Character> {

        /* renamed from: a */
        public final CharSequence f25207a;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f25207a.length();
        }

        @Override // java.util.AbstractList, java.util.List
        public Character get(int i) {
            Preconditions.m19038a(i, size());
            return Character.valueOf(this.f25207a.charAt(i));
        }
    }

    /* loaded from: classes2.dex */
    private static class OnePlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {

        /* renamed from: a */
        public final E f25208a;

        /* renamed from: b */
        public final E[] f25209b;

        @Override // java.util.AbstractList, java.util.List
        public E get(int i) {
            Preconditions.m19038a(i, size());
            return i == 0 ? this.f25208a : this.f25209b[i - 1];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return IntMath.m17235e(this.f25209b.length, 1);
        }
    }

    /* loaded from: classes2.dex */
    private static class Partition<T> extends AbstractList<List<T>> {

        /* renamed from: a */
        public final List<T> f25210a;

        /* renamed from: b */
        public final int f25211b;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f25210a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return IntMath.m17241a(this.f25210a.size(), this.f25211b, RoundingMode.CEILING);
        }

        @Override // java.util.AbstractList, java.util.List
        public List<T> get(int i) {
            Preconditions.m19038a(i, size());
            int i2 = this.f25211b;
            int i3 = i * i2;
            return this.f25210a.subList(i3, Math.min(i2 + i3, this.f25210a.size()));
        }
    }

    /* loaded from: classes2.dex */
    private static class RandomAccessListWrapper<E> extends AbstractListWrapper<E> implements RandomAccess {
    }

    /* loaded from: classes2.dex */
    private static class RandomAccessPartition<T> extends Partition<T> implements RandomAccess {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class RandomAccessReverseList<T> extends ReverseList<T> implements RandomAccess {
        public RandomAccessReverseList(List<T> list) {
            super(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class ReverseList<T> extends AbstractList<T> {

        /* renamed from: a */
        public final List<T> f25212a;

        public ReverseList(List<T> list) {
            Preconditions.m19035a(list);
            this.f25212a = list;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i, T t) {
            this.f25212a.add(m18183e(i), t);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f25212a.clear();
        }

        /* renamed from: d */
        public final int m18184d(int i) {
            int size = size();
            Preconditions.m19038a(i, size);
            return (size - 1) - i;
        }

        /* renamed from: e */
        public final int m18183e(int i) {
            int size = size();
            Preconditions.m19022b(i, size);
            return size - i;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i) {
            return this.f25212a.get(m18184d(i));
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i) {
            final ListIterator<T> listIterator = this.f25212a.listIterator(m18183e(i));
            return new ListIterator<T>() { // from class: com.google.common.collect.Lists.ReverseList.1

                /* renamed from: a */
                public boolean f25213a;

                @Override // java.util.ListIterator
                public void add(T t) {
                    listIterator.add(t);
                    listIterator.previous();
                    this.f25213a = false;
                }

                @Override // java.util.ListIterator, java.util.Iterator
                public boolean hasNext() {
                    return listIterator.hasPrevious();
                }

                @Override // java.util.ListIterator
                public boolean hasPrevious() {
                    return listIterator.hasNext();
                }

                @Override // java.util.ListIterator, java.util.Iterator
                public T next() {
                    if (hasNext()) {
                        this.f25213a = true;
                        return (T) listIterator.previous();
                    }
                    throw new NoSuchElementException();
                }

                @Override // java.util.ListIterator
                public int nextIndex() {
                    return ReverseList.this.m18183e(listIterator.nextIndex());
                }

                @Override // java.util.ListIterator
                public T previous() {
                    if (hasPrevious()) {
                        this.f25213a = true;
                        return (T) listIterator.next();
                    }
                    throw new NoSuchElementException();
                }

                @Override // java.util.ListIterator
                public int previousIndex() {
                    return nextIndex() - 1;
                }

                @Override // java.util.ListIterator, java.util.Iterator
                public void remove() {
                    CollectPreconditions.m18681a(this.f25213a);
                    listIterator.remove();
                    this.f25213a = false;
                }

                @Override // java.util.ListIterator
                public void set(T t) {
                    Preconditions.m19019b(this.f25213a);
                    listIterator.set(t);
                }
            };
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i) {
            return this.f25212a.remove(m18184d(i));
        }

        @Override // java.util.AbstractList
        public void removeRange(int i, int i2) {
            subList(i, i2).clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public T set(int i, T t) {
            return this.f25212a.set(m18184d(i), t);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f25212a.size();
        }

        @Override // java.util.AbstractList, java.util.List
        public List<T> subList(int i, int i2) {
            Preconditions.m19021b(i, i2, size());
            return Lists.m18197a((List) this.f25212a.subList(m18183e(i2), m18183e(i)));
        }

        /* renamed from: a */
        public List<T> m18186a() {
            return this.f25212a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class StringAsImmutableList extends ImmutableList<Character> {

        /* renamed from: c */
        public final String f25215c;

        public StringAsImmutableList(String str) {
            this.f25215c = str;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int indexOf(Object obj) {
            if (obj instanceof Character) {
                return this.f25215c.indexOf(((Character) obj).charValue());
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public int lastIndexOf(Object obj) {
            if (obj instanceof Character) {
                return this.f25215c.lastIndexOf(((Character) obj).charValue());
            }
            return -1;
        }

        @Override // com.google.common.collect.ImmutableCollection
        /* renamed from: m */
        public boolean mo17728m() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f25215c.length();
        }

        @Override // java.util.List
        public Character get(int i) {
            Preconditions.m19038a(i, size());
            return Character.valueOf(this.f25215c.charAt(i));
        }

        @Override // com.google.common.collect.ImmutableList, java.util.List
        public ImmutableList<Character> subList(int i, int i2) {
            Preconditions.m19021b(i, i2, size());
            return Lists.m18199a(this.f25215c.substring(i, i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class TransformingRandomAccessList<F, T> extends AbstractList<T> implements RandomAccess, Serializable {

        /* renamed from: a */
        public final List<F> f25216a;

        /* renamed from: b */
        public final Function<? super F, ? extends T> f25217b;

        public TransformingRandomAccessList(List<F> list, Function<? super F, ? extends T> function) {
            Preconditions.m19035a(list);
            this.f25216a = list;
            Preconditions.m19035a(function);
            this.f25217b = function;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f25216a.clear();
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i) {
            return this.f25217b.apply((F) this.f25216a.get(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            return this.f25216a.isEmpty();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<T> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i) {
            return new TransformedListIterator<F, T>(this.f25216a.listIterator(i)) { // from class: com.google.common.collect.Lists.TransformingRandomAccessList.1
                @Override // com.google.common.collect.TransformedIterator
                /* renamed from: a */
                public T mo17646a(F f) {
                    return TransformingRandomAccessList.this.f25217b.apply(f);
                }
            };
        }

        @Override // java.util.AbstractList, java.util.List
        public T remove(int i) {
            return this.f25217b.apply((F) this.f25216a.remove(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f25216a.size();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class TransformingSequentialList<F, T> extends AbstractSequentialList<T> implements Serializable {

        /* renamed from: a */
        public final List<F> f25218a;

        /* renamed from: b */
        public final Function<? super F, ? extends T> f25219b;

        public TransformingSequentialList(List<F> list, Function<? super F, ? extends T> function) {
            Preconditions.m19035a(list);
            this.f25218a = list;
            Preconditions.m19035a(function);
            this.f25219b = function;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f25218a.clear();
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<T> listIterator(int i) {
            return new TransformedListIterator<F, T>(this.f25218a.listIterator(i)) { // from class: com.google.common.collect.Lists.TransformingSequentialList.1
                @Override // com.google.common.collect.TransformedIterator
                /* renamed from: a */
                public T mo17646a(F f) {
                    return TransformingSequentialList.this.f25219b.apply(f);
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f25218a.size();
        }
    }

    /* loaded from: classes2.dex */
    private static class TwoPlusArrayList<E> extends AbstractList<E> implements Serializable, RandomAccess {

        /* renamed from: a */
        public final E f25220a;

        /* renamed from: b */
        public final E f25221b;

        /* renamed from: c */
        public final E[] f25222c;

        @Override // java.util.AbstractList, java.util.List
        public E get(int i) {
            if (i == 0) {
                return this.f25220a;
            }
            if (i == 1) {
                return this.f25221b;
            }
            Preconditions.m19038a(i, size());
            return this.f25222c[i - 2];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return IntMath.m17235e(this.f25222c.length, 2);
        }
    }

    /* renamed from: a */
    public static <E> ArrayList<E> m18202a() {
        return new ArrayList<>();
    }

    /* renamed from: b */
    public static <E> ArrayList<E> m18192b(Iterable<? extends E> iterable) {
        Preconditions.m19035a(iterable);
        if (iterable instanceof Collection) {
            return new ArrayList<>(Collections2.m18678a(iterable));
        }
        return m18198a(iterable.iterator());
    }

    /* renamed from: c */
    public static <E> ArrayList<E> m18190c(int i) {
        return new ArrayList<>(m18201a(i));
    }

    /* renamed from: d */
    public static int m18188d(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return m18187e(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (Objects.m19052a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    /* renamed from: e */
    public static int m18187e(List<?> list, Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static <E> ArrayList<E> m18198a(Iterator<? extends E> it) {
        ArrayList<E> a = m18202a();
        Iterators.m18285a(a, it);
        return a;
    }

    /* renamed from: c */
    public static int m18189c(List<?> list, Object obj) {
        int size = list.size();
        int i = 0;
        if (obj == null) {
            while (i < size) {
                if (list.get(i) == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        while (i < size) {
            if (obj.equals(list.get(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @VisibleForTesting
    /* renamed from: a */
    public static int m18201a(int i) {
        CollectPreconditions.m18684a(i, "arraySize");
        return Ints.m17124b(i + 5 + (i / 10));
    }

    /* renamed from: b */
    public static <E> ArrayList<E> m18193b(int i) {
        CollectPreconditions.m18684a(i, "initialArraySize");
        return new ArrayList<>(i);
    }

    /* renamed from: a */
    public static <F, T> List<T> m18196a(List<F> list, Function<? super F, ? extends T> function) {
        return list instanceof RandomAccess ? new TransformingRandomAccessList(list, function) : new TransformingSequentialList(list, function);
    }

    /* renamed from: a */
    public static ImmutableList<Character> m18199a(String str) {
        Preconditions.m19035a(str);
        return new StringAsImmutableList(str);
    }

    /* renamed from: b */
    public static <E> LinkedList<E> m18194b() {
        return new LinkedList<>();
    }

    /* renamed from: a */
    public static <T> List<T> m18197a(List<T> list) {
        if (list instanceof ImmutableList) {
            return ((ImmutableList) list).mo18408p();
        }
        if (list instanceof ReverseList) {
            return ((ReverseList) list).m18186a();
        }
        if (list instanceof RandomAccess) {
            return new RandomAccessReverseList(list);
        }
        return new ReverseList(list);
    }

    /* renamed from: b */
    public static int m18191b(List<?> list, Object obj) {
        if (list instanceof RandomAccess) {
            return m18189c(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (Objects.m19052a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static boolean m18195a(List<?> list, Object obj) {
        Preconditions.m19035a(list);
        if (obj == list) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return Iterators.m18267b(list.iterator(), (Iterator<?>) list2.iterator());
        }
        for (int i = 0; i < size; i++) {
            if (!Objects.m19052a(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static <T> List<T> m18200a(Iterable<T> iterable) {
        return (List) iterable;
    }
}
