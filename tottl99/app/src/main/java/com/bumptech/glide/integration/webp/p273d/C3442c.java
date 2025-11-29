package com.bumptech.glide.integration.webp.p273d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.p296t.C3924a;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.c */
/* loaded from: classes.dex */
public class C3442c implements AbstractC3526l<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final C3450j f13906a;

    public C3442c(C3450j c3450j) {
        this.f13906a = c3450j;
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<Bitmap> mo6925b(ByteBuffer byteBuffer, int i, int i2, C3524j c3524j) {
        return this.f13906a.mo12809d(C3924a.m17410f(byteBuffer), i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(ByteBuffer byteBuffer, C3524j c3524j) {
        return this.f13906a.mo12812m(byteBuffer, c3524j);
    }
}
