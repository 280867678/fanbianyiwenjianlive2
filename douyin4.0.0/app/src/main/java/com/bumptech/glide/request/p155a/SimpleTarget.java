package com.bumptech.glide.request.p155a;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.C2281l;

@Deprecated
/* renamed from: com.bumptech.glide.request.a.n */
/* loaded from: classes.dex */
public abstract class SimpleTarget<Z> extends BaseTarget<Z> {

    /* renamed from: a */
    private final int f14212a;

    /* renamed from: b */
    private final int f14213b;

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: b */
    public void mo27457b(@NonNull SizeReadyCallback oVar) {
    }

    public SimpleTarget() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public SimpleTarget(int i, int i2) {
        this.f14212a = i;
        this.f14213b = i2;
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public final void mo27461a(@NonNull SizeReadyCallback oVar) {
        if (C2281l.m27313a(this.f14212a, this.f14213b)) {
            oVar.mo27294a(this.f14212a, this.f14213b);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f14212a + " and height: " + this.f14213b + ", either provide dimensions in the constructor or call override()");
    }
}
