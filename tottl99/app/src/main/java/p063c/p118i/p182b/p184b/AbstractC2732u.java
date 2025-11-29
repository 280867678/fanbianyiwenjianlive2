package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2627g;

/* renamed from: c.i.b.b.u */
/* loaded from: classes.dex */
public abstract class AbstractC2732u<E> extends AbstractC2709o<E> implements Set<E> {
    @RetainedWith
    @NullableDecl
    @LazyInit

    /* renamed from: b */
    private transient AbstractC2716q<E> f12135b;

    /* renamed from: i */
    public static int m13395i(int i) {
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
        C2627g.m13058e(z, "collection too large");
        return 1073741824;
    }

    /* renamed from: j */
    private static <E> AbstractC2732u<E> m13396j(int i, Object... objArr) {
        if (i != 0) {
            if (i == 1) {
                return m13399o(objArr[0]);
            }
            int m13395i = m13395i(i);
            Object[] objArr2 = new Object[m13395i];
            int i2 = m13395i - 1;
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                Object m13192a = C2682h0.m13192a(objArr[i5], i5);
                int hashCode = m13192a.hashCode();
                int m13301b = C2707n.m13301b(hashCode);
                while (true) {
                    int i6 = m13301b & i2;
                    Object obj = objArr2[i6];
                    if (obj == null) {
                        objArr[i4] = m13192a;
                        objArr2[i6] = m13192a;
                        i3 += hashCode;
                        i4++;
                        break;
                    } else if (obj.equals(m13192a)) {
                        break;
                    } else {
                        m13301b++;
                    }
                }
            }
            Arrays.fill(objArr, i4, i, (Object) null);
            if (i4 == 1) {
                return new C2720q0(objArr[0], i3);
            }
            if (m13395i(i4) < m13395i / 2) {
                return m13396j(i4, objArr);
            }
            if (m13400p(i4, objArr.length)) {
                objArr = Arrays.copyOf(objArr, i4);
            }
            return new C2706m0(objArr, i3, objArr2, i2, i4);
        }
        return m13398n();
    }

    /* renamed from: k */
    public static <E> AbstractC2732u<E> m13397k(Collection<? extends E> collection) {
        if ((collection instanceof AbstractC2732u) && !(collection instanceof SortedSet)) {
            AbstractC2732u<E> abstractC2732u = (AbstractC2732u) collection;
            if (!abstractC2732u.mo9686g()) {
                return abstractC2732u;
            }
        }
        Object[] array = collection.toArray();
        return m13396j(array.length, array);
    }

    /* renamed from: n */
    public static <E> AbstractC2732u<E> m13398n() {
        return C2706m0.f12096c;
    }

    /* renamed from: o */
    public static <E> AbstractC2732u<E> m13399o(E e) {
        return new C2720q0(e);
    }

    /* renamed from: p */
    private static boolean m13400p(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o
    /* renamed from: b */
    public AbstractC2716q<E> mo9710b() {
        AbstractC2716q<E> abstractC2716q = this.f12135b;
        if (abstractC2716q == null) {
            AbstractC2716q<E> mo9705l = mo9705l();
            this.f12135b = mo9705l;
            return mo9705l;
        }
        return abstractC2716q;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC2732u) && mo9715m() && ((AbstractC2732u) obj).mo9715m() && hashCode() != obj.hashCode()) {
            return false;
        }
        return C2714p0.m13316a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return C2714p0.m13317b(this);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2709o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    /* renamed from: l */
    AbstractC2716q<E> mo9705l() {
        return AbstractC2716q.m13323i(toArray());
    }

    /* renamed from: m */
    boolean mo9715m() {
        return false;
    }
}
