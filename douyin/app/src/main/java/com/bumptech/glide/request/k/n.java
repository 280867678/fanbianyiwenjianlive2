package com.bumptech.glide.request.k;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.l;

/* compiled from: SimpleTarget.java */
@Deprecated
/* loaded from: classes.dex */
public abstract class n<Z> extends b<Z> {
    private final int p0;
    private final int q0;

    public n() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.bumptech.glide.request.k.p
    public void a(@NonNull o oVar) {
    }

    @Override // com.bumptech.glide.request.k.p
    public final void b(@NonNull o oVar) {
        if (l.b(this.p0, this.q0)) {
            oVar.a(this.p0, this.q0);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.p0 + " and height: " + this.q0 + ", either provide dimensions in the constructor or call override()");
    }

    public n(int i, int i2) {
        this.p0 = i;
        this.q0 = i2;
    }
}
