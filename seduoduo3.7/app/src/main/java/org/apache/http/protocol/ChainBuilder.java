package org.apache.http.protocol;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes3.dex */
public final class ChainBuilder<E> {

    /* renamed from: a */
    public final LinkedList<E> f44170a = new LinkedList<>();

    /* renamed from: b */
    public final Map<Class<?>, E> f44171b = new HashMap();

    /* renamed from: a */
    public ChainBuilder<E> m527a(E e) {
        if (e == null) {
            return this;
        }
        m524c(e);
        this.f44170a.addFirst(e);
        return this;
    }

    /* renamed from: b */
    public ChainBuilder<E> m525b(E e) {
        if (e == null) {
            return this;
        }
        m524c(e);
        this.f44170a.addLast(e);
        return this;
    }

    /* renamed from: c */
    public final void m524c(E e) {
        E remove = this.f44171b.remove(e.getClass());
        if (remove != null) {
            this.f44170a.remove(remove);
        }
        this.f44171b.put(e.getClass(), e);
    }

    /* renamed from: a */
    public ChainBuilder<E> m526a(E... eArr) {
        if (eArr == null) {
            return this;
        }
        for (E e : eArr) {
            m525b(e);
        }
        return this;
    }

    /* renamed from: a */
    public LinkedList<E> m528a() {
        return new LinkedList<>(this.f44170a);
    }
}
