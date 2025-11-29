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
public final class C2448m<E> implements Iterable<E> {

    /* renamed from: a */
    private final Object f10451a = new Object();

    /* renamed from: b */
    private final Map<E, Integer> f10452b = new HashMap();

    /* renamed from: c */
    private Set<E> f10453c = Collections.emptySet();

    /* renamed from: d */
    private List<E> f10454d = Collections.emptyList();

    /* renamed from: a */
    public Set<E> mo8951a() {
        Set<E> set;
        synchronized (this.f10451a) {
            set = this.f10453c;
        }
        return set;
    }

    /* renamed from: b */
    public void mo8952b(E e) {
        synchronized (this.f10451a) {
            ArrayList arrayList = new ArrayList(this.f10454d);
            arrayList.add(e);
            this.f10454d = Collections.unmodifiableList(arrayList);
            Integer num = this.f10452b.get(e);
            if (num == null) {
                HashSet hashSet = new HashSet(this.f10453c);
                hashSet.add(e);
                this.f10453c = Collections.unmodifiableSet(hashSet);
            }
            Map<E, Integer> map = this.f10452b;
            int i = 1;
            if (num != null) {
                i = 1 + num.intValue();
            }
            map.put(e, Integer.valueOf(i));
        }
    }

    /* renamed from: c */
    public void mo8953c(E e) {
        synchronized (this.f10451a) {
            Integer num = this.f10452b.get(e);
            if (num == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.f10454d);
            arrayList.remove(e);
            this.f10454d = Collections.unmodifiableList(arrayList);
            if (num.intValue() == 1) {
                this.f10452b.remove(e);
                HashSet hashSet = new HashSet(this.f10453c);
                hashSet.remove(e);
                this.f10453c = Collections.unmodifiableSet(hashSet);
            } else {
                this.f10452b.put(e, Integer.valueOf(num.intValue() - 1));
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f10451a) {
            it = this.f10454d.iterator();
        }
        return it;
    }
}
