package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzku implements Iterator<String> {

    /* renamed from: a */
    public Iterator<String> f20813a;

    /* renamed from: b */
    public final /* synthetic */ zzks f20814b;

    public zzku(zzks zzksVar) {
        zzin zzinVar;
        this.f20814b = zzksVar;
        zzinVar = this.f20814b.f20787a;
        this.f20813a = zzinVar.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20813a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f20813a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
