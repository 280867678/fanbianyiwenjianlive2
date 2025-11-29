package tencent.p486os;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.Tuples;
import tencent.p703vs.C5964j;

/* compiled from: Collections.kt */
/* renamed from: tencent.os.b */
/* loaded from: classes.dex */
public class C4211b {
    /* renamed from: a */
    public static final <T> ArrayList<T> m5270a(T... tArr) {
        C5964j.m2153e(tArr, "elements");
        return tArr.length == 0 ? new ArrayList<>() : new ArrayList<>(new Collections(tArr, true));
    }

    /* renamed from: b */
    public static final <T> T m5269b(List<? extends T> list) {
        C5964j.m2153e(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: c */
    public static final <T> int m5268c(List<? extends T> list) {
        C5964j.m2153e(list, "<this>");
        return list.size() - 1;
    }

    /* renamed from: d */
    public static final <T> T m5267d(List<? extends T> list) {
        C5964j.m2153e(list, "<this>");
        if (!list.isEmpty()) {
            return list.get(m5268c(list));
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: e */
    public static final <T> List<T> m5266e(T... tArr) {
        C5964j.m2153e(tArr, "elements");
        if (tArr.length <= 0) {
            return C4213d.f16601a;
        }
        C5964j.m2153e(tArr, "<this>");
        List<T> asList = Arrays.asList(tArr);
        C5964j.m2154d(asList, "asList(this)");
        return asList;
    }

    /* renamed from: f */
    public static final <K, V> Map<K, V> m5265f(Tuples<? extends K, ? extends V>... fVarArr) {
        C5964j.m2153e(fVarArr, "pairs");
        if (fVarArr.length <= 0) {
            return C4214e.f16602a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RxJavaPlugins.m7680k(fVarArr.length));
        C5964j.m2153e(fVarArr, "<this>");
        C5964j.m2153e(linkedHashMap, "destination");
        m5261j(linkedHashMap, fVarArr);
        return linkedHashMap;
    }

    /* renamed from: g */
    public static final <T> List<T> m5264g(T... tArr) {
        C5964j.m2153e(tArr, "elements");
        return tArr.length == 0 ? new ArrayList() : new ArrayList(new Collections(tArr, true));
    }

    /* renamed from: h */
    public static final <K, V> Map<K, V> m5263h(Tuples<? extends K, ? extends V>... fVarArr) {
        C5964j.m2153e(fVarArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RxJavaPlugins.m7680k(fVarArr.length));
        m5261j(linkedHashMap, fVarArr);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static final <T> List<T> m5262i(List<? extends T> list) {
        C5964j.m2153e(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : RxJavaPlugins.m7681j(list.get(0));
        }
        return C4213d.f16601a;
    }

    /* renamed from: j */
    public static final <K, V> void m5261j(Map<? super K, ? super V> map, Tuples<? extends K, ? extends V>[] fVarArr) {
        C5964j.m2153e(map, "<this>");
        C5964j.m2153e(fVarArr, "pairs");
        int length = fVarArr.length;
        int i = 0;
        while (i < length) {
            Tuples<? extends K, ? extends V> fVar = fVarArr[i];
            i++;
            map.put((K) fVar.m6702a(), (V) fVar.m6701b());
        }
    }

    /* renamed from: k */
    public static final void m5260k() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    /* renamed from: l */
    public static final <T> List<T> m5259l(Iterable<? extends T> iterable) {
        C5964j.m2153e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return m5262i(m5257n(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return C4213d.f16601a;
        }
        if (size != 1) {
            return m5256o(collection);
        }
        return RxJavaPlugins.m7681j(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    /* renamed from: m */
    public static final <K, V, M extends Map<? super K, ? super V>> M m5258m(Iterable<? extends Tuples<? extends K, ? extends V>> iterable, M m) {
        C5964j.m2153e(iterable, "<this>");
        C5964j.m2153e(m, "destination");
        C5964j.m2153e(m, "<this>");
        C5964j.m2153e(iterable, "pairs");
        for (Tuples<? extends K, ? extends V> fVar : iterable) {
            m.put(fVar.m6702a(), fVar.m6701b());
        }
        return m;
    }

    /* renamed from: n */
    public static final <T> List<T> m5257n(Iterable<? extends T> iterable) {
        C5964j.m2153e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return m5256o((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        C5964j.m2153e(iterable, "<this>");
        C5964j.m2153e(arrayList, "destination");
        for (T t : iterable) {
            arrayList.add(t);
        }
        return arrayList;
    }

    /* renamed from: o */
    public static final <T> List<T> m5256o(Collection<? extends T> collection) {
        C5964j.m2153e(collection, "<this>");
        return new ArrayList(collection);
    }
}
