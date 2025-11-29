package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gi */
/* loaded from: classes.dex */
final class C3615gi implements Iterator<Map.Entry<K, V>> {

    /* renamed from: a */
    private int f22241a;

    /* renamed from: b */
    private Iterator<Map.Entry<K, V>> f22242b;

    /* renamed from: c */
    private final /* synthetic */ C3613gg f22243c;

    private C3615gi(C3613gg ggVar) {
        List list;
        this.f22243c = ggVar;
        list = this.f22243c.f22234b;
        this.f22241a = list.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        List list;
        int i = this.f22241a;
        if (i > 0) {
            list = this.f22243c.f22234b;
            if (i <= list.size()) {
                return true;
            }
        }
        return m20286a().hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    private final Iterator<Map.Entry<K, V>> m20286a() {
        Map map;
        if (this.f22242b == null) {
            map = this.f22243c.f22238f;
            this.f22242b = map.entrySet().iterator();
        }
        return this.f22242b;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        List list;
        if (m20286a().hasNext()) {
            return (Map.Entry) m20286a().next();
        }
        list = this.f22243c.f22234b;
        int i = this.f22241a - 1;
        this.f22241a = i;
        return (Map.Entry) list.get(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C3615gi(C3613gg ggVar, C3612gf gfVar) {
        this(ggVar);
    }
}
