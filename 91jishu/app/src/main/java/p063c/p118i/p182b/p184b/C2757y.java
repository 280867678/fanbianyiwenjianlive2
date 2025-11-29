package p063c.p118i.p182b.p184b;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2644f;
import p063c.p118i.p182b.p183a.C2645g;

/* renamed from: c.i.b.b.y */
/* loaded from: classes.dex */
public final class C2757y {
    /* renamed from: a */
    public static boolean m16119a(List<?> list, @NullableDecl Object obj) {
        if (obj == C2645g.m16386i(list)) {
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
            return C2752w.m16129c(list.iterator(), list2.iterator());
        }
        for (int i = 0; i < size; i++) {
            if (!C2644f.m16396a(list.get(i), list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static int m16118b(List<?> list, @NullableDecl Object obj) {
        if (list instanceof RandomAccess) {
            return m16117c(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if (C2644f.m16396a(obj, listIterator.next())) {
                return listIterator.previousIndex();
            }
        }
        return -1;
    }

    /* renamed from: c */
    private static int m16117c(List<?> list, @NullableDecl Object obj) {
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
    public static int m16116d(List<?> list, @NullableDecl Object obj) {
        if (list instanceof RandomAccess) {
            return m16115e(list, obj);
        }
        ListIterator<?> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            if (C2644f.m16396a(obj, listIterator.previous())) {
                return listIterator.nextIndex();
            }
        }
        return -1;
    }

    /* renamed from: e */
    private static int m16115e(List<?> list, @NullableDecl Object obj) {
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
    public static <E> ArrayList<E> m16114f() {
        return new ArrayList<>();
    }

    /* renamed from: g */
    public static <E> ArrayList<E> m16113g(Iterator<? extends E> it) {
        ArrayList<E> m16114f = m16114f();
        C2752w.m16131a(m16114f, it);
        return m16114f;
    }
}
