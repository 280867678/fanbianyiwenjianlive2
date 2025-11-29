package p063c.p120j.p184b.p186b;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p185a.C2668f;
import p063c.p120j.p184b.p185a.C2669g;

/* renamed from: c.j.b.b.y */
/* loaded from: classes.dex */
public final class C2781y {
    /* renamed from: a */
    public static boolean m17126a(List<?> list, @NullableDecl Object obj) {
        if (obj == C2669g.m17393i(list)) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list2 = (List) obj;
        int size = list.size();
        if (size != list2.size()) {
            return false;
        }
        if (!(list instanceof RandomAccess) || !(list2 instanceof RandomAccess)) {
            return C2776w.m17136c(list.iterator(), list2.iterator());
        }
        for (int i = 0; i < size; i++) {
            if (!C2668f.m17403a(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static int m17125b(List<?> list, @NullableDecl Object obj) {
        if (list instanceof RandomAccess) {
            return m17124c(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (C2668f.m17403a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    /* renamed from: c */
    private static int m17124c(List<?> list, @NullableDecl Object obj) {
        int size = list.size();
        int i = 0;
        if (obj == null) {
            while (i < size) {
                if (list.get(i) == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        while (i < size) {
            if (obj.equals(list.get(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: d */
    public static int m17123d(List<?> list, @NullableDecl Object obj) {
        if (list instanceof RandomAccess) {
            return m17122e(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (C2668f.m17403a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    /* renamed from: e */
    private static int m17122e(List<?> list, @NullableDecl Object obj) {
        if (obj == null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (list.get(size) == null) {
                    return size;
                }
            }
            return -1;
        }
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            if (obj.equals(list.get(size2))) {
                return size2;
            }
        }
        return -1;
    }

    /* renamed from: f */
    public static <E> ArrayList<E> m17121f() {
        return new ArrayList<>();
    }

    /* renamed from: g */
    public static <E> ArrayList<E> m17120g(Iterator<? extends E> it) {
        ArrayList<E> m17121f = m17121f();
        C2776w.m17138a(m17121f, it);
        return m17121f;
    }
}
