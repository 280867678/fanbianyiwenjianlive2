package p063c.p118i.p119a.p120a.p165p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: c.i.a.a.p2.m */
/* loaded from: classes.dex */
public final class C2466m<E> implements Iterable<E> {

    /* renamed from: a */
    private final Object f10457a = new Object();

    /* renamed from: b */
    private final Map<E, Integer> f10458b = new HashMap();

    /* renamed from: c */
    private Set<E> f10459c = Collections.emptySet();

    /* renamed from: d */
    private List<E> f10460d = Collections.emptyList();

    /* renamed from: a */
    public Set<E> m17491a() {
        Set<E> set;
        synchronized (this.f10457a) {
            set = this.f10459c;
        }
        return set;
    }

    /* renamed from: b */
    public void m17490b(E e) {
        synchronized (this.f10457a) {
            ArrayList arrayList = new ArrayList(this.f10460d);
            arrayList.add(e);
            this.f10460d = Collections.unmodifiableList(arrayList);
            Integer num = this.f10458b.get(e);
            if (num == null) {
                HashSet hashSet = new HashSet(this.f10459c);
                hashSet.add(e);
                this.f10459c = Collections.unmodifiableSet(hashSet);
            }
            Map<E, Integer> map = this.f10458b;
            int i = 1;
            if (num != null) {
                i = 1 + num.intValue();
            }
            map.put(e, Integer.valueOf(i));
        }
    }

    /* renamed from: c */
    public void m17489c(E e) {
        synchronized (this.f10457a) {
            Integer num = this.f10458b.get(e);
            if (num == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f10460d);
            arrayList.remove(e);
            this.f10460d = Collections.unmodifiableList(arrayList);
            if (num.intValue() == 1) {
                this.f10458b.remove(e);
                HashSet hashSet = new HashSet(this.f10459c);
                hashSet.remove(e);
                this.f10459c = Collections.unmodifiableSet(hashSet);
            } else {
                this.f10458b.put(e, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f10457a) {
            it = this.f10460d.iterator();
        }
        return it;
    }
}
