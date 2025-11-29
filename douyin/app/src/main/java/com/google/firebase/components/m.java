package com.google.firebase.components;

import com.google.android.gms.common.internal.a0;
import com.google.firebase.i.c;
import com.google.firebase.i.d;
import com.google.firebase.k.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
public class m extends a {
    private static final a<Set<Object>> e = l.a();

    /* renamed from: a  reason: collision with root package name */
    private final Map<e<?>, r<?>> f7043a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class<?>, r<?>> f7044b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Map<Class<?>, r<Set<?>>> f7045c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final q f7046d;

    public m(Executor executor, Iterable<i> iterable, e<?>... eVarArr) {
        this.f7046d = new q(executor);
        ArrayList<e<?>> arrayList = new ArrayList();
        arrayList.add(e.a(this.f7046d, q.class, d.class, c.class));
        for (i iVar : iterable) {
            arrayList.addAll(iVar.getComponents());
        }
        Collections.addAll(arrayList, eVarArr);
        n.a(arrayList);
        for (e<?> eVar : arrayList) {
            this.f7043a.put(eVar, new r<>((a<?>) j.a(this, eVar)));
        }
        a();
        b();
    }

    private void b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<e<?>, r<?>> entry : this.f7043a.entrySet()) {
            e<?> key = entry.getKey();
            if (!key.h()) {
                r<?> value = entry.getValue();
                for (Class<? super Object> cls : key.c()) {
                    if (!hashMap.containsKey(cls)) {
                        hashMap.put(cls, new HashSet());
                    }
                    ((Set) hashMap.get(cls)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            this.f7045c.put((Class) entry2.getKey(), new r<>(k.a((Set) entry2.getValue())));
        }
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.f
    public /* bridge */ /* synthetic */ Object a(Class cls) {
        return super.a(cls);
    }

    @Override // com.google.firebase.components.f
    public <T> a<Set<T>> c(Class<T> cls) {
        r<Set<?>> rVar = this.f7045c.get(cls);
        return rVar != null ? rVar : (a<Set<T>>) e;
    }

    @Override // com.google.firebase.components.a, com.google.firebase.components.f
    public /* bridge */ /* synthetic */ Set d(Class cls) {
        return super.d(cls);
    }

    private void a() {
        for (Map.Entry<e<?>, r<?>> entry : this.f7043a.entrySet()) {
            e<?> key = entry.getKey();
            if (key.h()) {
                r<?> value = entry.getValue();
                for (Class<? super Object> cls : key.c()) {
                    this.f7044b.put(cls, value);
                }
            }
        }
        c();
    }

    private void c() {
        for (e<?> eVar : this.f7043a.keySet()) {
            for (o oVar : eVar.a()) {
                if (oVar.c() && !this.f7044b.containsKey(oVar.a())) {
                    throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", eVar, oVar.a()));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Set a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(((r) it.next()).get());
        }
        return Collections.unmodifiableSet(hashSet);
    }

    public void a(boolean z) {
        for (Map.Entry<e<?>, r<?>> entry : this.f7043a.entrySet()) {
            e<?> key = entry.getKey();
            r<?> value = entry.getValue();
            if (key.e() || (key.f() && z)) {
                value.get();
            }
        }
        this.f7046d.a();
    }

    @Override // com.google.firebase.components.f
    public <T> a<T> b(Class<T> cls) {
        a0.a(cls, "Null interface requested.");
        return this.f7044b.get(cls);
    }
}
