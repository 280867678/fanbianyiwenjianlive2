package com.bumptech.glide.load.p281q.p286h;

import android.graphics.Bitmap;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.p289o.AbstractC3869a;

/* renamed from: com.bumptech.glide.load.q.h.b */
/* loaded from: classes.dex */
public final class C3812b implements AbstractC3869a.AbstractC3870a {

    /* renamed from: a */
    private final AbstractC3541e f14641a;

    /* renamed from: b */
    private final AbstractC3536b f14642b;

    public C3812b(AbstractC3541e abstractC3541e, AbstractC3536b abstractC3536b) {
        this.f14641a = abstractC3541e;
        this.f14642b = abstractC3536b;
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a.AbstractC3870a
    /* renamed from: a */
    public Bitmap mo13435a(int i, int i2, Bitmap.Config config) {
        return this.f14641a.mo13048e(i, i2, config);
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a.AbstractC3870a
    /* renamed from: b */
    public int[] mo13436b(int i) {
        AbstractC3536b abstractC3536b = this.f14642b;
        return abstractC3536b == null ? new int[i] : (int[]) abstractC3536b.mo13025e(i, int[].class);
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a.AbstractC3870a
    /* renamed from: c */
    public void mo13437c(Bitmap bitmap) {
        this.f14641a.mo13046c(bitmap);
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a.AbstractC3870a
    /* renamed from: d */
    public void mo13438d(byte[] bArr) {
        AbstractC3536b abstractC3536b = this.f14642b;
        if (abstractC3536b == null) {
            return;
        }
        abstractC3536b.put(bArr);
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a.AbstractC3870a
    /* renamed from: e */
    public byte[] mo13439e(int i) {
        AbstractC3536b abstractC3536b = this.f14642b;
        return abstractC3536b == null ? new byte[i] : (byte[]) abstractC3536b.mo13025e(i, byte[].class);
    }

    @Override // com.bumptech.glide.p289o.AbstractC3869a.AbstractC3870a
    /* renamed from: f */
    public void mo13440f(int[] iArr) {
        AbstractC3536b abstractC3536b = this.f14642b;
        if (abstractC3536b == null) {
            return;
        }
        abstractC3536b.put(iArr);
    }
}
