package com;

import arm.f;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ۢۖۖۢۖۢۖۢۖۖۖۢۖۖۢۢۖۖۢۖۖۢۖۖۖۢۢۖۖۖ */
/* renamed from: com.dV */
/* loaded from: classes6.dex */
public abstract class AbstractC4382dV<K, V> implements Iterator<Map.Entry<K, V>>, f.f<K, V> {

    /* renamed from: a */
    public f.c<K, V> f12846a;

    /* renamed from: b */
    public f.c<K, V> f12847b;

    public AbstractC4382dV(f.c<K, V> cVar, f.c<K, V> cVar2) {
        this.f12846a = cVar2;
        this.f12847b = cVar;
    }

    /* renamed from: a */
    public void m55970a(f.c<K, V> cVar) {
        f.c<K, V> cVar2 = null;
        if (this.f12846a == cVar && cVar == this.f12847b) {
            this.f12847b = null;
            this.f12846a = null;
        }
        f.c<K, V> cVar3 = this.f12846a;
        if (cVar3 == cVar) {
            this.f12846a = m55969b(cVar3);
        }
        f.c<K, V> cVar4 = this.f12847b;
        if (cVar4 == cVar) {
            f.c<K, V> cVar5 = this.f12846a;
            if (!(cVar4 == cVar5 || cVar5 == null)) {
                cVar2 = m55968c(cVar4);
            }
            this.f12847b = cVar2;
        }
    }

    /* renamed from: b */
    public abstract f.c<K, V> m55969b(f.c<K, V> cVar);

    /* renamed from: c */
    public abstract f.c<K, V> m55968c(f.c<K, V> cVar);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f12847b != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        f.c<K, V> cVar = this.f12847b;
        f.c<K, V> cVar2 = this.f12846a;
        this.f12847b = (cVar == cVar2 || cVar2 == null) ? null : m55968c(cVar);
        return cVar;
    }
}
