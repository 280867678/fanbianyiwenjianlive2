package com.bumptech.glide.load.p285q.p290h;

import android.graphics.Bitmap;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.p293o.AbstractC3960a;

/* renamed from: com.bumptech.glide.load.q.h.b */
/* loaded from: classes.dex */
public final class C3903b implements AbstractC3960a.AbstractC3961a {

    /* renamed from: a */
    private final AbstractC3632e f14820a;

    /* renamed from: b */
    private final AbstractC3627b f14821b;

    public C3903b(AbstractC3632e abstractC3632e, AbstractC3627b abstractC3627b) {
        this.f14820a = abstractC3632e;
        this.f14821b = abstractC3627b;
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a.AbstractC3961a
    /* renamed from: a */
    public Bitmap mo14112a(int i, int i2, Bitmap.Config config) {
        return this.f14820a.mo14779e(i, i2, config);
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a.AbstractC3961a
    /* renamed from: b */
    public int[] mo14111b(int i) {
        AbstractC3627b abstractC3627b = this.f14821b;
        return abstractC3627b == null ? new int[i] : (int[]) abstractC3627b.mo14797e(i, int[].class);
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a.AbstractC3961a
    /* renamed from: c */
    public void mo14110c(Bitmap bitmap) {
        this.f14820a.mo14369c(bitmap);
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a.AbstractC3961a
    /* renamed from: d */
    public void mo14109d(byte[] bArr) {
        AbstractC3627b abstractC3627b = this.f14821b;
        if (abstractC3627b == null) {
            return;
        }
        abstractC3627b.put(bArr);
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a.AbstractC3961a
    /* renamed from: e */
    public byte[] mo14108e(int i) {
        AbstractC3627b abstractC3627b = this.f14821b;
        return abstractC3627b == null ? new byte[i] : (byte[]) abstractC3627b.mo14797e(i, byte[].class);
    }

    @Override // com.bumptech.glide.p293o.AbstractC3960a.AbstractC3961a
    /* renamed from: f */
    public void mo14107f(int[] iArr) {
        AbstractC3627b abstractC3627b = this.f14821b;
        if (abstractC3627b == null) {
            return;
        }
        abstractC3627b.put(iArr);
    }
}
