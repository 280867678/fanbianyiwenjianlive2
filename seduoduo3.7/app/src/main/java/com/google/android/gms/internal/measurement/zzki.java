package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzki implements Iterator<Map.Entry<K, V>> {

    /* renamed from: a */
    public int f20772a;

    /* renamed from: b */
    public boolean f20773b;

    /* renamed from: c */
    public Iterator<Map.Entry<K, V>> f20774c;

    /* renamed from: d */
    public final /* synthetic */ zzka f20775d;

    public zzki(zzka zzkaVar) {
        this.f20775d = zzkaVar;
        this.f20772a = -1;
    }

    /* renamed from: b */
    public final Iterator<Map.Entry<K, V>> m23268b() {
        Map map;
        if (this.f20774c == null) {
            map = this.f20775d.f20757c;
            this.f20774c = map.entrySet().iterator();
        }
        return this.f20774c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        Map map;
        int i = this.f20772a + 1;
        list = this.f20775d.f20756b;
        if (i >= list.size()) {
            map = this.f20775d.f20757c;
            if (map.isEmpty() || !m23268b().hasNext()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        List list;
        List list2;
        this.f20773b = true;
        int i = this.f20772a + 1;
        this.f20772a = i;
        list = this.f20775d.f20756b;
        if (i >= list.size()) {
            return (Map.Entry) m23268b().next();
        }
        list2 = this.f20775d.f20756b;
        return (Map.Entry) list2.get(this.f20772a);
    }

    @Override // java.util.Iterator
    public final void remove() {
        List list;
        if (this.f20773b) {
            this.f20773b = false;
            this.f20775d.m23274f();
            int i = this.f20772a;
            list = this.f20775d.f20756b;
            if (i < list.size()) {
                zzka zzkaVar = this.f20775d;
                int i2 = this.f20772a;
                this.f20772a = i2 - 1;
                zzkaVar.m23279c(i2);
                return;
            }
            m23268b().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }

    public /* synthetic */ zzki(zzka zzkaVar, zzjz zzjzVar) {
        this(zzkaVar);
    }
}
