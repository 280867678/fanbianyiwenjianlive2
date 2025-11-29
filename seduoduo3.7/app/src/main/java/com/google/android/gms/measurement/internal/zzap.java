package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzap implements Iterator<String> {

    /* renamed from: a */
    public Iterator<String> f21111a;

    /* renamed from: b */
    public final /* synthetic */ zzam f21112b;

    public zzap(zzam zzamVar) {
        Bundle bundle;
        this.f21112b = zzamVar;
        bundle = this.f21112b.f21099a;
        this.f21111a = bundle.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21111a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f21111a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
