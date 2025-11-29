package android.support.p025v4.widget;

import android.support.p025v4.p033f.C0357k;
import android.support.p025v4.p033f.SimpleArrayMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* renamed from: android.support.v4.widget.f */
/* loaded from: classes.dex */
public final class DirectedAcyclicGraph<T> {

    /* renamed from: a */
    private final C0357k.AbstractC0358a<ArrayList<T>> f2549a = new C0357k.C0359b(10);

    /* renamed from: b */
    private final SimpleArrayMap<T, ArrayList<T>> f2550b = new SimpleArrayMap<>();

    /* renamed from: c */
    private final ArrayList<T> f2551c = new ArrayList<>();

    /* renamed from: d */
    private final HashSet<T> f2552d = new HashSet<>();

    /* renamed from: a */
    public void m23536a(T t) {
        if (!this.f2550b.containsKey(t)) {
            this.f2550b.put(t, null);
        }
    }

    /* renamed from: b */
    public boolean m23531b(T t) {
        return this.f2550b.containsKey(t);
    }

    /* renamed from: a */
    public void m23535a(T t, T t2) {
        if (!this.f2550b.containsKey(t) || !this.f2550b.containsKey(t2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayList = this.f2550b.get(t);
        if (arrayList == null) {
            arrayList = m23530c();
            this.f2550b.put(t, arrayList);
        }
        arrayList.add(t2);
    }

    /* renamed from: c */
    public List m23529c(T t) {
        return this.f2550b.get(t);
    }

    /* renamed from: d */
    public List<T> m23528d(T t) {
        int size = this.f2550b.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> c = this.f2550b.m24255c(i);
            if (c != null && c.contains(t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f2550b.m24257b(i));
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public boolean m23527e(T t) {
        int size = this.f2550b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> c = this.f2550b.m24255c(i);
            if (c != null && c.contains(t)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m23537a() {
        int size = this.f2550b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> c = this.f2550b.m24255c(i);
            if (c != null) {
                m23533a((ArrayList) c);
            }
        }
        this.f2550b.clear();
    }

    /* renamed from: b */
    public ArrayList<T> m23532b() {
        this.f2551c.clear();
        this.f2552d.clear();
        int size = this.f2550b.size();
        for (int i = 0; i < size; i++) {
            m23534a(this.f2550b.m24257b(i), this.f2551c, this.f2552d);
        }
        return this.f2551c;
    }

    /* renamed from: a */
    private void m23534a(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (!arrayList.contains(t)) {
            if (!hashSet.contains(t)) {
                hashSet.add(t);
                ArrayList<T> arrayList2 = this.f2550b.get(t);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        m23534a(arrayList2.get(i), arrayList, hashSet);
                    }
                }
                hashSet.remove(t);
                arrayList.add(t);
                return;
            }
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
    }

    /* renamed from: c */
    private ArrayList<T> m23530c() {
        ArrayList<T> a = this.f2549a.mo11247a();
        return a == null ? new ArrayList<>() : a;
    }

    /* renamed from: a */
    private void m23533a(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f2549a.mo11246a(arrayList);
    }
}
