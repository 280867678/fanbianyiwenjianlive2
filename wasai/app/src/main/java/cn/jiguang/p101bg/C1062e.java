package cn.jiguang.p101bg;

import android.content.Context;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.security.SecureRandom;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;

/* renamed from: cn.jiguang.bg.e */
/* loaded from: classes.dex */
public class C1062e {

    /* renamed from: a */
    private static final Comparator<C1061d> f5668a = new Comparator<C1061d>() { // from class: cn.jiguang.bg.e.1
        /* renamed from: a */
        public int compare(C1061d dVar, C1061d dVar2) {
            if (dVar.equals(dVar2)) {
                return 0;
            }
            if (dVar.f5664b > dVar2.f5664b) {
                return -1;
            }
            if (dVar.f5664b < dVar2.f5664b) {
                return 1;
            }
            if (dVar.f5667e > dVar2.f5667e) {
                return -1;
            }
            if (dVar.f5667e < dVar2.f5667e) {
                return 1;
            }
            if (!(dVar.f5666d == 0 || dVar2.f5666d == 0)) {
                if (dVar.f5666d < dVar2.f5666d) {
                    return -1;
                }
                if (dVar.f5666d > dVar2.f5666d) {
                    return 1;
                }
            }
            if (!(dVar.f5665c == 0 || dVar2.f5665c == 0)) {
                if (dVar.f5665c > dVar2.f5665c + 180000) {
                    return -1;
                }
                if (dVar.f5665c < dVar2.f5665c - 180000) {
                    return 1;
                }
            }
            return 0;
        }
    };

    /* renamed from: a */
    public static LinkedHashSet<C1065g> m20204a(Context context, LinkedHashSet<C1065g> linkedHashSet, long j) {
        if ((linkedHashSet != null ? linkedHashSet.size() : 0) == 0) {
            return new LinkedHashSet<>();
        }
        LinkedList linkedList = new LinkedList();
        Iterator<C1065g> it2 = linkedHashSet.iterator();
        boolean z = true;
        while (it2.hasNext()) {
            C1065g next = it2.next();
            if (next.m20195a()) {
                C1192a<String> f = C1192a.m19350f(next.toString());
                C1061d a = C1061d.m20206a((String) C1193b.m19325a(context, f));
                if (a == null) {
                    a = new C1061d(next);
                }
                if (z) {
                    a.f5667e = 1;
                    z = false;
                }
                if (j > 0) {
                    a.f5665c = j;
                    C1193b.m19321a(context, f.m19365a((C1192a<String>) a.m20207a()));
                }
                linkedList.add(a);
            }
        }
        LinkedList a2 = m20203a(linkedList, f5668a);
        LinkedHashSet<C1065g> linkedHashSet2 = new LinkedHashSet<>();
        Iterator it3 = a2.iterator();
        while (it3.hasNext()) {
            Iterator it4 = ((LinkedList) it3.next()).iterator();
            while (it4.hasNext()) {
                linkedHashSet2.add(((C1061d) it4.next()).f5663a);
            }
        }
        return linkedHashSet2;
    }

    /* renamed from: a */
    private static <T> LinkedList<LinkedList<T>> m20203a(Collection<T> collection, Comparator<T> comparator) {
        boolean z;
        int size = collection != null ? collection.size() : 0;
        if (size == 0) {
            return new LinkedList<>();
        }
        LinkedList<LinkedList<T>> linkedList = new LinkedList<>();
        if (size == 1) {
            linkedList.add(new LinkedList<>(collection));
            return linkedList;
        }
        SecureRandom secureRandom = new SecureRandom();
        for (T t : collection) {
            for (int i = 0; i < linkedList.size(); i++) {
                LinkedList<T> linkedList2 = linkedList.get(i);
                int compare = comparator.compare(t, linkedList2.getFirst());
                if (compare == 0) {
                    linkedList2.add(secureRandom.nextInt(linkedList2.size() + 1), t);
                } else if (compare < 0) {
                    LinkedList<T> linkedList3 = new LinkedList<>();
                    linkedList3.add(t);
                    linkedList.add(i, linkedList3);
                }
                z = true;
            }
            z = false;
            if (!z) {
                LinkedList<T> linkedList4 = new LinkedList<>();
                linkedList4.add(t);
                linkedList.add(linkedList4);
            }
        }
        return linkedList;
    }

    /* renamed from: a */
    public static void m20205a(Context context, C1065g gVar, int i, long j) {
        if (gVar != null) {
            C1192a<String> f = C1192a.m19350f(gVar.toString());
            C1061d a = C1061d.m20206a((String) C1193b.m19325a(context, f));
            if (a == null) {
                a = new C1061d(gVar);
            }
            a.f5666d = j;
            a.f5664b = i;
            C1193b.m19321a(context, f.m19365a((C1192a<String>) a.m20207a()));
        }
    }
}
