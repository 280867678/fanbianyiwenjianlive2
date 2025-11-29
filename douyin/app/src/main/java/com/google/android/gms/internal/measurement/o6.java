package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class o6 implements Iterator<Map.Entry<K, V>> {
    private int o0;
    private boolean p0;
    private Iterator<Map.Entry<K, V>> q0;
    private final /* synthetic */ g6 r0;

    private o6(g6 g6Var) {
        this.r0 = g6Var;
        this.o0 = -1;
    }

    private final Iterator<Map.Entry<K, V>> zza() {
        Map map;
        if (this.q0 == null) {
            map = this.r0.q0;
            this.q0 = map.entrySet().iterator();
        }
        return this.q0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        Map map;
        int i = this.o0 + 1;
        list = this.r0.p0;
        if (i >= list.size()) {
            map = this.r0.q0;
            if (map.isEmpty() || !zza().hasNext()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        List list;
        List list2;
        this.p0 = true;
        int i = this.o0 + 1;
        this.o0 = i;
        list = this.r0.p0;
        if (i >= list.size()) {
            return (Map.Entry) zza().next();
        }
        list2 = this.r0.p0;
        return (Map.Entry) list2.get(this.o0);
    }

    @Override // java.util.Iterator
    public final void remove() {
        List list;
        if (this.p0) {
            this.p0 = false;
            this.r0.f();
            int i = this.o0;
            list = this.r0.p0;
            if (i < list.size()) {
                g6 g6Var = this.r0;
                int i2 = this.o0;
                this.o0 = i2 - 1;
                g6Var.c(i2);
                return;
            }
            zza().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ o6(g6 g6Var, f6 f6Var) {
        this(g6Var);
    }
}
