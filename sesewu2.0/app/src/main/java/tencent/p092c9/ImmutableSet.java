package tencent.p092c9;

import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.c9.w */
/* loaded from: classes.dex */
public abstract class ImmutableSet<E> extends ImmutableCollection<E> implements Set<E> {

    /* renamed from: c */
    public static final /* synthetic */ int f6764c = 0;
    @RetainedWith
    @NullableDecl
    @LazyInit

    /* renamed from: b */
    public transient ImmutableList<E> f6765b;

    /* compiled from: ImmutableSet.java */
    /* renamed from: tencent.c9.w$a */
    /* loaded from: classes.dex */
    public static class C1334a implements Serializable {
        private static final long serialVersionUID = 0;
        public final Object[] elements;

        public C1334a(Object[] objArr) {
            this.elements = objArr;
        }

        public Object readResolve() {
            return ImmutableSet.m9392r(this.elements);
        }
    }

    /* renamed from: o */
    public static int m9395o(int i) {
        int max = Math.max(i, 2);
        boolean z = true;
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1) << 1;
            while (highestOneBit * 0.7d < max) {
                highestOneBit <<= 1;
            }
            return highestOneBit;
        }
        if (max >= 1073741824) {
            z = false;
        }
        AnimatorSetCompat.m2344f(z, "collection too large");
        return 1073741824;
    }

    /* renamed from: p */
    public static <E> ImmutableSet<E> m9394p(int i, Object... objArr) {
        if (i == 0) {
            return RegularImmutableSet.f6731i;
        }
        boolean z = false;
        if (i == 1) {
            return new SingletonImmutableSet(objArr[0]);
        }
        int o = m9395o(i);
        Object[] objArr2 = new Object[o];
        int i2 = o - 1;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            Object obj = objArr[i5];
            AnimatorSetCompat.m2338i(obj, i5);
            int hashCode = obj.hashCode();
            int t0 = AnimatorSetCompat.m2315t0(hashCode);
            while (true) {
                int i6 = t0 & i2;
                Object obj2 = objArr2[i6];
                if (obj2 == null) {
                    i4++;
                    objArr[i4] = obj;
                    objArr2[i6] = obj;
                    i3 += hashCode;
                    break;
                } else if (obj2.equals(obj)) {
                    break;
                } else {
                    t0++;
                }
            }
        }
        Arrays.fill(objArr, i4, i, (Object) null);
        if (i4 == 1) {
            return new SingletonImmutableSet(objArr[0], i3);
        }
        if (m9395o(i4) < o / 2) {
            return m9394p(i4, objArr);
        }
        int length = objArr.length;
        if (i4 < (length >> 1) + (length >> 2)) {
            z = true;
        }
        if (z) {
            objArr = Arrays.copyOf(objArr, i4);
        }
        return new RegularImmutableSet(objArr, i3, objArr2, i2, i4);
    }

    /* renamed from: q */
    public static <E> ImmutableSet<E> m9393q(Collection<? extends E> collection) {
        if ((collection instanceof ImmutableSet) && !(collection instanceof SortedSet)) {
            ImmutableSet<E> wVar = (ImmutableSet) collection;
            if (!wVar.mo9389l()) {
                return wVar;
            }
        }
        Object[] array = collection.toArray();
        return m9394p(array.length, array);
    }

    /* renamed from: r */
    public static <E> ImmutableSet<E> m9392r(E[] eArr) {
        int length = eArr.length;
        if (length == 0) {
            return RegularImmutableSet.f6731i;
        }
        if (length != 1) {
            return m9394p(eArr.length, (Object[]) eArr.clone());
        }
        return new SingletonImmutableSet(eArr[0]);
    }

    /* renamed from: v */
    public static <E> ImmutableSet<E> m9391v(E e, E e2, E e3) {
        return m9394p(3, e, e2, e3);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof ImmutableSet) && mo9386u() && ((ImmutableSet) obj).mo9386u() && hashCode() != obj.hashCode()) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // tencent.p092c9.ImmutableCollection
    /* renamed from: f */
    public ImmutableList<E> mo9396f() {
        ImmutableList<E> rVar = this.f6765b;
        if (rVar != null) {
            return rVar;
        }
        ImmutableList<E> s = mo9387s();
        this.f6765b = s;
        return s;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return Collections2.m9456a(this);
    }

    @Override // tencent.p092c9.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    /* renamed from: s */
    public ImmutableList<E> mo9387s() {
        return ImmutableList.m9430o(toArray());
    }

    /* renamed from: u */
    public boolean mo9386u() {
        return false;
    }

    @Override // tencent.p092c9.ImmutableCollection
    public Object writeReplace() {
        return new C1334a(toArray());
    }
}
