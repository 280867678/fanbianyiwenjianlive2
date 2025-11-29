package p063c.p118i.p182b.p184b;

import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2645g;

/* renamed from: c.i.b.b.u */
/* loaded from: classes.dex */
public abstract class AbstractC2750u<E> extends AbstractC2727o<E> implements Set<E> {
    @RetainedWith
    @NullableDecl
    @LazyInit

    /* renamed from: b */
    private transient AbstractC2734q<E> f12141b;

    /* renamed from: i */
    public static int m16144i(int i) {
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
        C2645g.m16390e(z, "collection too large");
        return 1073741824;
    }

    /* renamed from: j */
    private static <E> AbstractC2750u<E> m16143j(int i, Object... objArr) {
        if (i != 0) {
            if (i == 1) {
                return m16138o(objArr[0]);
            }
            int m16144i = m16144i(i);
            Object[] objArr2 = new Object[m16144i];
            int i2 = m16144i - 1;
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                Object m16286a = C2700h0.m16286a(objArr[i5], i5);
                int hashCode = m16286a.hashCode();
                int m16220b = C2725n.m16220b(hashCode);
                while (true) {
                    int i6 = m16220b & i2;
                    Object obj = objArr2[i6];
                    if (obj == null) {
                        objArr[i4] = m16286a;
                        objArr2[i6] = m16286a;
                        i3 += hashCode;
                        i4++;
                        break;
                    } else if (obj.equals(m16286a)) {
                        break;
                    } else {
                        m16220b++;
                    }
                }
            }
            Arrays.fill(objArr, i4, i, (Object) null);
            if (i4 == 1) {
                return new C2738q0(objArr[0], i3);
            }
            if (m16144i(i4) < m16144i / 2) {
                return m16143j(i4, objArr);
            }
            if (m16137p(i4, objArr.length)) {
                objArr = Arrays.copyOf(objArr, i4);
            }
            return new C2724m0(objArr, i3, objArr2, i2, i4);
        }
        return m16139n();
    }

    /* renamed from: k */
    public static <E> AbstractC2750u<E> m16142k(Collection<? extends E> collection) {
        if ((collection instanceof AbstractC2750u) && !(collection instanceof SortedSet)) {
            AbstractC2750u<E> abstractC2750u = (AbstractC2750u) collection;
            if (!abstractC2750u.mo16187g()) {
                return abstractC2750u;
            }
        }
        Object[] array = collection.toArray();
        return m16143j(array.length, array);
    }

    /* renamed from: n */
    public static <E> AbstractC2750u<E> m16139n() {
        return C2724m0.f12102c;
    }

    /* renamed from: o */
    public static <E> AbstractC2750u<E> m16138o(E e) {
        return new C2738q0(e);
    }

    /* renamed from: p */
    private static boolean m16137p(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o
    /* renamed from: b */
    public AbstractC2734q<E> mo16145b() {
        AbstractC2734q<E> abstractC2734q = this.f12141b;
        if (abstractC2734q == null) {
            AbstractC2734q<E> mo16141l = mo16141l();
            this.f12141b = mo16141l;
            return mo16141l;
        }
        return abstractC2734q;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC2750u) && mo16140m() && ((AbstractC2750u) obj).mo16140m() && hashCode() != obj.hashCode()) {
            return false;
        }
        return C2732p0.m16213a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return C2732p0.m16212b(this);
    }

    @Override // p063c.p118i.p182b.p184b.AbstractC2727o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    /* renamed from: l */
    AbstractC2734q<E> mo16141l() {
        return AbstractC2734q.m16206i(toArray());
    }

    /* renamed from: m */
    boolean mo16140m() {
        return false;
    }
}
