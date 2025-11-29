package p426f.p430s;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import p426f.p428b0.AbstractC7434c;
import p426f.p429c0.C7454h;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.C7603l;
import p426f.p446z.C7630f;

/* renamed from: f.s.t */
/* loaded from: classes2.dex */
public class C7520t extends C7519s {

    /* renamed from: f.s.t$a */
    /* loaded from: classes2.dex */
    public static final class C7521a implements AbstractC7434c<T> {

        /* renamed from: a */
        final /* synthetic */ Iterable f29912a;

        public C7521a(Iterable iterable) {
            this.f29912a = iterable;
        }

        @Override // p426f.p428b0.AbstractC7434c
        public Iterator<T> iterator() {
            return this.f29912a.iterator();
        }
    }

    /* renamed from: A */
    public static /* synthetic */ Appendable m2085A(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7578l abstractC7578l, int i2, Object obj) {
        String str = (i2 & 2) != 0 ? ", " : charSequence;
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i2 & 4) != 0 ? charSequence5 : charSequence2;
        if ((i2 & 8) == 0) {
            charSequence5 = charSequence3;
        }
        return m2065z(iterable, appendable, str, charSequence6, charSequence5, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? "..." : charSequence4, (i2 & 64) != 0 ? null : abstractC7578l);
    }

    /* renamed from: B */
    public static final <T> String m2084B(Iterable<? extends T> iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7578l<? super T, ? extends CharSequence> abstractC7578l) {
        C7603l.m1980e(iterable, "$this$joinToString");
        C7603l.m1980e(charSequence, "separator");
        C7603l.m1980e(charSequence2, "prefix");
        C7603l.m1980e(charSequence3, "postfix");
        C7603l.m1980e(charSequence4, "truncated");
        String sb = ((StringBuilder) m2065z(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, abstractC7578l)).toString();
        C7603l.m1981d(sb, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb;
    }

    /* renamed from: C */
    public static /* synthetic */ String m2083C(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7578l abstractC7578l, int i2, Object obj) {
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
            abstractC7578l = null;
        }
        return m2084B(iterable, charSequence, charSequence6, charSequence5, i3, charSequence7, abstractC7578l);
    }

    /* renamed from: D */
    public static <T> T m2082D(List<? extends T> list) {
        int m2098i;
        C7603l.m1980e(list, "$this$last");
        if (!list.isEmpty()) {
            m2098i = C7512l.m2098i(list);
            return list.get(m2098i);
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: E */
    public static <T extends Comparable<? super T>> T m2081E(Iterable<? extends T> iterable) {
        C7603l.m1980e(iterable, "$this$minOrNull");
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

    /* renamed from: F */
    public static <T> List<T> m2080F(Collection<? extends T> collection, Iterable<? extends T> iterable) {
        C7603l.m1980e(collection, "$this$plus");
        C7603l.m1980e(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            C7517q.m2087t(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* renamed from: G */
    public static <T> List<T> m2079G(Collection<? extends T> collection, T t) {
        C7603l.m1980e(collection, "$this$plus");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t);
        return arrayList;
    }

    /* renamed from: H */
    public static <T> T m2078H(Iterable<? extends T> iterable) {
        C7603l.m1980e(iterable, "$this$single");
        if (iterable instanceof List) {
            return (T) m2077I((List) iterable);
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

    /* renamed from: I */
    public static final <T> T m2077I(List<? extends T> list) {
        C7603l.m1980e(list, "$this$single");
        int size = list.size();
        if (size != 0) {
            if (size != 1) {
                throw new IllegalArgumentException("List has more than one element.");
            }
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: J */
    public static <T extends Comparable<? super T>> List<T> m2076J(Iterable<? extends T> iterable) {
        List<T> m2158b;
        List<T> m2073M;
        C7603l.m1980e(iterable, "$this$sorted");
        if (!(iterable instanceof Collection)) {
            List<T> m2072N = m2072N(iterable);
            C7516p.m2089r(m2072N);
            return m2072N;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            m2073M = m2073M(iterable);
            return m2073M;
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        Comparable[] comparableArr = (Comparable[]) array;
        C7505g.m2152h(comparableArr);
        m2158b = C7505g.m2158b(comparableArr);
        return m2158b;
    }

    /* renamed from: K */
    public static final <T> List<T> m2075K(Iterable<? extends T> iterable, int i) {
        List<T> m2094m;
        List<T> m2105b;
        List<T> m2073M;
        List<T> m2100g;
        C7603l.m1980e(iterable, "$this$take");
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        } else if (i == 0) {
            m2100g = C7512l.m2100g();
            return m2100g;
        } else {
            if (iterable instanceof Collection) {
                if (i >= ((Collection) iterable).size()) {
                    m2073M = m2073M(iterable);
                    return m2073M;
                } else if (i == 1) {
                    m2105b = C7511k.m2105b(C7510j.m2108x(iterable));
                    return m2105b;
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
            m2094m = C7512l.m2094m(arrayList);
            return m2094m;
        }
    }

    /* renamed from: L */
    public static final <T, C extends Collection<? super T>> C m2074L(Iterable<? extends T> iterable, C c) {
        C7603l.m1980e(iterable, "$this$toCollection");
        C7603l.m1980e(c, "destination");
        for (T t : iterable) {
            c.add(t);
        }
        return c;
    }

    /* renamed from: M */
    public static <T> List<T> m2073M(Iterable<? extends T> iterable) {
        List<T> m2094m;
        List<T> m2100g;
        List<T> m2105b;
        List<T> m2071O;
        C7603l.m1980e(iterable, "$this$toList");
        if (!(iterable instanceof Collection)) {
            m2094m = C7512l.m2094m(m2072N(iterable));
            return m2094m;
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            m2100g = C7512l.m2100g();
            return m2100g;
        } else if (size != 1) {
            m2071O = m2071O(collection);
            return m2071O;
        } else {
            m2105b = C7511k.m2105b(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
            return m2105b;
        }
    }

    /* renamed from: N */
    public static final <T> List<T> m2072N(Iterable<? extends T> iterable) {
        List<T> m2071O;
        C7603l.m1980e(iterable, "$this$toMutableList");
        if (iterable instanceof Collection) {
            m2071O = m2071O((Collection) iterable);
            return m2071O;
        }
        return (List) m2074L(iterable, new ArrayList());
    }

    /* renamed from: O */
    public static <T> List<T> m2071O(Collection<? extends T> collection) {
        C7603l.m1980e(collection, "$this$toMutableList");
        return new ArrayList(collection);
    }

    /* renamed from: P */
    public static <T> Set<T> m2070P(Iterable<? extends T> iterable) {
        Set<T> m2151b;
        int m2184a;
        C7603l.m1980e(iterable, "$this$toSet");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                m2151b = C7506g0.m2151b();
                return m2151b;
            } else if (size == 1) {
                return C7504f0.m2159a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
            } else {
                m2184a = C7496b0.m2184a(collection.size());
                return (Set) m2074L(iterable, new LinkedHashSet(m2184a));
            }
        }
        return C7506g0.m2150c((Set) m2074L(iterable, new LinkedHashSet()));
    }

    /* renamed from: v */
    public static <T> AbstractC7434c<T> m2069v(Iterable<? extends T> iterable) {
        C7603l.m1980e(iterable, "$this$asSequence");
        return new C7521a(iterable);
    }

    /* renamed from: w */
    public static <T> List<T> m2068w(List<? extends T> list, int i) {
        int m1919b;
        C7603l.m1980e(list, "$this$dropLast");
        if (i >= 0) {
            m1919b = C7630f.m1919b(list.size() - i, 0);
            return m2075K(list, m1919b);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    /* renamed from: x */
    public static <T> T m2067x(Iterable<? extends T> iterable) {
        C7603l.m1980e(iterable, "$this$first");
        if (iterable instanceof List) {
            return (T) C7510j.m2107y((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return it.next();
    }

    /* renamed from: y */
    public static <T> T m2066y(List<? extends T> list) {
        C7603l.m1980e(list, "$this$first");
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: z */
    public static final <T, A extends Appendable> A m2065z(Iterable<? extends T> iterable, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7578l<? super T, ? extends CharSequence> abstractC7578l) {
        C7603l.m1980e(iterable, "$this$joinTo");
        C7603l.m1980e(a, "buffer");
        C7603l.m1980e(charSequence, "separator");
        C7603l.m1980e(charSequence2, "prefix");
        C7603l.m1980e(charSequence3, "postfix");
        C7603l.m1980e(charSequence4, "truncated");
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
            C7454h.m2286a(a, t, abstractC7578l);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }
}
