package p044b.p045a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p044b.p047c.p049b.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.a.l */
/* loaded from: classes.dex */
public class _Collections extends ReversedViews {
    /* renamed from: a */
    public static final <T> T m21644a(Iterable<? extends T> iterable) {
        Intrinsics.m21617b(iterable, "$receiver");
        if (iterable instanceof List) {
            return (T) C0805f.m21638c((List<? extends Object>) iterable);
        }
        Iterator<? extends T> it2 = iterable.iterator();
        if (it2.hasNext()) {
            return (T) it2.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* renamed from: c */
    public static final <T> T m21638c(List<? extends T> list) {
        Intrinsics.m21617b(list, "$receiver");
        if (!list.isEmpty()) {
            return (T) list.get(0);
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: d */
    public static final <T> T m21637d(List<? extends T> list) {
        Intrinsics.m21617b(list, "$receiver");
        if (!list.isEmpty()) {
            return (T) list.get(C0805f.m21650a((List) list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: b */
    public static final <T> List<T> m21640b(Iterable<? extends T> iterable, int i) {
        Intrinsics.m21617b(iterable, "$receiver");
        int i2 = 0;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        } else if (i == 0) {
            return C0805f.m21652a();
        } else {
            if (iterable instanceof Collection) {
                if (i >= ((Collection) iterable).size()) {
                    return C0805f.m21641b(iterable);
                }
                if (i == 1) {
                    return C0805f.m21651a(C0805f.m21644a((Iterable<? extends Object>) iterable));
                }
            }
            ArrayList arrayList = new ArrayList(i);
            for (Object obj : iterable) {
                i2++;
                if (i2 == i) {
                    break;
                }
                arrayList.add(obj);
            }
            return C0805f.m21648b((List) arrayList);
        }
    }

    /* renamed from: a */
    public static final <T, C extends Collection<? super T>> C m21643a(Iterable<? extends T> iterable, C c) {
        Intrinsics.m21617b(iterable, "$receiver");
        Intrinsics.m21617b(c, "destination");
        Iterator<? extends T> it2 = iterable.iterator();
        while (it2.hasNext()) {
            c.add(it2.next());
        }
        return c;
    }

    /* renamed from: b */
    public static final <T> List<T> m21641b(Iterable<? extends T> iterable) {
        Intrinsics.m21617b(iterable, "$receiver");
        if (!(iterable instanceof Collection)) {
            return C0805f.m21648b(C0805f.m21639c(iterable));
        }
        Collection collection = (Collection) iterable;
        switch (collection.size()) {
            case 0:
                return C0805f.m21652a();
            case 1:
                return C0805f.m21651a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
            default:
                return C0805f.m21642a(collection);
        }
    }

    /* renamed from: c */
    public static final <T> List<T> m21639c(Iterable<? extends T> iterable) {
        Intrinsics.m21617b(iterable, "$receiver");
        if (iterable instanceof Collection) {
            return C0805f.m21642a((Collection) iterable);
        }
        return (List) C0805f.m21643a(iterable, new ArrayList());
    }

    /* renamed from: a */
    public static final <T> List<T> m21642a(Collection<? extends T> collection) {
        Intrinsics.m21617b(collection, "$receiver");
        return new ArrayList(collection);
    }
}
