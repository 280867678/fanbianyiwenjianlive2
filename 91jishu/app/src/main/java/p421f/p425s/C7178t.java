package p421f.p425s;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p421f.p423b0.AbstractC7092c;
import p421f.p424c0.C7112h;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.C7261l;
import p421f.p441z.C7287f;

/* renamed from: f.s.t */
/* loaded from: classes2.dex */
public class C7178t extends C7177s {

    /* renamed from: f.s.t$a */
    /* loaded from: classes2.dex */
    public static final class C7179a implements AbstractC7092c<T> {

        /* renamed from: a */
        final /* synthetic */ Iterable f29154a;

        public C7179a(Iterable iterable) {
            this.f29154a = iterable;
        }

        @Override // p421f.p423b0.AbstractC7092c
        public Iterator<T> iterator() {
            return this.f29154a.iterator();
        }
    }

    /* renamed from: A */
    public static /* synthetic */ String m1967A(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7236l abstractC7236l, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i2 & 2) != 0 ? charSequence5 : charSequence2;
        if ((i2 & 4) == 0) {
            charSequence5 = charSequence3;
        }
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            abstractC7236l = null;
        }
        return m1948z(iterable, charSequence, charSequence6, charSequence5, i3, charSequence7, abstractC7236l);
    }

    /* renamed from: B */
    public static <T> T m1966B(List<? extends T> list) {
        int m1979h;
        C7261l.m1863e(list, "$this$last");
        if (!list.isEmpty()) {
            m1979h = C7170l.m1979h(list);
            return list.get(m1979h);
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: C */
    public static <T extends Comparable<? super T>> T m1965C(Iterable<? extends T> iterable) {
        C7261l.m1863e(iterable, "$this$minOrNull");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (next.compareTo(next2) > 0) {
                next = next2;
            }
        }
        return next;
    }

    /* renamed from: D */
    public static <T> List<T> m1964D(Collection<? extends T> collection, Iterable<? extends T> iterable) {
        C7261l.m1863e(collection, "$this$plus");
        C7261l.m1863e(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            C7175q.m1969r(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* renamed from: E */
    public static <T> List<T> m1963E(Collection<? extends T> collection, T t) {
        C7261l.m1863e(collection, "$this$plus");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t);
        return arrayList;
    }

    /* renamed from: F */
    public static <T> T m1962F(Iterable<? extends T> iterable) {
        C7261l.m1863e(iterable, "$this$single");
        if (iterable instanceof List) {
            return (T) m1961G((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        T next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    /* renamed from: G */
    public static final <T> T m1961G(List<? extends T> list) {
        C7261l.m1863e(list, "$this$single");
        int size = list.size();
        if (size != 0) {
            if (size != 1) {
                throw new IllegalArgumentException("List has more than one element.");
            }
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: H */
    public static final <T> List<T> m1960H(Iterable<? extends T> iterable, int i) {
        List<T> m1975l;
        List<T> m1985b;
        List<T> m1958J;
        List<T> m1981f;
        C7261l.m1863e(iterable, "$this$take");
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        } else if (i == 0) {
            m1981f = C7170l.m1981f();
            return m1981f;
        } else {
            if (iterable instanceof Collection) {
                if (i >= ((Collection) iterable).size()) {
                    m1958J = m1958J(iterable);
                    return m1958J;
                } else if (i == 1) {
                    m1985b = C7169k.m1985b(C7168j.m1989v(iterable));
                    return m1985b;
                }
            }
            ArrayList arrayList = new ArrayList(i);
            for (T t : iterable) {
                arrayList.add(t);
                i2++;
                if (i2 == i) {
                    break;
                }
            }
            m1975l = C7170l.m1975l(arrayList);
            return m1975l;
        }
    }

    /* renamed from: I */
    public static final <T, C extends Collection<? super T>> C m1959I(Iterable<? extends T> iterable, C c) {
        C7261l.m1863e(iterable, "$this$toCollection");
        C7261l.m1863e(c, "destination");
        for (T t : iterable) {
            c.add(t);
        }
        return c;
    }

    /* renamed from: J */
    public static <T> List<T> m1958J(Iterable<? extends T> iterable) {
        List<T> m1975l;
        List<T> m1981f;
        List<T> m1985b;
        List<T> m1956L;
        C7261l.m1863e(iterable, "$this$toList");
        if (!(iterable instanceof Collection)) {
            m1975l = C7170l.m1975l(m1957K(iterable));
            return m1975l;
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            m1981f = C7170l.m1981f();
            return m1981f;
        } else if (size != 1) {
            m1956L = m1956L(collection);
            return m1956L;
        } else {
            m1985b = C7169k.m1985b(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
            return m1985b;
        }
    }

    /* renamed from: K */
    public static final <T> List<T> m1957K(Iterable<? extends T> iterable) {
        List<T> m1956L;
        C7261l.m1863e(iterable, "$this$toMutableList");
        if (iterable instanceof Collection) {
            m1956L = m1956L((Collection) iterable);
            return m1956L;
        }
        return (List) m1959I(iterable, new ArrayList());
    }

    /* renamed from: L */
    public static <T> List<T> m1956L(Collection<? extends T> collection) {
        C7261l.m1863e(collection, "$this$toMutableList");
        return new ArrayList(collection);
    }

    /* renamed from: M */
    public static <T> Set<T> m1955M(Iterable<? extends T> iterable) {
        Set<T> m2028b;
        int m2060a;
        C7261l.m1863e(iterable, "$this$toSet");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                m2028b = C7164g0.m2028b();
                return m2028b;
            } else if (size == 1) {
                return C7162f0.m2035a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
            } else {
                m2060a = C7154b0.m2060a(collection.size());
                return (Set) m1959I(iterable, new LinkedHashSet(m2060a));
            }
        }
        return C7164g0.m2027c((Set) m1959I(iterable, new LinkedHashSet()));
    }

    /* renamed from: t */
    public static <T> AbstractC7092c<T> m1954t(Iterable<? extends T> iterable) {
        C7261l.m1863e(iterable, "$this$asSequence");
        return new C7179a(iterable);
    }

    /* renamed from: u */
    public static <T> List<T> m1953u(List<? extends T> list, int i) {
        int m1802b;
        C7261l.m1863e(list, "$this$dropLast");
        if (i >= 0) {
            m1802b = C7287f.m1802b(list.size() - i, 0);
            return m1960H(list, m1802b);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    /* renamed from: v */
    public static <T> T m1952v(Iterable<? extends T> iterable) {
        C7261l.m1863e(iterable, "$this$first");
        if (iterable instanceof List) {
            return (T) C7168j.m1988w((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return it.next();
    }

    /* renamed from: w */
    public static <T> T m1951w(List<? extends T> list) {
        C7261l.m1863e(list, "$this$first");
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: x */
    public static final <T, A extends Appendable> A m1950x(Iterable<? extends T> iterable, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7236l<? super T, ? extends CharSequence> abstractC7236l) {
        C7261l.m1863e(iterable, "$this$joinTo");
        C7261l.m1863e(a, "buffer");
        C7261l.m1863e(charSequence, "separator");
        C7261l.m1863e(charSequence2, "prefix");
        C7261l.m1863e(charSequence3, "postfix");
        C7261l.m1863e(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (T t : iterable) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            C7112h.m2159a(a, t, abstractC7236l);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    /* renamed from: y */
    public static /* synthetic */ Appendable m1949y(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7236l abstractC7236l, int i2, Object obj) {
        String str = (i2 & 2) != 0 ? ", " : charSequence;
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i2 & 4) != 0 ? charSequence5 : charSequence2;
        if ((i2 & 8) == 0) {
            charSequence5 = charSequence3;
        }
        return m1950x(iterable, appendable, str, charSequence6, charSequence5, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? "..." : charSequence4, (i2 & 64) != 0 ? null : abstractC7236l);
    }

    /* renamed from: z */
    public static final <T> String m1948z(Iterable<? extends T> iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7236l<? super T, ? extends CharSequence> abstractC7236l) {
        C7261l.m1863e(iterable, "$this$joinToString");
        C7261l.m1863e(charSequence, "separator");
        C7261l.m1863e(charSequence2, "prefix");
        C7261l.m1863e(charSequence3, "postfix");
        C7261l.m1863e(charSequence4, "truncated");
        String sb = ((StringBuilder) m1950x(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, abstractC7236l)).toString();
        C7261l.m1864d(sb, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb;
    }
}
