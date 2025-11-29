package androidx.coordinatorlayout.widget;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p006b.p020d.C0921g;
import p006b.p028g.p037k.AbstractC1060e;
import p006b.p028g.p037k.C1061f;

/* renamed from: androidx.coordinatorlayout.widget.a */
/* loaded from: classes.dex */
public final class C0419a<T> {

    /* renamed from: a */
    private final AbstractC1060e<ArrayList<T>> f2670a = new C1061f(10);

    /* renamed from: b */
    private final C0921g<T, ArrayList<T>> f2671b = new C0921g<>();

    /* renamed from: c */
    private final ArrayList<T> f2672c = new ArrayList<>();

    /* renamed from: d */
    private final HashSet<T> f2673d = new HashSet<>();

    /* renamed from: e */
    private void m2361e(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t)) {
            return;
        }
        if (hashSet.contains(t)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t);
        ArrayList<T> arrayList2 = this.f2671b.get(t);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                m2361e(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(t);
        arrayList.add(t);
    }

    /* renamed from: f */
    private ArrayList<T> m2362f() {
        ArrayList<T> mo5915b = this.f2670a.mo5915b();
        return mo5915b == null ? new ArrayList<>() : mo5915b;
    }

    /* renamed from: k */
    private void m2363k(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f2670a.mo5914a(arrayList);
    }

    /* renamed from: a */
    public void mo2602a(T t, T t2) {
        if (!this.f2671b.containsKey(t) || !this.f2671b.containsKey(t2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayList = this.f2671b.get(t);
        if (arrayList == null) {
            arrayList = m2362f();
            this.f2671b.put(t, arrayList);
        }
        arrayList.add(t2);
    }

    /* renamed from: b */
    public void mo2603b(T t) {
        if (!this.f2671b.containsKey(t)) {
            this.f2671b.put(t, null);
        }
    }

    /* renamed from: c */
    public void mo2604c() {
        int size = this.f2671b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> mo5389m = this.f2671b.mo5389m(i);
            if (mo5389m != null) {
                m2363k(mo5389m);
            }
        }
        this.f2671b.clear();
    }

    /* renamed from: d */
    public boolean mo2605d(T t) {
        return this.f2671b.containsKey(t);
    }

    /* renamed from: g */
    public List mo2606g(T t) {
        return this.f2671b.get(t);
    }

    /* renamed from: h */
    public List<T> mo2607h(T t) {
        int size = this.f2671b.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> mo5389m = this.f2671b.mo5389m(i);
            if (mo5389m != null && mo5389m.contains(t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f2671b.mo5384i(i));
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public ArrayList<T> mo2608i() {
        this.f2672c.clear();
        this.f2673d.clear();
        int size = this.f2671b.size();
        for (int i = 0; i < size; i++) {
            m2361e(this.f2671b.mo5384i(i), this.f2672c, this.f2673d);
        }
        return this.f2672c;
    }

    /* renamed from: j */
    public boolean mo2609j(T t) {
        int size = this.f2671b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> mo5389m = this.f2671b.mo5389m(i);
            if (mo5389m != null && mo5389m.contains(t)) {
                return true;
            }
        }
        return false;
    }
}
