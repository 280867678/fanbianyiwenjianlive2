package p063c.p120j.p121a.p122a.p167p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: c.j.a.a.p2.m */
/* loaded from: classes.dex */
public final class C2490m<E> implements Iterable<E> {

    /* renamed from: a */
    private final Object f10485a = new Object();

    /* renamed from: b */
    private final Map<E, Integer> f10486b = new HashMap();

    /* renamed from: c */
    private Set<E> f10487c = Collections.emptySet();

    /* renamed from: d */
    private List<E> f10488d = Collections.emptyList();

    /* renamed from: a */
    public Set<E> m18498a() {
        Set<E> set;
        synchronized (this.f10485a) {
            set = this.f10487c;
        }
        return set;
    }

    /* renamed from: b */
    public void m18497b(E e) {
        synchronized (this.f10485a) {
            ArrayList arrayList = new ArrayList(this.f10488d);
            arrayList.add(e);
            this.f10488d = Collections.unmodifiableList(arrayList);
            Integer num = this.f10486b.get(e);
            if (num == null) {
                HashSet hashSet = new HashSet(this.f10487c);
                hashSet.add(e);
                this.f10487c = Collections.unmodifiableSet(hashSet);
            }
            Map<E, Integer> map = this.f10486b;
            int i = 1;
            if (num != null) {
                i = 1 + num.intValue();
            }
            map.put(e, Integer.valueOf(i));
        }
    }

    /* renamed from: c */
    public void m18496c(E e) {
        synchronized (this.f10485a) {
            Integer num = this.f10486b.get(e);
            if (num == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f10488d);
            arrayList.remove(e);
            this.f10488d = Collections.unmodifiableList(arrayList);
            if (num.intValue() == 1) {
                this.f10486b.remove(e);
                HashSet hashSet = new HashSet(this.f10487c);
                hashSet.remove(e);
                this.f10487c = Collections.unmodifiableSet(hashSet);
            } else {
                this.f10486b.put(e, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f10485a) {
            it = this.f10488d.iterator();
        }
        return it;
    }
}
