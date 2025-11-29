package com.bumptech.glide.request.target;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.Util;

@Deprecated
/* loaded from: classes.dex */
public abstract class SimpleTarget<Z> extends BaseTarget<Z> {

    /* renamed from: b */
    public final int f12304b;

    /* renamed from: c */
    public final int f12305c;

    public SimpleTarget() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public void mo32148a(@NonNull SizeReadyCallback sizeReadyCallback) {
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: b */
    public final void mo32145b(@NonNull SizeReadyCallback sizeReadyCallback) {
        if (Util.m32059b(this.f12304b, this.f12305c)) {
            sizeReadyCallback.mo32052a(this.f12304b, this.f12305c);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f12304b + " and height: " + this.f12305c + ", either provide dimensions in the constructor or call override()");
    }

    public SimpleTarget(int i, int i2) {
        this.f12304b = i;
        this.f12305c = i2;
    }
}
