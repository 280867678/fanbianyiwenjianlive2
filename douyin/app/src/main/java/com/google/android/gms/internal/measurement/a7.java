package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class a7 implements Iterator<String> {
    private Iterator<String> o0;
    private final /* synthetic */ y6 p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a7(y6 y6Var) {
        s4 s4Var;
        this.p0 = y6Var;
        s4Var = this.p0.o0;
        this.o0 = s4Var.iterator();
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
        throw new UnsupportedOperationException();
    }
}
