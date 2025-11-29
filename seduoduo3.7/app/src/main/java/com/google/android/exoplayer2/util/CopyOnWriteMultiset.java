package com.google.android.exoplayer2.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class CopyOnWriteMultiset<E> implements Iterable<E> {

    /* renamed from: a */
    public final Object f19445a = new Object();

    /* renamed from: b */
    public final Map<E, Integer> f19446b = new HashMap();

    /* renamed from: c */
    public Set<E> f19447c = Collections.emptySet();

    /* renamed from: d */
    public List<E> f19448d = Collections.emptyList();

    /* renamed from: a */
    public int m25684a(E e) {
        int intValue;
        synchronized (this.f19445a) {
            intValue = this.f19446b.containsKey(e) ? this.f19446b.get(e).intValue() : 0;
        }
        return intValue;
    }

    public void add(E e) {
        synchronized (this.f19445a) {
            ArrayList arrayList = new ArrayList(this.f19448d);
            arrayList.add(e);
            this.f19448d = Collections.unmodifiableList(arrayList);
            Integer num = this.f19446b.get(e);
            if (num == null) {
                HashSet hashSet = new HashSet(this.f19447c);
                hashSet.add(e);
                this.f19447c = Collections.unmodifiableSet(hashSet);
            }
            Map<E, Integer> map = this.f19446b;
            int i = 1;
            if (num != null) {
                i = 1 + num.intValue();
            }
            map.put(e, Integer.valueOf(i));
        }
    }

    /* renamed from: f */
    public Set<E> m25683f() {
        Set<E> set;
        synchronized (this.f19445a) {
            set = this.f19447c;
        }
        return set;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f19445a) {
            it = this.f19448d.iterator();
        }
        return it;
    }

    public void remove(E e) {
        synchronized (this.f19445a) {
            Integer num = this.f19446b.get(e);
            if (num != null) {
                ArrayList arrayList = new ArrayList(this.f19448d);
                arrayList.remove(e);
                this.f19448d = Collections.unmodifiableList(arrayList);
                if (num.intValue() == 1) {
                    this.f19446b.remove(e);
                    HashSet hashSet = new HashSet(this.f19447c);
                    hashSet.remove(e);
                    this.f19447c = Collections.unmodifiableSet(hashSet);
                } else {
                    this.f19446b.put(e, Integer.valueOf(num.intValue() - 1));
                }
            }
        }
    }
}
