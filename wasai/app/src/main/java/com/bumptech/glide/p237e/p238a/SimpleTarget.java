package com.bumptech.glide.p237e.p238a;

import com.bumptech.glide.p241g.C2726k;

@Deprecated
/* renamed from: com.bumptech.glide.e.a.f */
/* loaded from: classes.dex */
public abstract class SimpleTarget<Z> extends BaseTarget<Z> {

    /* renamed from: a */
    private final int f13538a;

    /* renamed from: b */
    private final int f13539b;

    @Override // com.bumptech.glide.p237e.p238a.Target
    /* renamed from: b */
    public void mo11317b(SizeReadyCallback gVar) {
    }

    public SimpleTarget() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public SimpleTarget(int i, int i2) {
        this.f13538a = i;
        this.f13539b = i2;
    }

    @Override // com.bumptech.glide.p237e.p238a.Target
    /* renamed from: a */
    public final void mo11321a(SizeReadyCallback gVar) {
        if (C2726k.m11205a(this.f13538a, this.f13539b)) {
            gVar.mo11308a(this.f13538a, this.f13539b);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f13538a + " and height: " + this.f13539b + ", either provide dimensions in the constructor or call override()");
    }
}
