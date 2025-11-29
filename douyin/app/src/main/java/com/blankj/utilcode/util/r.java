package com.blankj.utilcode.util;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* compiled from: CollectionUtils.java */
/* loaded from: classes.dex */
public final class r {

    /* compiled from: CollectionUtils.java */
    /* loaded from: classes.dex */
    public interface a<E> {
        void a(int i, E e);
    }

    /* compiled from: CollectionUtils.java */
    /* loaded from: classes.dex */
    public interface b<E> {
        boolean a(E e);
    }

    /* compiled from: CollectionUtils.java */
    /* loaded from: classes.dex */
    public interface c<E1, E2> {
        E2 a(E1 e1);
    }

    private r() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @SafeVarargs
    public static <E> ArrayList<E> a(E... eArr) {
        ArrayList<E> arrayList = new ArrayList<>();
        if (!(eArr == null || eArr.length == 0)) {
            for (E e : eArr) {
                arrayList.add(e);
            }
        }
        return arrayList;
    }

    @SafeVarargs
    public static <E> ArrayList<E> b(E... eArr) {
        ArrayList<E> arrayList = new ArrayList<>();
        if (!(eArr == null || eArr.length == 0)) {
            for (E e : eArr) {
                if (e != null) {
                    arrayList.add(e);
                }
            }
        }
        return arrayList;
    }

    @SafeVarargs
    public static <E> HashSet<E> c(E... eArr) {
        HashSet<E> hashSet = new HashSet<>();
        if (!(eArr == null || eArr.length == 0)) {
            for (E e : eArr) {
                hashSet.add(e);
            }
        }
        return hashSet;
    }

    @SafeVarargs
    public static <E> HashSet<E> d(E... eArr) {
        HashSet<E> hashSet = new HashSet<>();
        if (!(eArr == null || eArr.length == 0)) {
            for (E e : eArr) {
                if (e != null) {
                    hashSet.add(e);
                }
            }
        }
        return hashSet;
    }

    @SafeVarargs
    public static <E> LinkedList<E> e(E... eArr) {
        LinkedList<E> linkedList = new LinkedList<>();
        if (!(eArr == null || eArr.length == 0)) {
            for (E e : eArr) {
                linkedList.add(e);
            }
        }
        return linkedList;
    }

    @SafeVarargs
    public static <E> LinkedList<E> f(E... eArr) {
        LinkedList<E> linkedList = new LinkedList<>();
        if (!(eArr == null || eArr.length == 0)) {
            for (E e : eArr) {
                if (e != null) {
                    linkedList.add(e);
                }
            }
        }
        return linkedList;
    }

    @SafeVarargs
    public static <E> List<E> g(E... eArr) {
        return Collections.unmodifiableList(a((Object[]) eArr));
    }

    @SafeVarargs
    public static <E> List<E> h(E... eArr) {
        return Collections.unmodifiableList(b((Object[]) eArr));
    }

    public static Collection i(Collection collection, Collection collection2) {
        if (collection == null) {
            return new ArrayList();
        }
        if (collection2 == null) {
            return new ArrayList(collection);
        }
        ArrayList arrayList = new ArrayList(collection);
        for (Object obj : collection2) {
            arrayList.remove(obj);
        }
        return arrayList;
    }

    public static Collection j(Collection collection, Collection collection2) {
        if (collection == null && collection2 == null) {
            return new ArrayList();
        }
        if (collection == null) {
            return new ArrayList(collection2);
        }
        if (collection2 == null) {
            return new ArrayList(collection);
        }
        ArrayList arrayList = new ArrayList();
        Map<Object, Integer> a2 = a(collection);
        Map<Object, Integer> a3 = a(collection2);
        HashSet hashSet = new HashSet(collection);
        hashSet.addAll(collection2);
        for (Object obj : hashSet) {
            int max = Math.max(a(obj, a2), a(obj, a3));
            for (int i = 0; i < max; i++) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static <E> Collection<E> g(Collection<E> collection, Collection<E> collection2) {
        if (collection == null) {
            return new ArrayList();
        }
        if (collection2 == null) {
            return new ArrayList(collection);
        }
        ArrayList arrayList = new ArrayList();
        for (E e : collection) {
            if (!collection2.contains(e)) {
                arrayList.add(e);
            }
        }
        return arrayList;
    }

    public static <E> Collection<E> h(Collection<E> collection, Collection<E> collection2) {
        if (collection == null || collection2 == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (E e : collection) {
            if (collection2.contains(e)) {
                arrayList.add(e);
            }
        }
        return arrayList;
    }

    @SafeVarargs
    public static <E> TreeSet<E> a(Comparator<E> comparator, E... eArr) {
        TreeSet<E> treeSet = new TreeSet<>(comparator);
        if (!(eArr == null || eArr.length == 0)) {
            for (E e : eArr) {
                treeSet.add(e);
            }
        }
        return treeSet;
    }

    @SafeVarargs
    public static <E> TreeSet<E> b(Comparator<E> comparator, E... eArr) {
        TreeSet<E> treeSet = new TreeSet<>(comparator);
        if (!(eArr == null || eArr.length == 0)) {
            for (E e : eArr) {
                if (e != null) {
                    treeSet.add(e);
                }
            }
        }
        return treeSet;
    }

    public static Collection c(Collection collection, Collection collection2) {
        if (collection == null || collection2 == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Map<Object, Integer> a2 = a(collection);
        Map<Object, Integer> a3 = a(collection2);
        HashSet hashSet = new HashSet(collection);
        hashSet.addAll(collection2);
        for (Object obj : hashSet) {
            int min = Math.min(a(obj, a2), a(obj, a3));
            for (int i = 0; i < min; i++) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static Collection d(Collection collection) {
        return Collections.synchronizedCollection(collection);
    }

    public static Collection e(Collection collection) {
        return Collections.unmodifiableCollection(collection);
    }

    public static boolean f(Collection collection, Collection collection2) {
        if (collection == null || collection2 == null) {
            return false;
        }
        Map<Object, Integer> a2 = a(collection);
        Map<Object, Integer> a3 = a(collection2);
        for (Object obj : collection) {
            if (a(obj, a2) > a(obj, a3)) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(Collection collection, Collection collection2) {
        if (collection == null || collection2 == null || collection.size() != collection2.size()) {
            return false;
        }
        Map<Object, Integer> a2 = a(collection);
        Map<Object, Integer> a3 = a(collection2);
        if (a2.size() != a3.size()) {
            return false;
        }
        for (Object obj : a2.keySet()) {
            if (a(obj, a2) != a(obj, a3)) {
                return false;
            }
        }
        return true;
    }

    public static boolean e(Collection collection, Collection collection2) {
        return collection != null && collection2 != null && collection.size() < collection2.size() && f(collection, collection2);
    }

    public static <E> Collection<E> e(Collection<E> collection, b<E> bVar) {
        if (collection == null || bVar == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (E e : collection) {
            if (bVar.a(e)) {
                arrayList.add(e);
            }
        }
        return arrayList;
    }

    private static int a(Object obj, Map map) {
        Integer num = (Integer) map.get(obj);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static Collection b(Collection collection, Collection collection2) {
        if (collection == null && collection2 == null) {
            return new ArrayList();
        }
        if (collection == null) {
            return new ArrayList(collection2);
        }
        if (collection2 == null) {
            return new ArrayList(collection);
        }
        ArrayList arrayList = new ArrayList();
        Map<Object, Integer> a2 = a(collection);
        Map<Object, Integer> a3 = a(collection2);
        HashSet hashSet = new HashSet(collection);
        hashSet.addAll(collection2);
        for (Object obj : hashSet) {
            int max = Math.max(a(obj, a2), a(obj, a3)) - Math.min(a(obj, a2), a(obj, a3));
            for (int i = 0; i < max; i++) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static <E> Collection<E> f(Collection<E> collection, b<E> bVar) {
        if (collection == null || bVar == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (E e : collection) {
            if (!bVar.a(e)) {
                arrayList.add(e);
            }
        }
        return arrayList;
    }

    public static boolean a(Collection collection, Collection collection2) {
        if (!(collection == null || collection2 == null)) {
            if (collection.size() < collection2.size()) {
                for (Object obj : collection) {
                    if (collection2.contains(obj)) {
                        return true;
                    }
                }
            } else {
                for (Object obj2 : collection2) {
                    if (collection.contains(obj2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static <E> E d(Collection<E> collection, b<E> bVar) {
        if (!(collection == null || bVar == null)) {
            for (E e : collection) {
                if (bVar.a(e)) {
                    return e;
                }
            }
        }
        return null;
    }

    public static <E> void c(Collection<E> collection, b<E> bVar) {
        if (collection != null && bVar != null) {
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                if (!bVar.a(it.next())) {
                    it.remove();
                }
            }
        }
    }

    public static String f(Collection collection) {
        return collection == null ? "null" : collection.toString();
    }

    public static Map<Object, Integer> a(Collection collection) {
        HashMap hashMap = new HashMap();
        if (collection == null) {
            return hashMap;
        }
        for (Object obj : collection) {
            Integer num = (Integer) hashMap.get(obj);
            if (num == null) {
                hashMap.put(obj, 1);
            } else {
                hashMap.put(obj, Integer.valueOf(num.intValue() + 1));
            }
        }
        return hashMap;
    }

    public static boolean c(Collection collection) {
        return !b(collection);
    }

    public static <E> int a(E e, Collection<E> collection) {
        int i = 0;
        if (collection == null) {
            return 0;
        }
        if (collection instanceof Set) {
            return collection.contains(e) ? 1 : 0;
        }
        if (e == null) {
            for (E e2 : collection) {
                if (e2 == null) {
                    i++;
                }
            }
        } else {
            for (E e3 : collection) {
                if (e.equals(e3)) {
                    i++;
                }
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E1, E2> void b(Collection<E1> collection, c<E1, E2> cVar) {
        if (collection != null && cVar != 0) {
            if (collection instanceof List) {
                ListIterator listIterator = ((List) collection).listIterator();
                while (listIterator.hasNext()) {
                    listIterator.set(cVar.a(listIterator.next()));
                }
                return;
            }
            Collection<? extends E1> a2 = a((Collection) collection, (c) cVar);
            collection.clear();
            collection.addAll(a2);
        }
    }

    public static <E> void a(Collection<E> collection, a<E> aVar) {
        if (!(collection == null || aVar == null)) {
            int i = 0;
            for (E e : collection) {
                i++;
                aVar.a(i, e);
            }
        }
    }

    public static <E1, E2> Collection<E2> a(Collection<E1> collection, c<E1, E2> cVar) {
        ArrayList arrayList = new ArrayList();
        if (!(collection == null || cVar == null)) {
            for (E1 e1 : collection) {
                arrayList.add(cVar.a(e1));
            }
        }
        return arrayList;
    }

    public static <E> boolean b(Collection<E> collection, b<E> bVar) {
        if (!(collection == null || bVar == null)) {
            for (E e : collection) {
                if (bVar.a(e)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).isEmpty();
        }
        if (obj instanceof Map) {
            return ((Map) obj).isEmpty();
        }
        if (obj instanceof Object[]) {
            return ((Object[]) obj).length == 0;
        }
        if (obj instanceof Iterator) {
            return !((Iterator) obj).hasNext();
        }
        if (obj instanceof Enumeration) {
            return !((Enumeration) obj).hasMoreElements();
        }
        try {
            return Array.getLength(obj) == 0;
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Unsupported object type: " + obj.getClass().getName());
        }
    }

    public static <E> int a(Collection<E> collection, b<E> bVar) {
        int i = 0;
        if (!(collection == null || bVar == null)) {
            for (E e : collection) {
                if (bVar.a(e)) {
                    i++;
                }
            }
        }
        return i;
    }

    public static <E> boolean a(Collection<E> collection, E e) {
        return (collection == null || e == null || !collection.add(e)) ? false : true;
    }

    public static <E> void a(Collection<E> collection, Iterator<E> it) {
        if (collection != null && it != null) {
            while (it.hasNext()) {
                collection.add(it.next());
            }
        }
    }

    public static <E> void a(Collection<E> collection, Enumeration<E> enumeration) {
        if (collection != null && enumeration != null) {
            while (enumeration.hasMoreElements()) {
                collection.add(enumeration.nextElement());
            }
        }
    }

    public static <E> void a(Collection<E> collection, E[] eArr) {
        if (collection != null && eArr != null && eArr.length != 0) {
            collection.addAll(Arrays.asList(eArr));
        }
    }

    public static Object a(Object obj, int i) {
        if (obj == null) {
            return null;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Index cannot be negative: " + i);
        } else if (obj instanceof Map) {
            return a(((Map) obj).entrySet().iterator(), i);
        } else {
            if (obj instanceof List) {
                return ((List) obj).get(i);
            }
            if (obj instanceof Object[]) {
                return ((Object[]) obj)[i];
            }
            if (obj instanceof Iterator) {
                Iterator it = (Iterator) obj;
                while (it.hasNext()) {
                    i--;
                    if (i == -1) {
                        return it.next();
                    }
                    it.next();
                }
                throw new IndexOutOfBoundsException("Entry does not exist: " + i);
            } else if (obj instanceof Collection) {
                return a(((Collection) obj).iterator(), i);
            } else {
                if (obj instanceof Enumeration) {
                    Enumeration enumeration = (Enumeration) obj;
                    while (enumeration.hasMoreElements()) {
                        i--;
                        if (i == -1) {
                            return enumeration.nextElement();
                        }
                        enumeration.nextElement();
                    }
                    throw new IndexOutOfBoundsException("Entry does not exist: " + i);
                }
                try {
                    return Array.get(obj, i);
                } catch (IllegalArgumentException unused) {
                    throw new IllegalArgumentException("Unsupported object type: " + obj.getClass().getName());
                }
            }
        }
    }

    public static boolean b(Collection collection) {
        return collection == null || collection.size() == 0;
    }

    public static int a(Object obj) {
        int i = 0;
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Map) {
            return ((Map) obj).size();
        }
        if (obj instanceof Collection) {
            return ((Collection) obj).size();
        }
        if (obj instanceof Object[]) {
            return ((Object[]) obj).length;
        }
        if (obj instanceof Iterator) {
            Iterator it = (Iterator) obj;
            while (it.hasNext()) {
                i++;
                it.next();
            }
        } else if (obj instanceof Enumeration) {
            Enumeration enumeration = (Enumeration) obj;
            while (enumeration.hasMoreElements()) {
                i++;
                enumeration.nextElement();
            }
        } else {
            try {
                return Array.getLength(obj);
            } catch (IllegalArgumentException unused) {
                throw new IllegalArgumentException("Unsupported object type: " + obj.getClass().getName());
            }
        }
        return i;
    }

    public static <T> void a(List<T> list) {
        Collections.shuffle(list);
    }
}
