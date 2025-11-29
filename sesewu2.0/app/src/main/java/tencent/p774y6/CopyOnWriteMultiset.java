package tencent.p774y6;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: tencent.y6.m */
/* loaded from: classes.dex */
public final class CopyOnWriteMultiset<E> implements Iterable<E> {

    /* renamed from: a */
    public final Object f26341a = new Object();

    /* renamed from: b */
    public final Map<E, Integer> f26342b = new HashMap();

    /* renamed from: c */
    public Set<E> f26343c = Collections.emptySet();

    /* renamed from: d */
    public List<E> f26344d = Collections.emptyList();

    /* renamed from: f */
    public int m653f(E e) {
        int intValue;
        synchronized (this.f26341a) {
            intValue = this.f26342b.containsKey(e) ? this.f26342b.get(e).intValue() : 0;
        }
        return intValue;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Iterator<E> it;
        synchronized (this.f26341a) {
            it = this.f26344d.iterator();
        }
        return it;
    }
}
