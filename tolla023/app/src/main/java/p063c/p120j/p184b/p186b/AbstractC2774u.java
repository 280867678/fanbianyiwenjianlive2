package p063c.p120j.p184b.p186b;

import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.SortedSet;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p185a.C2669g;

/* renamed from: c.j.b.b.u */
/* loaded from: classes.dex */
public abstract class AbstractC2774u<E> extends AbstractC2751o<E> implements Set<E> {
    @RetainedWith
    @NullableDecl
    @LazyInit

    /* renamed from: b */
    private transient AbstractC2758q<E> f12169b;

    /* renamed from: i */
    public static int m17151i(int i) {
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
        C2669g.m17397e(z, "collection too large");
        return 1073741824;
    }

    /* renamed from: j */
    private static <E> AbstractC2774u<E> m17150j(int i, Object... objArr) {
        if (i != 0) {
            if (i == 1) {
                return m17145o(objArr[0]);
            }
            int m17151i = m17151i(i);
            Object[] objArr2 = new Object[m17151i];
            int i2 = m17151i - 1;
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                Object m17293a = C2724h0.m17293a(objArr[i5], i5);
                int hashCode = m17293a.hashCode();
                int m17227b = C2749n.m17227b(hashCode);
                while (true) {
                    int i6 = m17227b & i2;
                    Object obj = objArr2[i6];
                    if (obj == null) {
                        objArr[i4] = m17293a;
                        objArr2[i6] = m17293a;
                        i3 += hashCode;
                        i4++;
                        break;
                    } else if (obj.equals(m17293a)) {
                        break;
                    } else {
                        m17227b++;
                    }
                }
            }
            Arrays.fill(objArr, i4, i, (Object) null);
            if (i4 == 1) {
                return new C2762q0(objArr[0], i3);
            }
            if (m17151i(i4) < m17151i / 2) {
                return m17150j(i4, objArr);
            }
            if (m17144p(i4, objArr.length)) {
                objArr = Arrays.copyOf(objArr, i4);
            }
            return new C2748m0(objArr, i3, objArr2, i2, i4);
        }
        return m17146n();
    }

    /* renamed from: k */
    public static <E> AbstractC2774u<E> m17149k(Collection<? extends E> collection) {
        if ((collection instanceof AbstractC2774u) && !(collection instanceof SortedSet)) {
            AbstractC2774u<E> abstractC2774u = (AbstractC2774u) collection;
            if (!abstractC2774u.mo17194g()) {
                return abstractC2774u;
            }
        }
        Object[] array = collection.toArray();
        return m17150j(array.length, array);
    }

    /* renamed from: n */
    public static <E> AbstractC2774u<E> m17146n() {
        return C2748m0.f12130c;
    }

    /* renamed from: o */
    public static <E> AbstractC2774u<E> m17145o(E e) {
        return new C2762q0(e);
    }

    /* renamed from: p */
    private static boolean m17144p(int i, int i2) {
        return i < (i2 >> 1) + (i2 >> 2);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o
    /* renamed from: b */
    public AbstractC2758q<E> mo17152b() {
        AbstractC2758q<E> abstractC2758q = this.f12169b;
        if (abstractC2758q == null) {
            AbstractC2758q<E> mo17148l = mo17148l();
            this.f12169b = mo17148l;
            return mo17148l;
        }
        return abstractC2758q;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC2774u) && mo17147m() && ((AbstractC2774u) obj).mo17147m() && hashCode() != obj.hashCode()) {
            return false;
        }
        return C2756p0.m17220a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return C2756p0.m17219b(this);
    }

    @Override // p063c.p120j.p184b.p186b.AbstractC2751o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    /* renamed from: l */
    AbstractC2758q<E> mo17148l() {
        return AbstractC2758q.m17213i(toArray());
    }

    /* renamed from: m */
    boolean mo17147m() {
        return false;
    }
}
