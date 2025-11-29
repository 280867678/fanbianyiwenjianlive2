package androidx.coordinatorlayout.widget;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import p006b.p020d.C0939g;
import p006b.p028g.p037k.AbstractC1078e;
import p006b.p028g.p037k.C1079f;

/* renamed from: androidx.coordinatorlayout.widget.a */
/* loaded from: classes.dex */
public final class C0430a<T> {

    /* renamed from: a */
    private final AbstractC1078e<ArrayList<T>> f2670a = new C1079f(10);

    /* renamed from: b */
    private final C0939g<T, ArrayList<T>> f2671b = new C0939g<>();

    /* renamed from: c */
    private final ArrayList<T> f2672c = new ArrayList<>();

    /* renamed from: d */
    private final HashSet<T> f2673d = new HashSet<>();

    /* renamed from: e */
    private void m24744e(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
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
                m24744e(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(t);
        arrayList.add(t);
    }

    /* renamed from: f */
    private ArrayList<T> m24743f() {
        ArrayList<T> mo12927b = this.f2670a.mo12927b();
        return mo12927b == null ? new ArrayList<>() : mo12927b;
    }

    /* renamed from: k */
    private void m24738k(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f2670a.mo12928a(arrayList);
    }

    /* renamed from: a */
    public void m24748a(T t, T t2) {
        if (!this.f2671b.containsKey(t) || !this.f2671b.containsKey(t2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayList = this.f2671b.get(t);
        if (arrayList == null) {
            arrayList = m24743f();
            this.f2671b.put(t, arrayList);
        }
        arrayList.add(t2);
    }

    /* renamed from: b */
    public void m24747b(T t) {
        if (!this.f2671b.containsKey(t)) {
            this.f2671b.put(t, null);
        }
    }

    /* renamed from: c */
    public void m24746c() {
        int size = this.f2671b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> m22527m = this.f2671b.m22527m(i);
            if (m22527m != null) {
                m24738k(m22527m);
            }
        }
        this.f2671b.clear();
    }

    /* renamed from: d */
    public boolean m24745d(T t) {
        return this.f2671b.containsKey(t);
    }

    /* renamed from: g */
    public List m24742g(T t) {
        return this.f2671b.get(t);
    }

    /* renamed from: h */
    public List<T> m24741h(T t) {
        int size = this.f2671b.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> m22527m = this.f2671b.m22527m(i);
            if (m22527m != null && m22527m.contains(t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f2671b.m22528i(i));
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public ArrayList<T> m24740i() {
        this.f2672c.clear();
        this.f2673d.clear();
        int size = this.f2671b.size();
        for (int i = 0; i < size; i++) {
            m24744e(this.f2671b.m22528i(i), this.f2672c, this.f2673d);
        }
        return this.f2672c;
    }

    /* renamed from: j */
    public boolean m24739j(T t) {
        int size = this.f2671b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> m22527m = this.f2671b.m22527m(i);
            if (m22527m != null && m22527m.contains(t)) {
                return true;
            }
        }
        return false;
    }
}
