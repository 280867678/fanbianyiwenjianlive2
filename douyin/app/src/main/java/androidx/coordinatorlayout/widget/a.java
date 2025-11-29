package androidx.coordinatorlayout.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.i.h;
import b.b.i;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: DirectedAcyclicGraph.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public final class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final h.a<ArrayList<T>> f636a = new h.b(10);

    /* renamed from: b  reason: collision with root package name */
    private final i<T, ArrayList<T>> f637b = new i<>();

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<T> f638c = new ArrayList<>();

    /* renamed from: d  reason: collision with root package name */
    private final HashSet<T> f639d = new HashSet<>();

    public void a(@NonNull T t) {
        if (!this.f637b.containsKey(t)) {
            this.f637b.put(t, null);
        }
    }

    public boolean b(@NonNull T t) {
        return this.f637b.containsKey(t);
    }

    @Nullable
    public List c(@NonNull T t) {
        return this.f637b.get(t);
    }

    @Nullable
    public List<T> d(@NonNull T t) {
        int size = this.f637b.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> d2 = this.f637b.d(i);
            if (d2 != null && d2.contains(t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f637b.b(i));
            }
        }
        return arrayList;
    }

    public boolean e(@NonNull T t) {
        int size = this.f637b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> d2 = this.f637b.d(i);
            if (d2 != null && d2.contains(t)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public ArrayList<T> b() {
        this.f638c.clear();
        this.f639d.clear();
        int size = this.f637b.size();
        for (int i = 0; i < size; i++) {
            a(this.f637b.b(i), this.f638c, this.f639d);
        }
        return this.f638c;
    }

    int c() {
        return this.f637b.size();
    }

    public void a(@NonNull T t, @NonNull T t2) {
        if (!this.f637b.containsKey(t) || !this.f637b.containsKey(t2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayList = this.f637b.get(t);
        if (arrayList == null) {
            arrayList = d();
            this.f637b.put(t, arrayList);
        }
        arrayList.add(t2);
    }

    @NonNull
    private ArrayList<T> d() {
        ArrayList<T> a2 = this.f636a.a();
        return a2 == null ? new ArrayList<>() : a2;
    }

    public void a() {
        int size = this.f637b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> d2 = this.f637b.d(i);
            if (d2 != null) {
                a((ArrayList) d2);
            }
        }
        this.f637b.clear();
    }

    private void a(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (!arrayList.contains(t)) {
            if (!hashSet.contains(t)) {
                hashSet.add(t);
                ArrayList<T> arrayList2 = this.f637b.get(t);
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        a(arrayList2.get(i), arrayList, hashSet);
                    }
                }
                hashSet.remove(t);
                arrayList.add(t);
                return;
            }
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
    }

    private void a(@NonNull ArrayList<T> arrayList) {
        arrayList.clear();
        this.f636a.a(arrayList);
    }
}
