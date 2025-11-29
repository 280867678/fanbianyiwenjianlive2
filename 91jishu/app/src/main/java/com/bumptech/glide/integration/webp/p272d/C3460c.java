package com.bumptech.glide.integration.webp.p272d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.p295t.C3942a;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.c */
/* loaded from: classes.dex */
public class C3460c implements AbstractC3544l<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final C3468j f13912a;

    public C3460c(C3468j c3468j) {
        this.f13912a = c3468j;
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<Bitmap> mo13342b(ByteBuffer byteBuffer, int i, int i2, C3542j c3542j) {
        return this.f13912a.m14106d(C3942a.m12990f(byteBuffer), i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(ByteBuffer byteBuffer, C3542j c3542j) {
        return this.f13912a.m14097m(byteBuffer, c3542j);
    }
}
