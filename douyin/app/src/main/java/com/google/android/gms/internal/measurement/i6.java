package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class i6 implements Iterator<Map.Entry<K, V>> {
    private int o0;
    private Iterator<Map.Entry<K, V>> p0;
    private final /* synthetic */ g6 q0;

    private i6(g6 g6Var) {
        List list;
        this.q0 = g6Var;
        list = this.q0.p0;
        this.o0 = list.size();
    }

    private final Iterator<Map.Entry<K, V>> zza() {
        Map map;
        if (this.p0 == null) {
            map = this.q0.t0;
            this.p0 = map.entrySet().iterator();
        }
        return this.p0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        int i = this.o0;
        if (i > 0) {
            list = this.q0.p0;
            if (i <= list.size()) {
                return true;
            }
        }
        return zza().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        List list;
        if (zza().hasNext()) {
            return (Map.Entry) zza().next();
        }
        list = this.q0.p0;
        int i = this.o0 - 1;
        this.o0 = i;
        return (Map.Entry) list.get(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ i6(g6 g6Var, f6 f6Var) {
        this(g6Var);
    }
}
