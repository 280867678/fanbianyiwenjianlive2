package com.google.android.gms.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Stack;

final class zzfht implements Iterator<zzfey> {
    private final Stack<zzfhq> zzpjn;
    private zzfey zzpjo;

    private zzfht(zzfes zzfes) {
        this.zzpjn = new Stack<>();
        this.zzpjo = zzbb(zzfes);
    }

    private final zzfey zzbb(zzfes zzfes) {
        while (zzfes instanceof zzfhq) {
            zzfhq zzfhq = (zzfhq) zzfes;
            this.zzpjn.push(zzfhq);
            zzfes = zzfhq.zzpji;
        }
        return (zzfey) zzfes;
    }

    private final zzfey zzczc() {
        while (!this.zzpjn.isEmpty()) {
            zzfey zzbb = zzbb(this.zzpjn.pop().zzpjj);
            if (!zzbb.isEmpty()) {
                return zzbb;
            }
        }
        return null;
    }

    public final boolean hasNext() {
        return this.zzpjo != null;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.Iterator
    public final /* synthetic */ zzfey next() {
        zzfey zzfey = this.zzpjo;
        if (zzfey != null) {
            this.zzpjo = zzczc();
            return zzfey;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
