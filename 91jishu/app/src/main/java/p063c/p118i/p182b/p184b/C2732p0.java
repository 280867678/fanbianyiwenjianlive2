package p063c.p118i.p182b.p184b;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2645g;

/* renamed from: c.i.b.b.p0 */
/* loaded from: classes.dex */
public final class C2732p0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.b.p0$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2733a<E> extends AbstractSet<E> {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return C2732p0.m16208f(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return super.retainAll((Collection) C2645g.m16386i(collection));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m16213a(Set<?> set, @NullableDecl Object obj) {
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
    public static int m16212b(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    /* renamed from: c */
    public static <E> HashSet<E> m16211c() {
        return new HashSet<>();
    }

    /* renamed from: d */
    public static <E> HashSet<E> m16210d(int i) {
        return new HashSet<>(C2655a0.m16365a(i));
    }

    /* renamed from: e */
    public static <E> Set<E> m16209e() {
        return Collections.newSetFromMap(C2655a0.m16361e());
    }

    /* renamed from: f */
    static boolean m16208f(Set<?> set, Collection<?> collection) {
        C2645g.m16386i(collection);
        if (collection instanceof AbstractC2696f0) {
            collection = ((AbstractC2696f0) collection).m16291a();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? m16207g(set, collection.iterator()) : C2752w.m16123i(set.iterator(), collection);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static boolean m16207g(Set<?> set, Iterator<?> it) {
        boolean z = false;
        while (it.hasNext()) {
            z |= set.remove(it.next());
        }
        return z;
    }
}
