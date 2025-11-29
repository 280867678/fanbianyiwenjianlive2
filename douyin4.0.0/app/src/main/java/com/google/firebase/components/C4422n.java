package com.google.firebase.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* renamed from: com.google.firebase.components.n */
/* loaded from: classes2.dex */
class C4422n {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* renamed from: com.google.firebase.components.n$b */
    /* loaded from: classes2.dex */
    public static class C4425b {

        /* renamed from: a */
        private final Class<?> f25059a;

        /* renamed from: b */
        private final boolean f25060b;

        private C4425b(Class<?> cls, boolean z) {
            this.f25059a = cls;
            this.f25060b = z;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C4425b)) {
                return false;
            }
            C4425b bVar = (C4425b) obj;
            return bVar.f25059a.equals(this.f25059a) && bVar.f25060b == this.f25060b;
        }

        public int hashCode() {
            return ((this.f25059a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f25060b).hashCode();
        }
    }

    C4422n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: com.google.firebase:firebase-common@@19.0.0 */
    /* renamed from: com.google.firebase.components.n$a */
    /* loaded from: classes2.dex */
    public static class C4424a {

        /* renamed from: a */
        private final C4405b<?> f25056a;

        /* renamed from: b */
        private final Set<C4424a> f25057b = new HashSet();

        /* renamed from: c */
        private final Set<C4424a> f25058c = new HashSet();

        C4424a(C4405b<?> bVar) {
            this.f25056a = bVar;
        }

        /* renamed from: a */
        void m16728a(C4424a aVar) {
            this.f25057b.add(aVar);
        }

        /* renamed from: b */
        void m16726b(C4424a aVar) {
            this.f25058c.add(aVar);
        }

        /* renamed from: a */
        Set<C4424a> m16729a() {
            return this.f25057b;
        }

        /* renamed from: c */
        void m16724c(C4424a aVar) {
            this.f25058c.remove(aVar);
        }

        /* renamed from: b */
        C4405b<?> m16727b() {
            return this.f25056a;
        }

        /* renamed from: c */
        boolean m16725c() {
            return this.f25058c.isEmpty();
        }

        /* renamed from: d */
        boolean m16723d() {
            return this.f25057b.isEmpty();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m16732a(List<C4405b<?>> list) {
        Set<C4424a> b = m16730b(list);
        Set<C4424a> a = m16731a(b);
        int i = 0;
        while (!a.isEmpty()) {
            C4424a next = a.iterator().next();
            a.remove(next);
            i++;
            for (C4424a aVar : next.m16729a()) {
                aVar.m16724c(next);
                if (aVar.m16725c()) {
                    a.add(aVar);
                }
            }
        }
        if (i != list.size()) {
            ArrayList arrayList = new ArrayList();
            for (C4424a aVar2 : b) {
                if (!aVar2.m16725c() && !aVar2.m16723d()) {
                    arrayList.add(aVar2.m16727b());
                }
            }
            throw new DependencyCycleException(arrayList);
        }
    }

    /* renamed from: b */
    private static Set<C4424a> m16730b(List<C4405b<?>> list) {
        Set<C4424a> set;
        HashMap hashMap = new HashMap(list.size());
        for (C4405b<?> bVar : list) {
            C4424a aVar = new C4424a(bVar);
            for (Class<? super Object> cls : bVar.m16777a()) {
                C4425b bVar2 = new C4425b(cls, !bVar.m16761h());
                if (!hashMap.containsKey(bVar2)) {
                    hashMap.put(bVar2, new HashSet());
                }
                Set set2 = (Set) hashMap.get(bVar2);
                if (set2.isEmpty() || bVar2.f25060b) {
                    set2.add(aVar);
                } else {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                }
            }
        }
        for (Set<C4424a> set3 : hashMap.values()) {
            for (C4424a aVar2 : set3) {
                for (C4426o oVar : aVar2.m16727b().m16770b()) {
                    if (oVar.m16715d() && (set = (Set) hashMap.get(new C4425b(oVar.m16721a(), oVar.m16717c()))) != null) {
                        for (C4424a aVar3 : set) {
                            aVar2.m16728a(aVar3);
                            aVar3.m16726b(aVar2);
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
    private static Set<C4424a> m16731a(Set<C4424a> set) {
        HashSet hashSet = new HashSet();
        for (C4424a aVar : set) {
            if (aVar.m16725c()) {
                hashSet.add(aVar);
            }
        }
        return hashSet;
    }
}
