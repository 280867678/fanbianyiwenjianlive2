package cd;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.cloudinject.feature.ann.Dex2C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

@Dex2C
/* renamed from: cd.̖̖̙̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22415 {
    /* renamed from: ̗̗̖̙  reason: not valid java name and contains not printable characters */
    public static String m72737(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: ̗̗̗̙  reason: not valid java name and contains not printable characters */
    public static String m72738(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: ̗̙̗̙  reason: not valid java name and contains not printable characters */
    public static int m72740(boolean z) {
        return z ? 1 : 0;
    }

    /* renamed from: ̗ */
    public static <A, B, C> C22355<A, B, C> m69503(A a, B b, C c) {
        return new C22355<>(a, b, c);
    }

    /* renamed from: ̗ */
    public static <E> AbstractC22426<E> m69509(AbstractC22426<E> r1) {
        return new C22414(r1);
    }

    /* renamed from: ̙̙ */
    public static int m69452(int i, int i2, int i3) {
        return Math.min(Math.max(i2, i), i3);
    }

    /* renamed from: ̖ */
    public static int m69529(int... iArr) {
        int i = Integer.MIN_VALUE;
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    /* renamed from: ̗ */
    public static <E> E m69508(AbstractC22426<E> r2, List<E> list) {
        if (m69498(list)) {
            return null;
        }
        for (E e : list) {
            if (r2.mo72732(e)) {
                return e;
            }
        }
        return null;
    }

    /* renamed from: ̗ */
    public static <E> E m69500(E e, List<E> list) {
        return (E) m69508((AbstractC22426<Object>) new C22413(e), (List<Object>) list);
    }

    /* renamed from: ̖ */
    public static <E> int m69539(AbstractC22426<E> r3, List<E> list) {
        int i = m69471(list);
        int i2 = 0;
        while (i2 < i && !r3.mo72732(list.get(i2))) {
            i2++;
        }
        if (i2 == i) {
            return -1;
        }
        return i2;
    }

    /* renamed from: ̖ */
    public static <K, V> V m69536(K k, List<Pair<K, V>> list) {
        if (m69498(list)) {
            return null;
        }
        for (Pair<K, V> pair : list) {
            if (k == pair.first) {
                return (V) pair.second;
            }
        }
        return null;
    }

    /* renamed from: ̗ */
    public static <E> E m69516(int i, SparseArray<E> sparseArray) {
        if (m69464((SparseArray<?>) sparseArray)) {
            return null;
        }
        return sparseArray.get(i);
    }

    /* renamed from: ̗ */
    public static <E> List<E> m69507(AbstractC22428<E> r3, List<E> list) {
        ArrayList arrayList = new ArrayList();
        if (!m69498(list)) {
            for (E e : list) {
                if (m69508((AbstractC22426<Object>) new C22420(r3, e), (List<Object>) arrayList) == null) {
                    arrayList.add(e);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: ̗̖ */
    public static <E> List<E> m69480(List<E> list) {
        return m69507((AbstractC22428) new C22419(), (List) list);
    }

    /* renamed from: ̗ */
    public static boolean m69498(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    /* renamed from: ̖ */
    public static <T> boolean m69527(T[] tArr) {
        return tArr == null || tArr.length == 0;
    }

    /* renamed from: ̗̙ */
    public static boolean m69464(SparseArray<?> sparseArray) {
        return sparseArray == null || sparseArray.size() == 0;
    }

    /* renamed from: ̗ */
    public static boolean m69512(SparseIntArray sparseIntArray) {
        return sparseIntArray == null || sparseIntArray.size() == 0;
    }

    /* renamed from: ̗̙ */
    public static boolean m69458(int[] iArr) {
        return iArr == null || iArr.length == 0;
    }

    /* renamed from: ̗ */
    public static boolean m69490(long[] jArr) {
        return jArr == null || jArr.length == 0;
    }

    /* renamed from: ̖̙ */
    public static boolean m69520(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    /* renamed from: ̖ */
    public static boolean m69530(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    /* renamed from: ̖ */
    public static boolean m69535(Collection<?> collection) {
        return collection != null && !collection.isEmpty();
    }

    /* renamed from: ̗̙ */
    public static <T> boolean m69456(T[] tArr) {
        return tArr != null && tArr.length > 0;
    }

    /* renamed from: ̗̗ */
    public static boolean m69474(SparseArray<?> sparseArray) {
        return sparseArray == null && sparseArray.size() == 0;
    }

    /* renamed from: ̖ */
    public static boolean m69540(SparseIntArray sparseIntArray) {
        return sparseIntArray != null && sparseIntArray.size() > 0;
    }

    /* renamed from: ̗̗ */
    public static boolean m69468(int[] iArr) {
        return iArr != null && iArr.length > 0;
    }

    /* renamed from: ̖ */
    public static boolean m69528(long[] jArr) {
        return jArr != null && jArr.length > 0;
    }

    /* renamed from: ̗̗̖  reason: not valid java name and contains not printable characters */
    public static boolean m72736(CharSequence charSequence) {
        return charSequence != null && charSequence.length() > 0;
    }

    /* renamed from: ̗̙ */
    public static boolean m69459(Map<?, ?> map) {
        return map != null && !map.isEmpty();
    }

    /* renamed from: ̗̙ */
    public static int m69461(Collection<?> collection) {
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    public static int m72741(CharSequence charSequence) {
        if (charSequence == null) {
            return 0;
        }
        return charSequence.length();
    }

    /* renamed from: ̗̗ */
    public static <T> int m69466(T[] tArr) {
        if (tArr == null) {
            return 0;
        }
        return tArr.length;
    }

    /* renamed from: ̗̖ */
    public static int m69477(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        return iArr.length;
    }

    /* renamed from: ̗̙ */
    public static int m69457(long[] jArr) {
        if (jArr == null) {
            return 0;
        }
        return jArr.length;
    }

    /* renamed from: ̗̗ */
    public static int m69469(Map<?, ?> map) {
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* renamed from: ̗̖ */
    public static int m69485(SparseArray<?> sparseArray) {
        if (sparseArray == null) {
            return 0;
        }
        return sparseArray.size();
    }

    /* renamed from: ̗̙ */
    public static int m69463(SparseIntArray sparseIntArray) {
        if (sparseIntArray == null) {
            return 0;
        }
        return sparseIntArray.size();
    }

    /* renamed from: ̗̗ */
    public static int m69471(Collection<?> collection) {
        return m69461(collection);
    }

    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    public static int m72739(CharSequence charSequence) {
        return m72741(charSequence);
    }

    /* renamed from: ̗̖ */
    public static <T> int m69476(T[] tArr) {
        return m69466(tArr);
    }

    /* renamed from: ̙̙ */
    public static int m69447(int[] iArr) {
        return m69477(iArr);
    }

    /* renamed from: ̗̖ */
    public static int m69478(Map<?, ?> map) {
        return m69469(map);
    }

    /* renamed from: ̙̙ */
    public static int m69451(SparseArray<?> sparseArray) {
        return m69485(sparseArray);
    }

    /* renamed from: ̗̗ */
    public static int m69473(SparseIntArray sparseIntArray) {
        return m69463(sparseIntArray);
    }

    /* renamed from: ̗ */
    public static <T> boolean m69499(T t, T[] tArr) {
        return !m69527(tArr) && Arrays.asList(tArr).contains(t);
    }

    /* renamed from: ̗ */
    public static <T> boolean m69502(T t, Collection<T> collection) {
        return !m69498((Collection<?>) collection) && collection.contains(t);
    }

    public static <T> void swap(List<T> list, int i, int i2) {
        T t = list.get(i);
        list.set(i, list.get(i2));
        list.set(i2, t);
    }

    /* renamed from: ̗ */
    public static <T> void m69487(T[] tArr, int i, int i2) {
        T t = tArr[i];
        tArr[i] = tArr[i2];
        tArr[i2] = t;
    }

    /* renamed from: ̖ */
    public static <T> void m69533(List<T> list, int i, int i2) {
        T t = list.get(i);
        int i3 = i < i2 ? 1 : -1;
        while (i != i2) {
            int i4 = i + i3;
            list.set(i, list.get(i4));
            i = i4;
        }
        list.set(i2, t);
    }

    /* renamed from: ̖ */
    public static <T> void m69526(T[] tArr, int i, int i2) {
        T t = tArr[i];
        int i3 = i < i2 ? 1 : -1;
        while (i != i2) {
            int i4 = i + i3;
            tArr[i] = tArr[i4];
            i = i4;
        }
        tArr[i2] = t;
    }

    /* renamed from: ̗ */
    public static <E> List<E> m69493(List<E> list, E e) {
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(e);
        return list;
    }

    /* renamed from: ̗ */
    public static <E> List<E> m69506(AbstractC22428<E> r3, List<E> list, E e) {
        int i = m69471(list);
        int i2 = 0;
        while (i2 < i && !r3.mo69443(list.get(i2), e)) {
            i2++;
        }
        if (i2 < i) {
            list.remove(i2);
        }
        return list;
    }

    /* renamed from: ̖ */
    public static <E> List<E> m69532(List<E> list, E e) {
        return m69506((AbstractC22428) new C22418(), (List) list, (Object) e);
    }

    /* renamed from: ̗̙ */
    public static <E> Pair<List<E>, List<E>> m69462(AbstractC22426<E> r1, List<E> list) {
        return Pair.create(m69472(r1, list), m69483(r1, list));
    }

    /* renamed from: ̗ */
    public static <E> List<E> m69515(int i, List<E> list) {
        ArrayList arrayList = new ArrayList();
        if (m69498(list) || i <= 0) {
            return arrayList;
        }
        arrayList.addAll(list.subList(0, Math.min(i, m69471(list))));
        return arrayList;
    }

    /* renamed from: ̗̙ */
    public static String m69465(int i, String str) {
        return str.substring(0, m69452(i, 0, m72739(str)));
    }

    /* renamed from: ̗ */
    public static <K, V> Map<K, V> m69514(int i, Map<K, V> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            i--;
            if (i > 0) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return hashMap;
    }

    /* renamed from: ̗̗ */
    public static <E> List<E> m69472(AbstractC22426<E> r3, List<E> list) {
        int i = m69471(list);
        int i2 = 0;
        while (i2 < i && r3.mo72732(list.get(i2))) {
            i2++;
        }
        return m69515(i2, list);
    }

    /* renamed from: ̖ */
    public static <E> List<E> m69541(int i, List<E> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null || i > m69471(list)) {
            return arrayList;
        }
        arrayList.addAll(list.subList(Math.max(0, i), m69471(list)));
        return arrayList;
    }

    /* renamed from: ̗̗ */
    public static String m69475(int i, String str) {
        return (str == null || i > m72739(str)) ? "" : str.substring(Math.max(0, i));
    }

    /* renamed from: ̗̖ */
    public static <E> List<E> m69483(AbstractC22426<E> r3, List<E> list) {
        int i = m69471(list);
        for (int i2 = 0; i2 < i && r3.mo72732(list.get(i2)); i2++) {
        }
        return m69541(i, (List) list);
    }

    /* renamed from: ̗ */
    public static <E> E m69495(LinkedList<E> linkedList) {
        if (m69498((Collection<?>) linkedList)) {
            return null;
        }
        return linkedList.element();
    }

    /* renamed from: ̖ */
    public static <E> LinkedList<E> m69534(LinkedList<E> linkedList) {
        if (m69498((Collection<?>) linkedList)) {
            return linkedList;
        }
        LinkedList<E> linkedList2 = new LinkedList<>(linkedList);
        linkedList2.remove();
        return linkedList2;
    }

    /* renamed from: ̗ */
    public static <E> LinkedList<E> m69501(E e, LinkedList<E> linkedList) {
        if (m69498((Collection<?>) linkedList)) {
            linkedList = new LinkedList<>();
        }
        linkedList.addFirst(e);
        return linkedList;
    }

    /* renamed from: ̖̙ */
    public static <E> E m69519(List<E> list) {
        if (m69498(list)) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: ̙̙ */
    public static <E> E m69448(List<E> list) {
        if (m69461(list) < 2) {
            return null;
        }
        return list.get(1);
    }

    /* renamed from: ̙̗ */
    public static <E> E m69454(List<E> list) {
        if (m69498(list)) {
            return null;
        }
        return list.get(m69523((List<?>) list));
    }

    /* renamed from: ̖̗ */
    public static int m69523(List<?> list) {
        if (m69498(list)) {
            return -1;
        }
        return list.size() - 1;
    }

    /* renamed from: ̗̖ */
    public static <E> E m69481(Collection<E> collection) {
        if (m69498((Collection<?>) collection)) {
            return null;
        }
        return collection.iterator().next();
    }

    /* renamed from: ̙̙ */
    public static <E> List<E> m69449(Collection<? extends E> collection) {
        return m69498(collection) ? new ArrayList() : new ArrayList(collection);
    }

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    public static <T> List<T> m72742(T t) {
        return Collections.singletonList(t);
    }

    /* renamed from: ̖̙ */
    public static <T> List<T> m69517(T[] tArr) {
        ArrayList arrayList = new ArrayList();
        if (!m69527(tArr)) {
            for (T t : tArr) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    /* renamed from: ̙̗ */
    public static List<Integer> m69453(int[] iArr) {
        ArrayList arrayList = new ArrayList();
        if (!m69458(iArr)) {
            for (int i : iArr) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    /* renamed from: ̗̗ */
    public static List<Long> m69467(long[] jArr) {
        ArrayList arrayList = new ArrayList();
        if (!m69490(jArr)) {
            for (long j : jArr) {
                arrayList.add(Long.valueOf(j));
            }
        }
        return arrayList;
    }

    /* renamed from: ̖̙ */
    public static <E> List<Pair<Integer, E>> m69521(SparseArray<E> sparseArray) {
        ArrayList arrayList = new ArrayList();
        if (!m69464((SparseArray<?>) sparseArray)) {
            for (int i = 0; i < sparseArray.size(); i++) {
                arrayList.add(Pair.create(Integer.valueOf(sparseArray.keyAt(i)), sparseArray.valueAt(i)));
            }
        }
        return arrayList;
    }

    /* renamed from: ̗̖ */
    public static List<Pair<Integer, Integer>> m69484(SparseIntArray sparseIntArray) {
        ArrayList arrayList = new ArrayList();
        if (!m69512(sparseIntArray)) {
            for (int i = 0; i < sparseIntArray.size(); i++) {
                arrayList.add(Pair.create(Integer.valueOf(sparseIntArray.keyAt(i)), Integer.valueOf(sparseIntArray.valueAt(i))));
            }
        }
        return arrayList;
    }

    /* renamed from: ̖̖ */
    public static int[] m69524(List<Integer> list) {
        int i = m69471(list);
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = list.get(i2).intValue();
        }
        return iArr;
    }

    /* renamed from: ̙̖ */
    public static List<Integer> m69455(List<Long> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Long l : list) {
            arrayList.add(Integer.valueOf(l.intValue()));
        }
        return arrayList;
    }

    /* renamed from: ̗̖̙  reason: not valid java name and contains not printable characters */
    public static List<Long> m72735(List<Integer> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : list) {
            arrayList.add(Long.valueOf(num.longValue()));
        }
        return arrayList;
    }

    /* renamed from: ̗̖̗  reason: not valid java name and contains not printable characters */
    public static <E> List<E> m72734(List<E> list) {
        return list == null ? new ArrayList() : list;
    }

    /* renamed from: ̖̗ */
    public static <E> E[] m69522(E[] eArr) {
        return eArr == null ? (E[]) new Object[0] : eArr;
    }

    /* renamed from: ̖̙ */
    public static int[] m69518(int[] iArr) {
        return iArr == null ? new int[0] : iArr;
    }

    /* renamed from: ̗ */
    public static <A, B> List<Pair<A, B>> m69492(List<A> list, List<B> list2) {
        ArrayList arrayList = new ArrayList();
        if (!m69498(list) && !m69498(list2)) {
            Iterator<A> it2 = list.iterator();
            Iterator<B> it3 = list2.iterator();
            while (it2.hasNext() && it3.hasNext()) {
                arrayList.add(Pair.create(it2.next(), it3.next()));
            }
        }
        return arrayList;
    }

    /* renamed from: ̖ */
    public static boolean m69537(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    /* renamed from: ̗̖ */
    public static boolean m69482(String str, String str2) {
        if (m69520(str)) {
            return true;
        }
        if (m69520(str2)) {
            return false;
        }
        return str2.startsWith(str);
    }

    /* renamed from: ̖ */
    public static <E> boolean m69531(List<E> list, List<E> list2) {
        if (m69498(list)) {
            return true;
        }
        if (m69498(list2)) {
            return false;
        }
        return m69537((Object) list, (Object) m69515(m69471(list), list2));
    }

    /* renamed from: ̗ */
    public static <T> void m69486(T[] tArr, Object[] objArr) {
        for (int i = 0; i < objArr.length; i++) {
            tArr[i] = objArr;
        }
    }

    /* renamed from: ̗̙ */
    public static <T> List<T> m69460(List<T> list, List<T> list2) {
        List<T> list3 = m72734(list);
        list3.addAll(m72734(list2));
        return list3;
    }

    /* renamed from: ̖ */
    public static <T> T[] m69525(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) new Object[m69476(tArr) + m69476(tArr2)];
        int i = 0;
        for (T t : tArr) {
            i++;
            tArr3[i] = t;
        }
        for (T t2 : tArr2) {
            i++;
            tArr3[i] = t2;
        }
        return tArr3;
    }

    /* renamed from: ̗ */
    public static int[] m69491(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[m69447(iArr) + m69447(iArr2)];
        int i = 0;
        for (int i2 : iArr) {
            i++;
            iArr3[i] = i2;
        }
        for (int i3 : iArr2) {
            i++;
            iArr3[i] = i3;
        }
        return iArr3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ̗ */
    public static <T> List<T> m69505(AbstractC22428<T> r4, List<T> list, List<T> list2) {
        List<T> list3 = m72734(list2);
        if (m69498(list)) {
            return list3;
        }
        for (T t : list3) {
            boolean z = false;
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (r4.mo69443(it2.next(), t)) {
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z) {
                list.add(t);
            }
        }
        return list;
    }

    /* renamed from: ̗̗ */
    public static <T> List<T> m69470(List<T> list, List<T> list2) {
        return m69505((AbstractC22428) new C22424(), (List) list, (List) list2);
    }

    /* renamed from: ̖ */
    public static <T> List<T> m69538(AbstractC22428<T> r1, List<T> list, List<T> list2) {
        List<T> list3 = m69449((Collection) list);
        for (T t : list2) {
            list3 = m69506(r1, list3, t);
        }
        return list3;
    }

    /* renamed from: ̗̖ */
    public static <T> List<T> m69479(List<T> list, List<T> list2) {
        return m69538(new C22423(), list, list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ̗ */
    public static <A, B> List<B> m69511(AbstractC22354<B, A> r2, List<A> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : m72734(list)) {
            arrayList.add(r2.apply(obj));
        }
        return arrayList;
    }

    /* renamed from: ̙̙ */
    public static <E> List<E> m69450(AbstractC22426<E> r3, List<E> list) {
        ArrayList arrayList = new ArrayList();
        for (E e : list) {
            if (r3.mo72732(e)) {
                arrayList.add(e);
            }
        }
        return arrayList;
    }

    /* renamed from: ̗ */
    public static <S, E> S m69510(AbstractC22422<S, S, E> r1, S s, Collection<E> collection) {
        if (!m69498((Collection<?>) collection)) {
            for (E e : collection) {
                s = r1.apply(s, e);
            }
        }
        return s;
    }

    /* renamed from: ̗ */
    public static <E> List<E> m69497(Comparator<E> comparator, E e, List<E> list) {
        int binarySearch = Collections.binarySearch(list, e, comparator);
        if (binarySearch < 0) {
            binarySearch = (-binarySearch) - 1;
        }
        list.add((-binarySearch) - 1, e);
        return list;
    }

    /* renamed from: ̗ */
    public static <E> List<E> m69496(Comparator<E> comparator, List<E> list) {
        List<E> list2 = m72734(list);
        try {
            Collections.sort(list2, comparator);
        } catch (Exception unused) {
        }
        return list2;
    }

    /* renamed from: ̗ */
    public static int m69489(Integer[] numArr) {
        int i = 0;
        for (Integer num : numArr) {
            i += num.intValue();
        }
        return i;
    }

    /* renamed from: ̗ */
    public static long m69488(Long[] lArr) {
        long j = 0;
        for (Long l : lArr) {
            j += l.longValue();
        }
        return j;
    }

    /* renamed from: ̗̖̖  reason: not valid java name and contains not printable characters */
    public static int m72733(List<Integer> list) {
        int i = 0;
        for (Integer num : list) {
            i += num.intValue();
        }
        return i;
    }

    /* renamed from: ̗ */
    public static long m69494(List<Long> list, Long l) {
        long j = 0;
        for (Long l2 : list) {
            j += l2.longValue();
        }
        return j;
    }

    /* renamed from: ̗ */
    public static int m69504(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: ̖ */
    public static <E> List<E> m69542(int i, E e) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            i--;
            if (i <= 0) {
                return arrayList;
            }
            arrayList.add(e);
        }
    }

    /* renamed from: ̗ */
    public static <E> List<E> m69513(int i, Callable<E> callable) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            i--;
            if (i <= 0) {
                break;
            }
            try {
                arrayList.add(callable.call());
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }
}
