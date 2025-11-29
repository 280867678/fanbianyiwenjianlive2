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

/* renamed from: com.blankj.utilcode.util.q */
/* loaded from: classes.dex */
public final class CollectionUtils {

    /* compiled from: CollectionUtils.java */
    /* renamed from: com.blankj.utilcode.util.q$a */
    /* loaded from: classes.dex */
    public interface AbstractC2004a<E> {
        /* renamed from: a */
        void m29109a(int i, E e);
    }

    /* compiled from: CollectionUtils.java */
    /* renamed from: com.blankj.utilcode.util.q$b */
    /* loaded from: classes.dex */
    public interface AbstractC2005b<E> {
        /* renamed from: a */
        boolean m29108a(E e);
    }

    /* compiled from: CollectionUtils.java */
    /* renamed from: com.blankj.utilcode.util.q$c */
    /* loaded from: classes.dex */
    public interface AbstractC2006c<E1, E2> {
        /* renamed from: a */
        E2 m29107a(E1 e1);
    }

    private CollectionUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @SafeVarargs
    /* renamed from: a */
    public static <E> List<E> m29139a(E... eArr) {
        return Collections.unmodifiableList(m29128c(eArr));
    }

    @SafeVarargs
    /* renamed from: b */
    public static <E> List<E> m29132b(E... eArr) {
        return Collections.unmodifiableList(m29124d(eArr));
    }

    @SafeVarargs
    /* renamed from: c */
    public static <E> ArrayList<E> m29128c(E... eArr) {
        ArrayList<E> arrayList = new ArrayList<>();
        if (eArr == null || eArr.length == 0) {
            return arrayList;
        }
        for (E e : eArr) {
            arrayList.add(e);
        }
        return arrayList;
    }

    @SafeVarargs
    /* renamed from: d */
    public static <E> ArrayList<E> m29124d(E... eArr) {
        ArrayList<E> arrayList = new ArrayList<>();
        if (eArr == null || eArr.length == 0) {
            return arrayList;
        }
        for (E e : eArr) {
            if (e != null) {
                arrayList.add(e);
            }
        }
        return arrayList;
    }

    @SafeVarargs
    /* renamed from: e */
    public static <E> List<E> m29120e(E... eArr) {
        LinkedList linkedList = new LinkedList();
        if (eArr == null || eArr.length == 0) {
            return linkedList;
        }
        for (E e : eArr) {
            linkedList.add(e);
        }
        return linkedList;
    }

    @SafeVarargs
    /* renamed from: f */
    public static <E> List<E> m29116f(E... eArr) {
        LinkedList linkedList = new LinkedList();
        if (eArr == null || eArr.length == 0) {
            return linkedList;
        }
        for (E e : eArr) {
            if (e != null) {
                linkedList.add(e);
            }
        }
        return linkedList;
    }

    @SafeVarargs
    /* renamed from: g */
    public static <E> HashSet<E> m29114g(E... eArr) {
        HashSet<E> hashSet = new HashSet<>();
        if (eArr == null || eArr.length == 0) {
            return hashSet;
        }
        for (E e : eArr) {
            hashSet.add(e);
        }
        return hashSet;
    }

    @SafeVarargs
    /* renamed from: h */
    public static <E> HashSet<E> m29112h(E... eArr) {
        HashSet<E> hashSet = new HashSet<>();
        if (eArr == null || eArr.length == 0) {
            return hashSet;
        }
        for (E e : eArr) {
            if (e != null) {
                hashSet.add(e);
            }
        }
        return hashSet;
    }

    @SafeVarargs
    /* renamed from: a */
    public static <E> TreeSet<E> m29141a(Comparator<E> comparator, E... eArr) {
        TreeSet<E> treeSet = new TreeSet<>(comparator);
        if (eArr == null || eArr.length == 0) {
            return treeSet;
        }
        for (E e : eArr) {
            treeSet.add(e);
        }
        return treeSet;
    }

    @SafeVarargs
    /* renamed from: b */
    public static <E> TreeSet<E> m29133b(Comparator<E> comparator, E... eArr) {
        TreeSet<E> treeSet = new TreeSet<>(comparator);
        if (eArr == null || eArr.length == 0) {
            return treeSet;
        }
        for (E e : eArr) {
            if (e != null) {
                treeSet.add(e);
            }
        }
        return treeSet;
    }

    /* renamed from: a */
    public static Collection m29150a(Collection collection) {
        return Collections.synchronizedCollection(collection);
    }

    /* renamed from: b */
    public static Collection m29137b(Collection collection) {
        return Collections.unmodifiableCollection(collection);
    }

    /* renamed from: a */
    public static Collection m29145a(Collection collection, Collection collection2) {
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
        Map<Object, Integer> c = m29131c(collection);
        Map<Object, Integer> c2 = m29131c(collection2);
        HashSet hashSet = new HashSet(collection);
        hashSet.addAll(collection2);
        for (Object obj : hashSet) {
            int max = Math.max(m29151a(obj, c), m29151a(obj, c2));
            for (int i = 0; i < max; i++) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static Collection m29134b(Collection collection, Collection collection2) {
        if (collection == null || collection2 == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Map<Object, Integer> c = m29131c(collection);
        Map<Object, Integer> c2 = m29131c(collection2);
        HashSet hashSet = new HashSet(collection);
        hashSet.addAll(collection2);
        for (Object obj : hashSet) {
            int min = Math.min(m29151a(obj, c), m29151a(obj, c2));
            for (int i = 0; i < min; i++) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static int m29151a(Object obj, Map map) {
        Integer num = (Integer) map.get(obj);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* renamed from: c */
    public static Collection m29129c(Collection collection, Collection collection2) {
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
        Map<Object, Integer> c = m29131c(collection);
        Map<Object, Integer> c2 = m29131c(collection2);
        HashSet hashSet = new HashSet(collection);
        hashSet.addAll(collection2);
        for (Object obj : hashSet) {
            int max = Math.max(m29151a(obj, c), m29151a(obj, c2)) - Math.min(m29151a(obj, c), m29151a(obj, c2));
            for (int i = 0; i < max; i++) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static Collection m29125d(Collection collection, Collection collection2) {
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

    /* renamed from: e */
    public static boolean m29121e(Collection collection, Collection collection2) {
        if (collection == null || collection2 == null) {
            return false;
        }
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
        return false;
    }

    /* renamed from: c */
    public static Map<Object, Integer> m29131c(Collection collection) {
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

    /* renamed from: f */
    public static boolean m29117f(Collection collection, Collection collection2) {
        if (collection == null || collection2 == null) {
            return false;
        }
        Map<Object, Integer> c = m29131c(collection);
        Map<Object, Integer> c2 = m29131c(collection2);
        for (Object obj : collection) {
            if (m29151a(obj, c) > m29151a(obj, c2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: g */
    public static boolean m29115g(Collection collection, Collection collection2) {
        return collection != null && collection2 != null && collection.size() < collection2.size() && m29117f(collection, collection2);
    }

    /* renamed from: h */
    public static boolean m29113h(Collection collection, Collection collection2) {
        if (collection == null || collection2 == null || collection.size() != collection2.size()) {
            return false;
        }
        Map<Object, Integer> c = m29131c(collection);
        Map<Object, Integer> c2 = m29131c(collection2);
        if (c.size() != c2.size()) {
            return false;
        }
        for (Object obj : c.keySet()) {
            if (m29151a(obj, c) != m29151a(obj, c2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static <E> int m29152a(E e, Collection<E> collection) {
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

    /* renamed from: a */
    public static <E> E m29148a(Collection<E> collection, AbstractC2005b<E> bVar) {
        if (collection == null || bVar == null) {
            return null;
        }
        for (E e : collection) {
            if (bVar.m29108a(e)) {
                return e;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static <E> void m29149a(Collection<E> collection, AbstractC2004a<E> aVar) {
        if (!(collection == null || aVar == null)) {
            int i = 0;
            for (E e : collection) {
                i++;
                aVar.m29109a(i, e);
            }
        }
    }

    /* renamed from: b */
    public static <E> void m29136b(Collection<E> collection, AbstractC2005b<E> bVar) {
        if (collection != null && bVar != null) {
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                if (!bVar.m29108a(it.next())) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: c */
    public static <E> Collection<E> m29130c(Collection<E> collection, AbstractC2005b<E> bVar) {
        if (collection == null || bVar == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (E e : collection) {
            if (bVar.m29108a(e)) {
                arrayList.add(e);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public static <E> Collection<E> m29126d(Collection<E> collection, AbstractC2005b<E> bVar) {
        if (collection == null || bVar == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (E e : collection) {
            if (!bVar.m29108a(e)) {
                arrayList.add(e);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <E1, E2> void m29147a(Collection<E1> collection, AbstractC2006c<E1, E2> cVar) {
        if (collection != null && cVar != 0) {
            if (collection instanceof List) {
                ListIterator listIterator = ((List) collection).listIterator();
                while (listIterator.hasNext()) {
                    listIterator.set(cVar.m29107a(listIterator.next()));
                }
                return;
            }
            Collection<? extends E1> b = m29135b(collection, cVar);
            collection.clear();
            collection.addAll(b);
        }
    }

    /* renamed from: b */
    public static <E1, E2> Collection<E2> m29135b(Collection<E1> collection, AbstractC2006c<E1, E2> cVar) {
        ArrayList arrayList = new ArrayList();
        if (collection == null || cVar == null) {
            return arrayList;
        }
        for (E1 e1 : collection) {
            arrayList.add(cVar.m29107a(e1));
        }
        return arrayList;
    }

    /* renamed from: e */
    public static <E> int m29122e(Collection<E> collection, AbstractC2005b<E> bVar) {
        int i = 0;
        if (collection == null || bVar == null) {
            return 0;
        }
        for (E e : collection) {
            if (bVar.m29108a(e)) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: f */
    public static <E> boolean m29118f(Collection<E> collection, AbstractC2005b<E> bVar) {
        if (collection == null || bVar == null) {
            return false;
        }
        for (E e : collection) {
            if (bVar.m29108a(e)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static <E> boolean m29146a(Collection<E> collection, E e) {
        return (collection == null || e == null || !collection.add(e)) ? false : true;
    }

    /* renamed from: a */
    public static <E> void m29143a(Collection<E> collection, Iterator<E> it) {
        if (collection != null && it != null) {
            while (it.hasNext()) {
                collection.add(it.next());
            }
        }
    }

    /* renamed from: a */
    public static <E> void m29144a(Collection<E> collection, Enumeration<E> enumeration) {
        if (collection != null && enumeration != null) {
            while (enumeration.hasMoreElements()) {
                collection.add(enumeration.nextElement());
            }
        }
    }

    /* renamed from: a */
    public static <E> void m29142a(Collection<E> collection, E[] eArr) {
        if (collection != null && eArr != null && eArr.length != 0) {
            collection.addAll(Arrays.asList(eArr));
        }
    }

    /* renamed from: a */
    public static Object m29153a(Object obj, int i) {
        if (obj == null) {
            return null;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Index cannot be negative: " + i);
        } else if (obj instanceof Map) {
            return m29153a(((Map) obj).entrySet().iterator(), i);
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
                return m29153a(((Collection) obj).iterator(), i);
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

    /* renamed from: a */
    public static int m29154a(Object obj) {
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
            return i;
        } else if (obj instanceof Enumeration) {
            Enumeration enumeration = (Enumeration) obj;
            while (enumeration.hasMoreElements()) {
                i++;
                enumeration.nextElement();
            }
            return i;
        } else {
            try {
                return Array.getLength(obj);
            } catch (IllegalArgumentException unused) {
                throw new IllegalArgumentException("Unsupported object type: " + obj.getClass().getName());
            }
        }
    }

    /* renamed from: b */
    public static boolean m29138b(Object obj) {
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

    /* renamed from: d */
    public static boolean m29127d(Collection collection) {
        return collection == null || collection.size() == 0;
    }

    /* renamed from: e */
    public static boolean m29123e(Collection collection) {
        return !m29127d(collection);
    }

    /* renamed from: i */
    public static <E> Collection<E> m29111i(Collection<E> collection, Collection<E> collection2) {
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

    /* renamed from: j */
    public static <E> Collection<E> m29110j(Collection<E> collection, Collection<E> collection2) {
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

    /* renamed from: a */
    public static <T> void m29140a(List<T> list) {
        Collections.shuffle(list);
    }

    /* renamed from: f */
    public static String m29119f(Collection collection) {
        return collection == null ? "null" : collection.toString();
    }
}
