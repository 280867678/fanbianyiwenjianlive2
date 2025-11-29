package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.er */
/* loaded from: classes.dex */
final class C3207er<K> implements Iterator<Map.Entry<K, Object>> {

    /* renamed from: a */
    private Iterator<Map.Entry<K, Object>> f20139a;

    public C3207er(Iterator<Map.Entry<K, Object>> it) {
        this.f20139a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20139a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f20139a.remove();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.f20139a.next();
        return next.getValue() instanceof C3203en ? new C3204eo(next) : next;
    }
}
