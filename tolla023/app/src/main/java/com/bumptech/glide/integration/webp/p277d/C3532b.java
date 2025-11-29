package com.bumptech.glide.integration.webp.p277d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.b */
/* loaded from: classes.dex */
public class C3532b implements AbstractC3617l<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final C3531a f14084a;

    public C3532b(C3531a c3531a) {
        this.f14084a = c3531a;
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<Bitmap> mo14253b(ByteBuffer byteBuffer, int i, int i2, C3615j c3615j) {
        return this.f14084a.m15048b(byteBuffer, i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(ByteBuffer byteBuffer, C3615j c3615j) {
        return this.f14084a.m15046d(byteBuffer, c3615j);
    }
}
