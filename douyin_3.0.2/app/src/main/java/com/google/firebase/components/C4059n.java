package com.google.firebase.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.n */
/* loaded from: classes.dex */
class C4059n {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* renamed from: com.google.firebase.components.n$b */
    /* loaded from: classes.dex */
    public static class C4062b {

        /* renamed from: a */
        private final Class<?> f23033a;

        /* renamed from: b */
        private final boolean f23034b;

        private C4062b(Class<?> cls, boolean z) {
            this.f23033a = cls;
            this.f23034b = z;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C4062b)) {
                return false;
            }
            C4062b bVar = (C4062b) obj;
            return bVar.f23033a.equals(this.f23033a) && bVar.f23034b == this.f23034b;
        }

        public int hashCode() {
            return ((this.f23033a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f23034b).hashCode();
        }
    }

    C4059n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* renamed from: com.google.firebase.components.n$a */
    /* loaded from: classes.dex */
    public static class C4061a {

        /* renamed from: a */
        private final C4042b<?> f23030a;

        /* renamed from: b */
        private final Set<C4061a> f23031b = new HashSet();

        /* renamed from: c */
        private final Set<C4061a> f23032c = new HashSet();

        C4061a(C4042b<?> bVar) {
            this.f23030a = bVar;
        }

        /* renamed from: a */
        void m14143a(C4061a aVar) {
            this.f23031b.add(aVar);
        }

        /* renamed from: b */
        void m14141b(C4061a aVar) {
            this.f23032c.add(aVar);
        }

        /* renamed from: a */
        Set<C4061a> m14144a() {
            return this.f23031b;
        }

        /* renamed from: c */
        void m14139c(C4061a aVar) {
            this.f23032c.remove(aVar);
        }

        /* renamed from: b */
        C4042b<?> m14142b() {
            return this.f23030a;
        }

        /* renamed from: c */
        boolean m14140c() {
            return this.f23032c.isEmpty();
        }

        /* renamed from: d */
        boolean m14138d() {
            return this.f23031b.isEmpty();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14147a(List<C4042b<?>> list) {
        Set<C4061a> b = m14145b(list);
        Set<C4061a> a = m14146a(b);
        int i = 0;
        while (!a.isEmpty()) {
            C4061a next = a.iterator().next();
            a.remove(next);
            i++;
            for (C4061a aVar : next.m14144a()) {
                aVar.m14139c(next);
                if (aVar.m14140c()) {
                    a.add(aVar);
                }
            }
        }
        if (i != list.size()) {
            ArrayList arrayList = new ArrayList();
            for (C4061a aVar2 : b) {
                if (!aVar2.m14140c() && !aVar2.m14138d()) {
                    arrayList.add(aVar2.m14142b());
                }
            }
            throw new DependencyCycleException(arrayList);
        }
    }

    /* renamed from: b */
    private static Set<C4061a> m14145b(List<C4042b<?>> list) {
        Set<C4061a> set;
        HashMap hashMap = new HashMap(list.size());
        for (C4042b<?> bVar : list) {
            C4061a aVar = new C4061a(bVar);
            for (Class<? super Object> cls : bVar.m14192a()) {
                C4062b bVar2 = new C4062b(cls, !bVar.m14176h());
                if (!hashMap.containsKey(bVar2)) {
                    hashMap.put(bVar2, new HashSet());
                }
                Set set2 = (Set) hashMap.get(bVar2);
                if (set2.isEmpty() || bVar2.f23034b) {
                    set2.add(aVar);
                } else {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                }
            }
        }
        for (Set<C4061a> set3 : hashMap.values()) {
            for (C4061a aVar2 : set3) {
                for (C4063o oVar : aVar2.m14142b().m14185b()) {
                    if (oVar.m14130d() && (set = (Set) hashMap.get(new C4062b(oVar.m14136a(), oVar.m14132c()))) != null) {
                        for (C4061a aVar3 : set) {
                            aVar2.m14143a(aVar3);
                            aVar3.m14141b(aVar2);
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

    /* renamed from: a */
    private static Set<C4061a> m14146a(Set<C4061a> set) {
        HashSet hashSet = new HashSet();
        for (C4061a aVar : set) {
            if (aVar.m14140c()) {
                hashSet.add(aVar);
            }
        }
        return hashSet;
    }
}
