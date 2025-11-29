package tencent.p092c9;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tencent.p092c9.ImmutableCollection;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.c9.r */
/* loaded from: classes.dex */
public abstract class ImmutableList<E> extends ImmutableCollection<E> implements List<E>, RandomAccess {

    /* renamed from: b */
    public static final AbstractIndexedListIterator<Object> f6743b = new C1321b(RegularImmutableList.f6711e, 0);

    /* compiled from: ImmutableList.java */
    /* renamed from: tencent.c9.r$a */
    /* loaded from: classes.dex */
    public static final class C1320a<E> extends ImmutableCollection.AbstractC1318a<E> {
        public C1320a() {
            super(4);
        }

        @CanIgnoreReturnValue
        /* renamed from: b */
        public C1320a<E> m9421b(E e) {
            Objects.requireNonNull(e);
            int i = this.f6741b + 1;
            Object[] objArr = this.f6740a;
            if (objArr.length < i) {
                this.f6740a = Arrays.copyOf(objArr, ImmutableCollection.AbstractC1319b.m9432a(objArr.length, i));
                this.f6742c = false;
            } else if (this.f6742c) {
                this.f6740a = (Object[]) objArr.clone();
                this.f6742c = false;
            }
            Object[] objArr2 = this.f6740a;
            int i2 = this.f6741b;
            this.f6741b = i2 + 1;
            objArr2[i2] = e;
            return this;
        }

        /* renamed from: c */
        public ImmutableList<E> m9420c() {
            this.f6742c = true;
            return ImmutableList.m9429p(this.f6740a, this.f6741b);
        }
    }

    /* compiled from: ImmutableList.java */
    /* renamed from: tencent.c9.r$b */
    /* loaded from: classes.dex */
    public static class C1321b<E> extends AbstractIndexedListIterator<E> {

        /* renamed from: c */
        public final ImmutableList<E> f6744c;

        public C1321b(ImmutableList<E> rVar, int i) {
            super(rVar.size(), i);
            this.f6744c = rVar;
        }

        @Override // tencent.p092c9.AbstractIndexedListIterator
        /* renamed from: a */
        public E mo9385a(int i) {
            return this.f6744c.get(i);
        }
    }

    /* compiled from: ImmutableList.java */
    /* renamed from: tencent.c9.r$c */
    /* loaded from: classes.dex */
    public static class C1322c implements Serializable {
        private static final long serialVersionUID = 0;
        public final Object[] elements;

        public C1322c(Object[] objArr) {
            this.elements = objArr;
        }

        public Object readResolve() {
            Object[] objArr = this.elements;
            AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
            if (objArr.length == 0) {
                return RegularImmutableList.f6711e;
            }
            return ImmutableList.m9428q((Object[]) objArr.clone());
        }
    }

    /* compiled from: ImmutableList.java */
    /* renamed from: tencent.c9.r$d */
    /* loaded from: classes.dex */
    public class C1323d extends ImmutableList<E> {

        /* renamed from: c */
        public final transient int f6745c;

        /* renamed from: d */
        public final transient int f6746d;

        public C1323d(int i, int i2) {
            this.f6745c = i;
            this.f6746d = i2;
        }

        @Override // java.util.List
        public E get(int i) {
            AnimatorSetCompat.m2340h(i, this.f6746d);
            return ImmutableList.this.get(i + this.f6745c);
        }

        @Override // tencent.p092c9.ImmutableCollection
        /* renamed from: h */
        public Object[] mo9419h() {
            return ImmutableList.this.mo9419h();
        }

        @Override // tencent.p092c9.ImmutableCollection
        /* renamed from: i */
        public int mo9418i() {
            return ImmutableList.this.mo9417j() + this.f6745c + this.f6746d;
        }

        @Override // tencent.p092c9.ImmutableList, tencent.p092c9.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return listIterator();
        }

        @Override // tencent.p092c9.ImmutableCollection
        /* renamed from: j */
        public int mo9417j() {
            return ImmutableList.this.mo9417j() + this.f6745c;
        }

        @Override // tencent.p092c9.ImmutableCollection
        /* renamed from: l */
        public boolean mo9389l() {
            return true;
        }

        @Override // tencent.p092c9.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator() {
            return listIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f6746d;
        }

        @Override // tencent.p092c9.ImmutableList
        /* renamed from: y */
        public ImmutableList<E> subList(int i, int i2) {
            AnimatorSetCompat.m2330m(i, i2, this.f6746d);
            ImmutableList rVar = ImmutableList.this;
            int i3 = this.f6745c;
            return rVar.subList(i + i3, i2 + i3);
        }

        @Override // tencent.p092c9.ImmutableList, java.util.List
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
            return listIterator(i);
        }
    }

    /* renamed from: o */
    public static <E> ImmutableList<E> m9430o(Object[] objArr) {
        return m9429p(objArr, objArr.length);
    }

    /* renamed from: p */
    public static <E> ImmutableList<E> m9429p(Object[] objArr, int i) {
        if (i == 0) {
            return (ImmutableList<E>) RegularImmutableList.f6711e;
        }
        return new RegularImmutableList(objArr, i);
    }

    /* renamed from: q */
    public static <E> ImmutableList<E> m9428q(Object... objArr) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            AnimatorSetCompat.m2338i(objArr[i], i);
        }
        return m9429p(objArr, objArr.length);
    }

    /* renamed from: r */
    public static <E> ImmutableList<E> m9427r(Collection<? extends E> collection) {
        if (!(collection instanceof ImmutableCollection)) {
            return m9428q(collection.toArray());
        }
        ImmutableList<E> f = ((ImmutableCollection) collection).mo9396f();
        return f.mo9389l() ? m9430o(f.toArray()) : f;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    /* renamed from: v */
    public static <E> ImmutableList<E> m9424v(E e) {
        return m9428q(e);
    }

    /* renamed from: w */
    public static <E> ImmutableList<E> m9423w(E e, E e2) {
        return m9428q(e, e2);
    }

    /* renamed from: x */
    public static <E> ImmutableList<E> m9422x(E e, E e2, E e3, E e4, E e5) {
        return m9428q(e, e2, e3, e4, e5);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // tencent.p092c9.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@NullableDecl Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i = 0; i < size; i++) {
                        if (AnimatorSetCompat.m2379B(get(i), list.get(i))) {
                        }
                    }
                    return true;
                }
                Iterator<E> it = list.iterator();
                for (E e : this) {
                    if (it.hasNext()) {
                        if (!AnimatorSetCompat.m2379B(e, it.next())) {
                        }
                    }
                }
                return !it.hasNext();
            }
        }
        return false;
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: f */
    public final ImmutableList<E> mo9396f() {
        return this;
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: g */
    public int mo9390g(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i + i2] = get(i2);
        }
        return i + size;
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~(get(i2).hashCode() + (i * 31)));
        }
        return i;
    }

    @Override // java.util.List
    public int indexOf(@NullableDecl Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // tencent.p092c9.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(@NullableDecl Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: m */
    public UnmodifiableIterator<E> mo9388m() {
        return listIterator();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: s */
    public AbstractIndexedListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: u */
    public AbstractIndexedListIterator<E> listIterator(int i) {
        AnimatorSetCompat.m2332l(i, size());
        if (isEmpty()) {
            return (AbstractIndexedListIterator<E>) f6743b;
        }
        return new C1321b(this, i);
    }

    @Override // tencent.p092c9.ImmutableCollection
    public Object writeReplace() {
        return new C1322c(toArray());
    }

    /* renamed from: y */
    public ImmutableList<E> subList(int i, int i2) {
        AnimatorSetCompat.m2330m(i, i2, size());
        int i3 = i2 - i;
        if (i3 == size()) {
            return this;
        }
        if (i3 == 0) {
            return (ImmutableList<E>) RegularImmutableList.f6711e;
        }
        return new C1323d(i, i3);
    }
}
