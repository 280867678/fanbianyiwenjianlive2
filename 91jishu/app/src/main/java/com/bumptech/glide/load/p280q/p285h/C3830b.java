package com.bumptech.glide.load.p280q.p285h;

import android.graphics.Bitmap;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.p288o.AbstractC3887a;

/* renamed from: com.bumptech.glide.load.q.h.b */
/* loaded from: classes.dex */
public final class C3830b implements AbstractC3887a.AbstractC3888a {

    /* renamed from: a */
    private final AbstractC3559e f14647a;

    /* renamed from: b */
    private final AbstractC3554b f14648b;

    public C3830b(AbstractC3559e abstractC3559e, AbstractC3554b abstractC3554b) {
        this.f14647a = abstractC3559e;
        this.f14648b = abstractC3554b;
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a.AbstractC3888a
    /* renamed from: a */
    public Bitmap mo13201a(int i, int i2, Bitmap.Config config) {
        return this.f14647a.mo13868e(i, i2, config);
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a.AbstractC3888a
    /* renamed from: b */
    public int[] mo13200b(int i) {
        AbstractC3554b abstractC3554b = this.f14648b;
        return abstractC3554b == null ? new int[i] : (int[]) abstractC3554b.mo13886e(i, int[].class);
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a.AbstractC3888a
    /* renamed from: c */
    public void mo13199c(Bitmap bitmap) {
        this.f14647a.mo13458c(bitmap);
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a.AbstractC3888a
    /* renamed from: d */
    public void mo13198d(byte[] bArr) {
        AbstractC3554b abstractC3554b = this.f14648b;
        if (abstractC3554b == null) {
            return;
        }
        abstractC3554b.put(bArr);
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a.AbstractC3888a
    /* renamed from: e */
    public byte[] mo13197e(int i) {
        AbstractC3554b abstractC3554b = this.f14648b;
        return abstractC3554b == null ? new byte[i] : (byte[]) abstractC3554b.mo13886e(i, byte[].class);
    }

    @Override // com.bumptech.glide.p288o.AbstractC3887a.AbstractC3888a
    /* renamed from: f */
    public void mo13196f(int[] iArr) {
        AbstractC3554b abstractC3554b = this.f14648b;
        if (abstractC3554b == null) {
            return;
        }
        abstractC3554b.put(iArr);
    }
}
