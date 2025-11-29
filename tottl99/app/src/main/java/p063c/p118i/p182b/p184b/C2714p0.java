package p063c.p118i.p182b.p184b;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2627g;

/* renamed from: c.i.b.b.p0 */
/* loaded from: classes.dex */
public final class C2714p0 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.b.b.p0$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2715a<E> extends AbstractSet<E> {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return C2714p0.m13321f(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return super.retainAll((Collection) C2627g.m13062i(collection));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m13316a(Set<?> set, @NullableDecl Object obj) {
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
    public static int m13317b(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    /* renamed from: c */
    public static <E> HashSet<E> m13318c() {
        return new HashSet<>();
    }

    /* renamed from: d */
    public static <E> HashSet<E> m13319d(int i) {
        return new HashSet<>(C2637a0.m13087a(i));
    }

    /* renamed from: e */
    public static <E> Set<E> m13320e() {
        return Collections.newSetFromMap(C2637a0.m13091e());
    }

    /* renamed from: f */
    static boolean m13321f(Set<?> set, Collection<?> collection) {
        C2627g.m13062i(collection);
        if (collection instanceof AbstractC2678f0) {
            collection = ((AbstractC2678f0) collection).mo9624a();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? m13322g(set, collection.iterator()) : C2734w.m13417i(set.iterator(), collection);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public static boolean m13322g(Set<?> set, Iterator<?> it) {
        boolean z = false;
        while (it.hasNext()) {
            z |= set.remove(it.next());
        }
        return z;
    }
}
