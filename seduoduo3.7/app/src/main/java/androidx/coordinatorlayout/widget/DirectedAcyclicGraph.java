package androidx.coordinatorlayout.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes.dex */
public final class DirectedAcyclicGraph<T> {

    /* renamed from: a */
    public final Pools.Pool<ArrayList<T>> f2957a = new Pools.SimplePool(10);

    /* renamed from: b */
    public final SimpleArrayMap<T, ArrayList<T>> f2958b = new SimpleArrayMap<>();

    /* renamed from: c */
    public final ArrayList<T> f2959c = new ArrayList<>();

    /* renamed from: d */
    public final HashSet<T> f2960d = new HashSet<>();

    /* renamed from: a */
    public void m40364a(@NonNull T t) {
        if (!this.f2958b.containsKey(t)) {
            this.f2958b.put(t, null);
        }
    }

    /* renamed from: b */
    public boolean m40359b(@NonNull T t) {
        return this.f2958b.containsKey(t);
    }

    @Nullable
    /* renamed from: c */
    public List m40357c(@NonNull T t) {
        return this.f2958b.get(t);
    }

    @Nullable
    /* renamed from: d */
    public List<T> m40356d(@NonNull T t) {
        int size = this.f2958b.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> e = this.f2958b.m41421e(i);
            if (e != null && e.contains(t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f2958b.m41422c(i));
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public boolean m40355e(@NonNull T t) {
        int size = this.f2958b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> e = this.f2958b.m41421e(i);
            if (e != null && e.contains(t)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    /* renamed from: b */
    public final ArrayList<T> m40360b() {
        ArrayList<T> a = this.f2957a.mo32039a();
        return a == null ? new ArrayList<>() : a;
    }

    @NonNull
    /* renamed from: c */
    public ArrayList<T> m40358c() {
        this.f2959c.clear();
        this.f2960d.clear();
        int size = this.f2958b.size();
        for (int i = 0; i < size; i++) {
            m40362a(this.f2958b.m41422c(i), this.f2959c, this.f2960d);
        }
        return this.f2959c;
    }

    /* renamed from: a */
    public void m40363a(@NonNull T t, @NonNull T t2) {
        if (!this.f2958b.containsKey(t) || !this.f2958b.containsKey(t2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayList = this.f2958b.get(t);
        if (arrayList == null) {
            arrayList = m40360b();
            this.f2958b.put(t, arrayList);
        }
        arrayList.add(t2);
    }

    /* renamed from: a */
    public void m40365a() {
        int size = this.f2958b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> e = this.f2958b.m41421e(i);
            if (e != null) {
                m40361a((ArrayList) e);
            }
        }
        this.f2958b.clear();
    }

    /* renamed from: a */
    public final void m40362a(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (!arrayList.contains(t)) {
            if (!hashSet.contains(t)) {
                hashSet.add(t);
                ArrayList<T> arrayList2 = this.f2958b.get(t);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        m40362a(arrayList2.get(i), arrayList, hashSet);
                    }
                }
                hashSet.remove(t);
                arrayList.add(t);
                return;
            }
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
    }

    /* renamed from: a */
    public final void m40361a(@NonNull ArrayList<T> arrayList) {
        arrayList.clear();
        this.f2957a.mo32038a(arrayList);
    }
}
