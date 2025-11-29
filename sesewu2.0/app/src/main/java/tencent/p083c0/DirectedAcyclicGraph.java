package tencent.p083c0;

import java.util.ArrayList;
import java.util.HashSet;
import tencent.p427n0.C3330d;
import tencent.p427n0.Pools;
import tencent.p643u.SimpleArrayMap;

/* renamed from: tencent.c0.a */
/* loaded from: classes.dex */
public final class DirectedAcyclicGraph<T> {

    /* renamed from: a */
    public final Pools<ArrayList<T>> f6405a = new C3330d(10);

    /* renamed from: b */
    public final SimpleArrayMap<T, ArrayList<T>> f6406b = new SimpleArrayMap<>();

    /* renamed from: c */
    public final ArrayList<T> f6407c = new ArrayList<>();

    /* renamed from: d */
    public final HashSet<T> f6408d = new HashSet<>();

    /* renamed from: a */
    public void m9563a(T t) {
        if (!(this.f6406b.m3233e(t) >= 0)) {
            this.f6406b.put(t, null);
        }
    }

    /* renamed from: b */
    public final void m9562b(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (!arrayList.contains(t)) {
            if (!hashSet.contains(t)) {
                hashSet.add(t);
                ArrayList<T> orDefault = this.f6406b.getOrDefault(t, null);
                if (orDefault != null) {
                    int size = orDefault.size();
                    for (int i = 0; i < size; i++) {
                        m9562b(orDefault.get(i), arrayList, hashSet);
                    }
                }
                hashSet.remove(t);
                arrayList.add(t);
                return;
            }
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
    }
}
