package p063c.p120j.p184b.p186b;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p185a.C2669g;

/* renamed from: c.j.b.b.p0 */
/* loaded from: classes.dex */
public final class C2756p0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.j.b.b.p0$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2757a<E> extends AbstractSet<E> {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return C2756p0.m17215f(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return super.retainAll((Collection) C2669g.m17393i(collection));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m17220a(Set<?> set, @NullableDecl Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m17219b(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    /* renamed from: c */
    public static <E> HashSet<E> m17218c() {
        return new HashSet<>();
    }

    /* renamed from: d */
    public static <E> HashSet<E> m17217d(int i) {
        return new HashSet<>(C2679a0.m17372a(i));
    }

    /* renamed from: e */
    public static <E> Set<E> m17216e() {
        return Collections.newSetFromMap(C2679a0.m17368e());
    }

    /* renamed from: f */
    static boolean m17215f(Set<?> set, Collection<?> collection) {
        C2669g.m17393i(collection);
        if (collection instanceof AbstractC2720f0) {
            collection = ((AbstractC2720f0) collection).m17298a();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? m17214g(set, collection.iterator()) : C2776w.m17130i(set.iterator(), collection);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static boolean m17214g(Set<?> set, Iterator<?> it) {
        boolean z = false;
        while (it.hasNext()) {
            z |= set.remove(it.next());
        }
        return z;
    }
}
