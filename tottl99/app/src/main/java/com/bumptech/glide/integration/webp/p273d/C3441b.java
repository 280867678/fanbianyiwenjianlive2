package com.bumptech.glide.integration.webp.p273d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.b */
/* loaded from: classes.dex */
public class C3441b implements AbstractC3526l<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final C3440a f13905a;

    public C3441b(C3440a c3440a) {
        this.f13905a = c3440a;
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<Bitmap> mo6925b(ByteBuffer byteBuffer, int i, int i2, C3524j c3524j) {
        return this.f13905a.mo12779b(byteBuffer, i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(ByteBuffer byteBuffer, C3524j c3524j) {
        return this.f13905a.mo12781d(byteBuffer, c3524j);
    }
}
