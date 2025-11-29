package com.bumptech.glide.request.p148a;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.C1996l;

@Deprecated
/* renamed from: com.bumptech.glide.request.a.n */
/* loaded from: classes.dex */
public abstract class SimpleTarget<Z> extends BaseTarget<Z> {

    /* renamed from: a */
    private final int f12468a;

    /* renamed from: b */
    private final int f12469b;

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: b */
    public void mo24324b(@NonNull SizeReadyCallback oVar) {
    }

    public SimpleTarget() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public SimpleTarget(int i, int i2) {
        this.f12468a = i;
        this.f12469b = i2;
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public final void mo24328a(@NonNull SizeReadyCallback oVar) {
        if (C1996l.m24180a(this.f12468a, this.f12469b)) {
            oVar.mo24161a(this.f12468a, this.f12469b);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f12468a + " and height: " + this.f12469b + ", either provide dimensions in the constructor or call override()");
    }
}
