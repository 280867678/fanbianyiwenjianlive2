package p423f.p427s;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p423f.p425b0.AbstractC7065c;
import p423f.p426c0.C7085h;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.C7234l;
import p423f.p443z.C7260f;

/* renamed from: f.s.t */
/* loaded from: classes2.dex */
public class C7151t extends C7150s {

    /* renamed from: f.s.t$a */
    /* loaded from: classes2.dex */
    public static final class C7152a implements AbstractC7065c<T> {

        /* renamed from: a */
        final /* synthetic */ Iterable f26305a;

        public C7152a(Iterable iterable) {
            this.f26305a = iterable;
        }

        @Override // p423f.p425b0.AbstractC7065c
        public Iterator<T> iterator() {
            return this.f26305a.iterator();
        }
    }

    /* renamed from: A */
    public static /* synthetic */ String m30499A(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7209l abstractC7209l, int i2, Object obj) {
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
            abstractC7209l = null;
        }
        return m30518z(iterable, charSequence, charSequence6, charSequence5, i3, charSequence7, abstractC7209l);
    }

    /* renamed from: B */
    public static <T> T m30500B(List<? extends T> list) {
        int m30487h;
        C7234l.m30617e(list, "$this$last");
        if (!list.isEmpty()) {
            m30487h = C7143l.m30487h(list);
            return list.get(m30487h);
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: C */
    public static <T extends Comparable<? super T>> T m30501C(Iterable<? extends T> iterable) {
        C7234l.m30617e(iterable, "$this$minOrNull");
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
    public static <T> List<T> m30502D(Collection<? extends T> collection, Iterable<? extends T> iterable) {
        C7234l.m30617e(collection, "$this$plus");
        C7234l.m30617e(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            C7148q.m30497r(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* renamed from: E */
    public static <T> List<T> m30503E(Collection<? extends T> collection, T t) {
        C7234l.m30617e(collection, "$this$plus");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(t);
        return arrayList;
    }

    /* renamed from: F */
    public static <T> T m30504F(Iterable<? extends T> iterable) {
        C7234l.m30617e(iterable, "$this$single");
        if (iterable instanceof List) {
            return (T) m30505G((List) iterable);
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
    public static final <T> T m30505G(List<? extends T> list) {
        C7234l.m30617e(list, "$this$single");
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
    public static final <T> List<T> m30506H(Iterable<? extends T> iterable, int i) {
        List<T> m30491l;
        List<T> m30481b;
        List<T> m30508J;
        List<T> m30485f;
        C7234l.m30617e(iterable, "$this$take");
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        } else if (i == 0) {
            m30485f = C7143l.m30485f();
            return m30485f;
        } else {
            if (iterable instanceof Collection) {
                if (i >= ((Collection) iterable).size()) {
                    m30508J = m30508J(iterable);
                    return m30508J;
                } else if (i == 1) {
                    m30481b = C7142k.m30481b(C7141j.m30477v(iterable));
                    return m30481b;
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
            m30491l = C7143l.m30491l(arrayList);
            return m30491l;
        }
    }

    /* renamed from: I */
    public static final <T, C extends Collection<? super T>> C m30507I(Iterable<? extends T> iterable, C c) {
        C7234l.m30617e(iterable, "$this$toCollection");
        C7234l.m30617e(c, "destination");
        for (T t : iterable) {
            c.add(t);
        }
        return c;
    }

    /* renamed from: J */
    public static <T> List<T> m30508J(Iterable<? extends T> iterable) {
        List<T> m30491l;
        List<T> m30485f;
        List<T> m30481b;
        List<T> m30510L;
        C7234l.m30617e(iterable, "$this$toList");
        if (!(iterable instanceof Collection)) {
            m30491l = C7143l.m30491l(m30509K(iterable));
            return m30491l;
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            m30485f = C7143l.m30485f();
            return m30485f;
        } else if (size != 1) {
            m30510L = m30510L(collection);
            return m30510L;
        } else {
            m30481b = C7142k.m30481b(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
            return m30481b;
        }
    }

    /* renamed from: K */
    public static final <T> List<T> m30509K(Iterable<? extends T> iterable) {
        List<T> m30510L;
        C7234l.m30617e(iterable, "$this$toMutableList");
        if (iterable instanceof Collection) {
            m30510L = m30510L((Collection) iterable);
            return m30510L;
        }
        return (List) m30507I(iterable, new ArrayList());
    }

    /* renamed from: L */
    public static <T> List<T> m30510L(Collection<? extends T> collection) {
        C7234l.m30617e(collection, "$this$toMutableList");
        return new ArrayList(collection);
    }

    /* renamed from: M */
    public static <T> Set<T> m30511M(Iterable<? extends T> iterable) {
        Set<T> m30438b;
        int m30406a;
        C7234l.m30617e(iterable, "$this$toSet");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                m30438b = C7137g0.m30438b();
                return m30438b;
            } else if (size == 1) {
                return C7135f0.m30431a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
            } else {
                m30406a = C7127b0.m30406a(collection.size());
                return (Set) m30507I(iterable, new LinkedHashSet(m30406a));
            }
        }
        return C7137g0.m30439c((Set) m30507I(iterable, new LinkedHashSet()));
    }

    /* renamed from: t */
    public static <T> AbstractC7065c<T> m30512t(Iterable<? extends T> iterable) {
        C7234l.m30617e(iterable, "$this$asSequence");
        return new C7152a(iterable);
    }

    /* renamed from: u */
    public static <T> List<T> m30513u(List<? extends T> list, int i) {
        int m30688b;
        C7234l.m30617e(list, "$this$dropLast");
        if (i >= 0) {
            m30688b = C7260f.m30688b(list.size() - i, 0);
            return m30506H(list, m30688b);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    /* renamed from: v */
    public static <T> T m30514v(Iterable<? extends T> iterable) {
        C7234l.m30617e(iterable, "$this$first");
        if (iterable instanceof List) {
            return (T) C7141j.m30478w((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return it.next();
    }

    /* renamed from: w */
    public static <T> T m30515w(List<? extends T> list) {
        C7234l.m30617e(list, "$this$first");
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: x */
    public static final <T, A extends Appendable> A m30516x(Iterable<? extends T> iterable, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7209l<? super T, ? extends CharSequence> abstractC7209l) {
        C7234l.m30617e(iterable, "$this$joinTo");
        C7234l.m30617e(a, "buffer");
        C7234l.m30617e(charSequence, "separator");
        C7234l.m30617e(charSequence2, "prefix");
        C7234l.m30617e(charSequence3, "postfix");
        C7234l.m30617e(charSequence4, "truncated");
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
            C7085h.m30299a(a, t, abstractC7209l);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    /* renamed from: y */
    public static /* synthetic */ Appendable m30517y(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7209l abstractC7209l, int i2, Object obj) {
        String str = (i2 & 2) != 0 ? ", " : charSequence;
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i2 & 4) != 0 ? charSequence5 : charSequence2;
        if ((i2 & 8) == 0) {
            charSequence5 = charSequence3;
        }
        return m30516x(iterable, appendable, str, charSequence6, charSequence5, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? "..." : charSequence4, (i2 & 64) != 0 ? null : abstractC7209l);
    }

    /* renamed from: z */
    public static final <T> String m30518z(Iterable<? extends T> iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC7209l<? super T, ? extends CharSequence> abstractC7209l) {
        C7234l.m30617e(iterable, "$this$joinToString");
        C7234l.m30617e(charSequence, "separator");
        C7234l.m30617e(charSequence2, "prefix");
        C7234l.m30617e(charSequence3, "postfix");
        C7234l.m30617e(charSequence4, "truncated");
        String sb = ((StringBuilder) m30516x(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, abstractC7209l)).toString();
        C7234l.m30616d(sb, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb;
    }
}
