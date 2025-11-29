package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.er */
/* loaded from: classes.dex */
final class C3570er<K> implements Iterator<Map.Entry<K, Object>> {

    /* renamed from: a */
    private Iterator<Map.Entry<K, Object>> f22165a;

    public C3570er(Iterator<Map.Entry<K, Object>> it) {
        this.f22165a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22165a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f22165a.remove();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.f22165a.next();
        return next.getValue() instanceof C3566en ? new C3567eo(next) : next;
    }
}
