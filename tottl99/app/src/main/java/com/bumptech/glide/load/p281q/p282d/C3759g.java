package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.p296t.C3924a;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.q.d.g */
/* loaded from: classes.dex */
public class C3759g implements AbstractC3526l<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final C3778n f14558a;

    public C3759g(C3778n c3778n) {
        this.f14558a = c3778n;
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<Bitmap> mo6925b(ByteBuffer byteBuffer, int i, int i2, C3524j c3524j) {
        return this.f14558a.mo13386f(C3924a.m17410f(byteBuffer), i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(ByteBuffer byteBuffer, C3524j c3524j) {
        return this.f14558a.mo13390q(byteBuffer);
    }
}
