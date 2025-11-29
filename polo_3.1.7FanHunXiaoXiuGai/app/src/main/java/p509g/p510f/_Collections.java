package p509g.p510f;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p509g.p514i.p515a.AbstractC6237b;
import p509g.p514i.p516b.Intrinsics;
import p509g.p521m.StringBuilder;

/* renamed from: g.f.q */
/* loaded from: classes2.dex */
public class _Collections extends _CollectionsJvm {
    /* renamed from: a */
    public static final <T> T m408a(Iterable<? extends T> iterable) {
        Intrinsics.m373b(iterable, "$this$single");
        if (iterable instanceof List) {
            return (T) m398e((List) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T t = (T) it.next();
            if (!it.hasNext()) {
                return t;
            }
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* renamed from: b */
    public static final <T> List<T> m402b(Iterable<? extends T> iterable) {
        Intrinsics.m373b(iterable, "$this$toList");
        if (!(iterable instanceof Collection)) {
            return Collections.m410b(m401c(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return Collections.m413a();
        }
        if (size != 1) {
            return m403a(collection);
        }
        return CollectionsJVM.m414a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    /* renamed from: c */
    public static final <T> T m400c(List<? extends T> list) {
        Intrinsics.m373b(list, "$this$first");
        if (!list.isEmpty()) {
            return (T) list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: d */
    public static final <T> T m399d(List<? extends T> list) {
        Intrinsics.m373b(list, "$this$last");
        if (!list.isEmpty()) {
            return (T) list.get(Collections.m412a((List) list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: e */
    public static final <T> T m398e(List<? extends T> list) {
        Intrinsics.m373b(list, "$this$single");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        } else if (size == 1) {
            return (T) list.get(0);
        } else {
            throw new IllegalArgumentException("List has more than one element.");
        }
    }

    /* renamed from: c */
    public static final <T> List<T> m401c(Iterable<? extends T> iterable) {
        Intrinsics.m373b(iterable, "$this$toMutableList");
        if (iterable instanceof Collection) {
            return m403a((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        m404a(iterable, arrayList);
        return arrayList;
    }

    /* renamed from: a */
    public static final <T, C extends Collection<? super T>> C m404a(Iterable<? extends T> iterable, C c) {
        Intrinsics.m373b(iterable, "$this$toCollection");
        Intrinsics.m373b(c, "destination");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            c.add(it.next());
        }
        return c;
    }

    /* renamed from: a */
    public static final <T> List<T> m403a(Collection<? extends T> collection) {
        Intrinsics.m373b(collection, "$this$toMutableList");
        return new ArrayList(collection);
    }

    /* renamed from: a */
    public static final <T, A extends Appendable> A m407a(Iterable<? extends T> iterable, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC6237b<? super T, ? extends CharSequence> bVar) {
        Intrinsics.m373b(iterable, "$this$joinTo");
        Intrinsics.m373b(a, "buffer");
        Intrinsics.m373b(charSequence, "separator");
        Intrinsics.m373b(charSequence2, "prefix");
        Intrinsics.m373b(charSequence3, "postfix");
        Intrinsics.m373b(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (Object obj : iterable) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            StringBuilder.m335a(a, obj, bVar);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    /* renamed from: a */
    public static /* synthetic */ String m405a(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC6237b bVar, int i2, Object obj) {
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
        if ((i2 & 32) != 0) {
            bVar = null;
        }
        return m406a(iterable, charSequence, charSequence6, charSequence5, i3, charSequence4, bVar);
    }

    /* renamed from: a */
    public static final <T> String m406a(Iterable<? extends T> iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, AbstractC6237b<? super T, ? extends CharSequence> bVar) {
        Intrinsics.m373b(iterable, "$this$joinToString");
        Intrinsics.m373b(charSequence, "separator");
        Intrinsics.m373b(charSequence2, "prefix");
        Intrinsics.m373b(charSequence3, "postfix");
        Intrinsics.m373b(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        m407a(iterable, sb, charSequence, charSequence2, charSequence3, i, charSequence4, bVar);
        String sb2 = sb.toString();
        Intrinsics.m377a((Object) sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }
}
