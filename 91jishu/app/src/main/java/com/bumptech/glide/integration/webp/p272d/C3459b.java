package com.bumptech.glide.integration.webp.p272d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.b */
/* loaded from: classes.dex */
public class C3459b implements AbstractC3544l<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final C3458a f13911a;

    public C3459b(C3458a c3458a) {
        this.f13911a = c3458a;
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<Bitmap> mo13342b(ByteBuffer byteBuffer, int i, int i2, C3542j c3542j) {
        return this.f13911a.m14137b(byteBuffer, i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(ByteBuffer byteBuffer, C3542j c3542j) {
        return this.f13911a.m14135d(byteBuffer, c3542j);
    }
}
