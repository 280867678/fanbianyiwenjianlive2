package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class m implements Iterator<String> {
    private Iterator<String> o0;
    private final /* synthetic */ zzam p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(zzam zzamVar) {
        Bundle bundle;
        this.p0 = zzamVar;
        bundle = this.p0.o0;
        this.o0 = bundle.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.o0.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.o0.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
