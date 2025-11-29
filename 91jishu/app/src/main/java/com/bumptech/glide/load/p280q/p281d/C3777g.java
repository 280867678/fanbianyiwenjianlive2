package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.p295t.C3942a;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.q.d.g */
/* loaded from: classes.dex */
public class C3777g implements AbstractC3544l<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final C3796n f14564a;

    public C3777g(C3796n c3796n) {
        this.f14564a = c3796n;
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<Bitmap> mo13342b(ByteBuffer byteBuffer, int i, int i2, C3542j c3542j) {
        return this.f14564a.m13481f(C3942a.m12990f(byteBuffer), i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(ByteBuffer byteBuffer, C3542j c3542j) {
        return this.f14564a.m13470q(byteBuffer);
    }
}
