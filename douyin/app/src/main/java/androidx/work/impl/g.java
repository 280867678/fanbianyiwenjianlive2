package androidx.work.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.work.ArrayCreatingInputMerger;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo;
import androidx.work.impl.utils.b;
import androidx.work.impl.workers.CombineContinuationsWorker;
import androidx.work.j;
import androidx.work.k;
import androidx.work.l;
import androidx.work.p;
import androidx.work.s;
import c.c.b.a.a.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: WorkContinuationImpl.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class g extends p {
    private static final String j = j.a("WorkContinuationImpl");

    /* renamed from: a  reason: collision with root package name */
    private final j f2223a;

    /* renamed from: b  reason: collision with root package name */
    private final String f2224b;

    /* renamed from: c  reason: collision with root package name */
    private final ExistingWorkPolicy f2225c;

    /* renamed from: d  reason: collision with root package name */
    private final List<? extends s> f2226d;
    private final List<String> e;
    private final List<String> f;
    private final List<g> g;
    private boolean h;
    private l i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(@NonNull j jVar, @NonNull List<? extends s> list) {
        this(jVar, null, ExistingWorkPolicy.KEEP, list, null);
    }

    @Override // androidx.work.p
    @NonNull
    public l a() {
        if (!this.h) {
            b bVar = new b(this);
            this.f2223a.l().b(bVar);
            this.i = bVar.b();
        } else {
            j.a().e(j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.e)), new Throwable[0]);
        }
        return this.i;
    }

    @Override // androidx.work.p
    @NonNull
    public p b(@NonNull List<k> list) {
        return list.isEmpty() ? this : new g(this.f2223a, this.f2224b, ExistingWorkPolicy.KEEP, list, Collections.singletonList(this));
    }

    @Override // androidx.work.p
    @NonNull
    public LiveData<List<WorkInfo>> c() {
        return this.f2223a.c(this.f);
    }

    public List<String> d() {
        return this.f;
    }

    public ExistingWorkPolicy e() {
        return this.f2225c;
    }

    @NonNull
    public List<String> f() {
        return this.e;
    }

    @Nullable
    public String g() {
        return this.f2224b;
    }

    public List<g> h() {
        return this.g;
    }

    @NonNull
    public List<? extends s> i() {
        return this.f2226d;
    }

    @NonNull
    public j j() {
        return this.f2223a;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean k() {
        return a(this, new HashSet());
    }

    public boolean l() {
        return this.h;
    }

    public void m() {
        this.h = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(@NonNull j jVar, String str, ExistingWorkPolicy existingWorkPolicy, @NonNull List<? extends s> list) {
        this(jVar, str, existingWorkPolicy, list, null);
    }

    g(@NonNull j jVar, String str, ExistingWorkPolicy existingWorkPolicy, @NonNull List<? extends s> list, @Nullable List<g> list2) {
        this.f2223a = jVar;
        this.f2224b = str;
        this.f2225c = existingWorkPolicy;
        this.f2226d = list;
        this.g = list2;
        this.e = new ArrayList(this.f2226d.size());
        this.f = new ArrayList();
        if (list2 != null) {
            for (g gVar : list2) {
                this.f.addAll(gVar.f);
            }
        }
        for (int i = 0; i < list.size(); i++) {
            String b2 = ((s) list.get(i)).b();
            this.e.add(b2);
            this.f.add(b2);
        }
    }

    @Override // androidx.work.p
    @NonNull
    public a<List<WorkInfo>> b() {
        androidx.work.impl.utils.k<List<WorkInfo>> a2 = androidx.work.impl.utils.k.a(this.f2223a, this.f);
        this.f2223a.l().b(a2);
        return a2.a();
    }

    @Override // androidx.work.p
    @NonNull
    protected p a(@NonNull List<p> list) {
        k a2 = new k.a(CombineContinuationsWorker.class).a(ArrayCreatingInputMerger.class).a();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<p> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((g) it.next());
        }
        return new g(this.f2223a, null, ExistingWorkPolicy.KEEP, Collections.singletonList(a2), arrayList);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    private static boolean a(@NonNull g gVar, @NonNull Set<String> set) {
        set.addAll(gVar.f());
        Set<String> a2 = a(gVar);
        for (String str : set) {
            if (a2.contains(str)) {
                return true;
            }
        }
        List<g> h = gVar.h();
        if (h != null && !h.isEmpty()) {
            for (g gVar2 : h) {
                if (a(gVar2, set)) {
                    return true;
                }
            }
        }
        set.removeAll(gVar.f());
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static Set<String> a(g gVar) {
        HashSet hashSet = new HashSet();
        List<g> h = gVar.h();
        if (h != null && !h.isEmpty()) {
            for (g gVar2 : h) {
                hashSet.addAll(gVar2.f());
            }
        }
        return hashSet;
    }
}
