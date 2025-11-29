package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkc implements Iterator<Map.Entry<K, V>> {

    /* renamed from: a */
    public int f20763a;

    /* renamed from: b */
    public Iterator<Map.Entry<K, V>> f20764b;

    /* renamed from: c */
    public final /* synthetic */ zzka f20765c;

    public zzkc(zzka zzkaVar) {
        List list;
        this.f20765c = zzkaVar;
        list = this.f20765c.f20756b;
        this.f20763a = list.size();
    }

    /* renamed from: b */
    public final Iterator<Map.Entry<K, V>> m23272b() {
        Map map;
        if (this.f20764b == null) {
            map = this.f20765c.f20760f;
            this.f20764b = map.entrySet().iterator();
        }
        return this.f20764b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        int i = this.f20763a;
        if (i > 0) {
            list = this.f20765c.f20756b;
            if (i <= list.size()) {
                return true;
            }
        }
        return m23272b().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        List list;
        if (m23272b().hasNext()) {
            return (Map.Entry) m23272b().next();
        }
        list = this.f20765c.f20756b;
        int i = this.f20763a - 1;
        this.f20763a = i;
        return (Map.Entry) list.get(i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public /* synthetic */ zzkc(zzka zzkaVar, zzjz zzjzVar) {
        this(zzkaVar);
    }
}
