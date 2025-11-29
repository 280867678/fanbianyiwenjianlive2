package androidx.coordinatorlayout.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.p032h.C0534h;
import androidx.p013b.SimpleArrayMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: androidx.coordinatorlayout.widget.a */
/* loaded from: classes.dex */
public final class DirectedAcyclicGraph<T> {

    /* renamed from: a */
    private final C0534h.AbstractC0535a<ArrayList<T>> f4050a = new C0534h.C0536b(10);

    /* renamed from: b */
    private final SimpleArrayMap<T, ArrayList<T>> f4051b = new SimpleArrayMap<>();

    /* renamed from: c */
    private final ArrayList<T> f4052c = new ArrayList<>();

    /* renamed from: d */
    private final HashSet<T> f4053d = new HashSet<>();

    /* renamed from: a */
    public void m40359a(@NonNull T t) {
        if (!this.f4051b.containsKey(t)) {
            this.f4051b.put(t, null);
        }
    }

    /* renamed from: b */
    public boolean m40354b(@NonNull T t) {
        return this.f4051b.containsKey(t);
    }

    /* renamed from: a */
    public void m40358a(@NonNull T t, @NonNull T t2) {
        if (!this.f4051b.containsKey(t) || !this.f4051b.containsKey(t2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayList = this.f4051b.get(t);
        if (arrayList == null) {
            arrayList = m40351d();
            this.f4051b.put(t, arrayList);
        }
        arrayList.add(t2);
    }

    @Nullable
    /* renamed from: c */
    public List m40352c(@NonNull T t) {
        return this.f4051b.get(t);
    }

    @Nullable
    /* renamed from: d */
    public List<T> m40350d(@NonNull T t) {
        int size = this.f4051b.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> c = this.f4051b.m42199c(i);
            if (c != null && c.contains(t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f4051b.m42201b(i));
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public boolean m40349e(@NonNull T t) {
        int size = this.f4051b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> c = this.f4051b.m42199c(i);
            if (c != null && c.contains(t)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m40360a() {
        int size = this.f4051b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> c = this.f4051b.m42199c(i);
            if (c != null) {
                m40356a((ArrayList) c);
            }
        }
        this.f4051b.clear();
    }

    @NonNull
    /* renamed from: b */
    public ArrayList<T> m40355b() {
        this.f4052c.clear();
        this.f4053d.clear();
        int size = this.f4051b.size();
        for (int i = 0; i < size; i++) {
            m40357a(this.f4051b.m42201b(i), this.f4052c, this.f4053d);
        }
        return this.f4052c;
    }

    /* renamed from: a */
    private void m40357a(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (!arrayList.contains(t)) {
            if (!hashSet.contains(t)) {
                hashSet.add(t);
                ArrayList<T> arrayList2 = this.f4051b.get(t);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        m40357a(arrayList2.get(i), arrayList, hashSet);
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
    int m40353c() {
        return this.f4051b.size();
    }

    @NonNull
    /* renamed from: d */
    private ArrayList<T> m40351d() {
        ArrayList<T> a = this.f4050a.mo27369a();
        return a == null ? new ArrayList<>() : a;
    }

    /* renamed from: a */
    private void m40356a(@NonNull ArrayList<T> arrayList) {
        arrayList.clear();
        this.f4050a.mo27368a(arrayList);
    }
}
