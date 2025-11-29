package com.google.firebase.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
class n {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final e<?> f7047a;

        /* renamed from: b  reason: collision with root package name */
        private final Set<b> f7048b = new HashSet();

        /* renamed from: c  reason: collision with root package name */
        private final Set<b> f7049c = new HashSet();

        b(e<?> eVar) {
            this.f7047a = eVar;
        }

        void a(b bVar) {
            this.f7048b.add(bVar);
        }

        void b(b bVar) {
            this.f7049c.add(bVar);
        }

        void c(b bVar) {
            this.f7049c.remove(bVar);
        }

        boolean d() {
            return this.f7049c.isEmpty();
        }

        e<?> a() {
            return this.f7047a;
        }

        Set<b> b() {
            return this.f7048b;
        }

        boolean c() {
            return this.f7048b.isEmpty();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final Class<?> f7050a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f7051b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f7050a.equals(this.f7050a) && cVar.f7051b == this.f7051b;
        }

        public int hashCode() {
            return ((this.f7050a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f7051b).hashCode();
        }

        private c(Class<?> cls, boolean z) {
            this.f7050a = cls;
            this.f7051b = z;
        }
    }

    n() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(List<e<?>> list) {
        Set<b> b2 = b(list);
        Set<b> a2 = a(b2);
        int i = 0;
        while (!a2.isEmpty()) {
            b next = a2.iterator().next();
            a2.remove(next);
            i++;
            for (b bVar : next.b()) {
                bVar.c(next);
                if (bVar.d()) {
                    a2.add(bVar);
                }
            }
        }
        if (i != list.size()) {
            ArrayList arrayList = new ArrayList();
            for (b bVar2 : b2) {
                if (!bVar2.d() && !bVar2.c()) {
                    arrayList.add(bVar2.a());
                }
            }
            throw new DependencyCycleException(arrayList);
        }
    }

    private static Set<b> b(List<e<?>> list) {
        Set<b> set;
        HashMap hashMap = new HashMap(list.size());
        for (e<?> eVar : list) {
            b bVar = new b(eVar);
            for (Class<? super Object> cls : eVar.c()) {
                c cVar = new c(cls, !eVar.h());
                if (!hashMap.containsKey(cVar)) {
                    hashMap.put(cVar, new HashSet());
                }
                Set set2 = (Set) hashMap.get(cVar);
                if (set2.isEmpty() || cVar.f7051b) {
                    set2.add(bVar);
                } else {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                }
            }
        }
        for (Set<b> set3 : hashMap.values()) {
            for (b bVar2 : set3) {
                for (o oVar : bVar2.a().a()) {
                    if (oVar.b() && (set = (Set) hashMap.get(new c(oVar.a(), oVar.d()))) != null) {
                        for (b bVar3 : set) {
                            bVar2.a(bVar3);
                            bVar3.b(bVar2);
                        }
                    }
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (Set set4 : hashMap.values()) {
            hashSet.addAll(set4);
        }
        return hashSet;
    }

    private static Set<b> a(Set<b> set) {
        HashSet hashSet = new HashSet();
        for (b bVar : set) {
            if (bVar.d()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }
}
