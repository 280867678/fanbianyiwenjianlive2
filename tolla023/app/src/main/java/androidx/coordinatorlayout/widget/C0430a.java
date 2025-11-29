package androidx.coordinatorlayout.widget;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p006b.p020d.C0947g;
import p006b.p028g.p037k.AbstractC1086e;
import p006b.p028g.p037k.C1087f;

/* renamed from: androidx.coordinatorlayout.widget.a */
/* loaded from: classes.dex */
public final class C0430a<T> {

    /* renamed from: a */
    private final AbstractC1086e<ArrayList<T>> f2670a = new C1087f(10);

    /* renamed from: b */
    private final C0947g<T, ArrayList<T>> f2671b = new C0947g<>();

    /* renamed from: c */
    private final ArrayList<T> f2672c = new ArrayList<>();

    /* renamed from: d */
    private final HashSet<T> f2673d = new HashSet<>();

    /* renamed from: e */
    private void m25779e(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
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
                m25779e(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(t);
        arrayList.add(t);
    }

    /* renamed from: f */
    private ArrayList<T> m25778f() {
        ArrayList<T> mo13838b = this.f2670a.mo13838b();
        return mo13838b == null ? new ArrayList<>() : mo13838b;
    }

    /* renamed from: k */
    private void m25773k(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f2670a.mo13839a(arrayList);
    }

    /* renamed from: a */
    public void m25783a(T t, T t2) {
        if (!this.f2671b.containsKey(t) || !this.f2671b.containsKey(t2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayList = this.f2671b.get(t);
        if (arrayList == null) {
            arrayList = m25778f();
            this.f2671b.put(t, arrayList);
        }
        arrayList.add(t2);
    }

    /* renamed from: b */
    public void m25782b(T t) {
        if (!this.f2671b.containsKey(t)) {
            this.f2671b.put(t, null);
        }
    }

    /* renamed from: c */
    public void m25781c() {
        int size = this.f2671b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> m23572m = this.f2671b.m23572m(i);
            if (m23572m != null) {
                m25773k(m23572m);
            }
        }
        this.f2671b.clear();
    }

    /* renamed from: d */
    public boolean m25780d(T t) {
        return this.f2671b.containsKey(t);
    }

    /* renamed from: g */
    public List m25777g(T t) {
        return this.f2671b.get(t);
    }

    /* renamed from: h */
    public List<T> m25776h(T t) {
        int size = this.f2671b.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> m23572m = this.f2671b.m23572m(i);
            if (m23572m != null && m23572m.contains(t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f2671b.m23573i(i));
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public ArrayList<T> m25775i() {
        this.f2672c.clear();
        this.f2673d.clear();
        int size = this.f2671b.size();
        for (int i = 0; i < size; i++) {
            m25779e(this.f2671b.m23573i(i), this.f2672c, this.f2673d);
        }
        return this.f2672c;
    }

    /* renamed from: j */
    public boolean m25774j(T t) {
        int size = this.f2671b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> m23572m = this.f2671b.m23572m(i);
            if (m23572m != null && m23572m.contains(t)) {
                return true;
            }
        }
        return false;
    }
}
