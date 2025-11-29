package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* renamed from: com.google.android.exoplayer2.util.rt */
/* loaded from: classes5.dex */
public class C1832rt extends C1796qt {
    public static final <T> T OooOOO(List<? extends T> list) {
        C1907tw.OooO0o0(list, "$this$first");
        if (!list.isEmpty()) {
            return list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static final <T> T OooOOO0(Iterable<? extends T> iterable) {
        C1907tw.OooO0o0(iterable, "$this$first");
        if (iterable instanceof List) {
            return (T) OooOOO((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static final <T, A extends Appendable> A OooOOOO(Iterable<? extends T> iterable, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC2015wv<? super T, ? extends CharSequence> wvVar) {
        C1907tw.OooO0o0(iterable, "$this$joinTo");
        C1907tw.OooO0o0(a, "buffer");
        C1907tw.OooO0o0(charSequence, "separator");
        C1907tw.OooO0o0(charSequence2, "prefix");
        C1907tw.OooO0o0(charSequence3, "postfix");
        C1907tw.OooO0o0(charSequence4, "truncated");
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
            C1480hy.OooO00o(a, t, wvVar);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static /* synthetic */ Appendable OooOOOo(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC2015wv wvVar, int i2, Object obj) {
        String str = (i2 & 2) != 0 ? ", " : charSequence;
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i2 & 4) != 0 ? charSequence5 : charSequence2;
        if ((i2 & 8) == 0) {
            charSequence5 = charSequence3;
        }
        OooOOOO(iterable, appendable, str, charSequence6, charSequence5, (i2 & 16) != 0 ? -1 : i, (i2 & 32) != 0 ? "..." : charSequence4, (i2 & 64) != 0 ? null : wvVar);
        return appendable;
    }

    public static final <T extends Comparable<? super T>> T OooOOo(Iterable<? extends T> iterable) {
        C1907tw.OooO0o0(iterable, "$this$minOrNull");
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

    public static final <T> T OooOOo0(List<? extends T> list) {
        C1907tw.OooO0o0(list, "$this$last");
        if (!list.isEmpty()) {
            return list.get(C1546jt.OooO0o(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    public static final <T> List<T> OooOOoo(Collection<? extends T> collection, Iterable<? extends T> iterable) {
        C1907tw.OooO0o0(collection, "$this$plus");
        C1907tw.OooO0o0(iterable, "elements");
        if (iterable instanceof Collection) {
            Collection collection2 = (Collection) iterable;
            ArrayList arrayList = new ArrayList(collection.size() + collection2.size());
            arrayList.addAll(collection);
            arrayList.addAll(collection2);
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(collection);
        C1725ot.OooOO0o(arrayList2, iterable);
        return arrayList2;
    }

    public static final <T> List<T> OooOo(Iterable<? extends T> iterable) {
        C1907tw.OooO0o0(iterable, "$this$toList");
        if (!(iterable instanceof Collection)) {
            return C1546jt.OooO(OooOoO0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C1546jt.OooO0o0();
        }
        if (size != 1) {
            return OooOoO(collection);
        }
        return C1510it.OooO0O0(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final <T> T OooOo0(List<? extends T> list) {
        C1907tw.OooO0o0(list, "$this$single");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        } else if (size == 1) {
            return list.get(0);
        } else {
            throw new IllegalArgumentException("List has more than one element.");
        }
    }

    public static final <T> T OooOo00(Iterable<? extends T> iterable) {
        C1907tw.OooO0o0(iterable, "$this$single");
        if (iterable instanceof List) {
            return (T) OooOo0((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T next = it.next();
            if (!it.hasNext()) {
                return next;
            }
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static final <T> List<T> OooOo0O(Iterable<? extends T> iterable, int i) {
        C1907tw.OooO0o0(iterable, "$this$take");
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        } else if (i == 0) {
            return C1546jt.OooO0o0();
        } else {
            if (iterable instanceof Collection) {
                if (i >= ((Collection) iterable).size()) {
                    return OooOo(iterable);
                }
                if (i == 1) {
                    return C1510it.OooO0O0(OooOOO0(iterable));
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
            return C1546jt.OooO(arrayList);
        }
    }

    public static final <T, C extends Collection<? super T>> C OooOo0o(Iterable<? extends T> iterable, C c) {
        C1907tw.OooO0o0(iterable, "$this$toCollection");
        C1907tw.OooO0o0(c, "destination");
        for (T t : iterable) {
            c.add(t);
        }
        return c;
    }

    public static final <T> List<T> OooOoO(Collection<? extends T> collection) {
        C1907tw.OooO0o0(collection, "$this$toMutableList");
        return new ArrayList(collection);
    }

    public static final <T> List<T> OooOoO0(Iterable<? extends T> iterable) {
        C1907tw.OooO0o0(iterable, "$this$toMutableList");
        if (iterable instanceof Collection) {
            return OooOoO((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        OooOo0o(iterable, arrayList);
        return arrayList;
    }

    public static final <T> Set<T> OooOoOO(Iterable<? extends T> iterable) {
        C1907tw.OooO0o0(iterable, "$this$toSet");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return C1299cu.OooO0O0();
            }
            if (size != 1) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(C2123zt.OooO00o(collection.size()));
                OooOo0o(iterable, linkedHashSet);
                return linkedHashSet;
            }
            return C1262bu.OooO00o(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        OooOo0o(iterable, linkedHashSet2);
        return C1299cu.OooO0OO(linkedHashSet2);
    }
}
