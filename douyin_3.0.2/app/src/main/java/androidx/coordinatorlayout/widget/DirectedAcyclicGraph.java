package androidx.coordinatorlayout.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.p029h.C0414h;
import androidx.p013b.SimpleArrayMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: androidx.coordinatorlayout.widget.a */
/* loaded from: classes.dex */
public final class DirectedAcyclicGraph<T> {

    /* renamed from: a */
    private final C0414h.AbstractC0415a<ArrayList<T>> f2722a = new C0414h.C0416b(10);

    /* renamed from: b */
    private final SimpleArrayMap<T, ArrayList<T>> f2723b = new SimpleArrayMap<>();

    /* renamed from: c */
    private final ArrayList<T> f2724c = new ArrayList<>();

    /* renamed from: d */
    private final HashSet<T> f2725d = new HashSet<>();

    /* renamed from: a */
    public void m36524a(@NonNull T t) {
        if (!this.f2723b.containsKey(t)) {
            this.f2723b.put(t, null);
        }
    }

    /* renamed from: b */
    public boolean m36519b(@NonNull T t) {
        return this.f2723b.containsKey(t);
    }

    /* renamed from: a */
    public void m36523a(@NonNull T t, @NonNull T t2) {
        if (!this.f2723b.containsKey(t) || !this.f2723b.containsKey(t2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayList = this.f2723b.get(t);
        if (arrayList == null) {
            arrayList = m36516d();
            this.f2723b.put(t, arrayList);
        }
        arrayList.add(t2);
    }

    @Nullable
    /* renamed from: c */
    public List m36517c(@NonNull T t) {
        return this.f2723b.get(t);
    }

    @Nullable
    /* renamed from: d */
    public List<T> m36515d(@NonNull T t) {
        int size = this.f2723b.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> c = this.f2723b.m37277c(i);
            if (c != null && c.contains(t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f2723b.m37279b(i));
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public boolean m36514e(@NonNull T t) {
        int size = this.f2723b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> c = this.f2723b.m37277c(i);
            if (c != null && c.contains(t)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m36525a() {
        int size = this.f2723b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> c = this.f2723b.m37277c(i);
            if (c != null) {
                m36521a((ArrayList) c);
            }
        }
        this.f2723b.clear();
    }

    @NonNull
    /* renamed from: b */
    public ArrayList<T> m36520b() {
        this.f2724c.clear();
        this.f2725d.clear();
        int size = this.f2723b.size();
        for (int i = 0; i < size; i++) {
            m36522a(this.f2723b.m37279b(i), this.f2724c, this.f2725d);
        }
        return this.f2724c;
    }

    /* renamed from: a */
    private void m36522a(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (!arrayList.contains(t)) {
            if (!hashSet.contains(t)) {
                hashSet.add(t);
                ArrayList<T> arrayList2 = this.f2723b.get(t);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        m36522a(arrayList2.get(i), arrayList, hashSet);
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
    int m36518c() {
        return this.f2723b.size();
    }

    @NonNull
    /* renamed from: d */
    private ArrayList<T> m36516d() {
        ArrayList<T> a = this.f2722a.mo24236a();
        return a == null ? new ArrayList<>() : a;
    }

    /* renamed from: a */
    private void m36521a(@NonNull ArrayList<T> arrayList) {
        arrayList.clear();
        this.f2722a.mo24235a(arrayList);
    }
}
