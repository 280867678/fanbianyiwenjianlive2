package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gi */
/* loaded from: classes.dex */
final class C3252gi implements Iterator<Map.Entry<K, V>> {

    /* renamed from: a */
    private int f20215a;

    /* renamed from: b */
    private Iterator<Map.Entry<K, V>> f20216b;

    /* renamed from: c */
    private final /* synthetic */ C3250gg f20217c;

    private C3252gi(C3250gg ggVar) {
        List list;
        this.f20217c = ggVar;
        list = this.f20217c.f20208b;
        this.f20215a = list.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        int i = this.f20215a;
        if (i > 0) {
            list = this.f20217c.f20208b;
            if (i <= list.size()) {
                return true;
            }
        }
        return m17701a().hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    private final Iterator<Map.Entry<K, V>> m17701a() {
        Map map;
        if (this.f20216b == null) {
            map = this.f20217c.f20212f;
            this.f20216b = map.entrySet().iterator();
        }
        return this.f20216b;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        List list;
        if (m17701a().hasNext()) {
            return (Map.Entry) m17701a().next();
        }
        list = this.f20217c.f20208b;
        int i = this.f20215a - 1;
        this.f20215a = i;
        return (Map.Entry) list.get(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C3252gi(C3250gg ggVar, C3249gf gfVar) {
        this(ggVar);
    }
}
