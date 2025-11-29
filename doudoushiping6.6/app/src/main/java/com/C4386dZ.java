package com;

import arm.f;
import java.util.Iterator;
import java.util.Map;

/* compiled from: ۖۖۖۖۖۢۖۖۖۖۖۖۖۢۢۢۖۖۢۖۖۢۢۖۖۖۢۖۢۢ */
/* renamed from: com.dZ */
/* loaded from: classes6.dex */
public class C4386dZ implements Iterator<Map.Entry<K, V>>, f.f<K, V> {

    /* renamed from: a */
    public f.c<K, V> f12852a;

    /* renamed from: b */
    public boolean f12853b = true;

    /* renamed from: c */
    public final /* synthetic */ C4538ds f12854c;

    public C4386dZ(C4538ds dsVar) {
        this.f12854c = dsVar;
    }

    /* renamed from: a */
    public void m55963a(f.c<K, V> cVar) {
        f.c<K, V> cVar2 = this.f12852a;
        if (cVar == cVar2) {
            f.c<K, V> cVar3 = cVar2.f12851d;
            this.f12852a = cVar3;
            this.f12853b = cVar3 == 0;
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f12853b) {
            return this.f12854c.f13209a != 0;
        }
        f.c<K, V> cVar = this.f12852a;
        return (cVar == 0 || cVar.f12850c == 0) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Iterator
    public Object next() {
        f.c<K, V> cVar;
        if (this.f12853b) {
            this.f12853b = false;
            cVar = this.f12854c.f13209a;
        } else {
            f.c<K, V> cVar2 = this.f12852a;
            cVar = cVar2 != 0 ? cVar2.f12850c : 0;
        }
        this.f12852a = cVar;
        return cVar;
    }
}
