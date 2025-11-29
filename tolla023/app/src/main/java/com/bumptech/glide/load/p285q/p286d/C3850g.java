package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.p300t.C4015a;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.q.d.g */
/* loaded from: classes.dex */
public class C3850g implements AbstractC3617l<ByteBuffer, Bitmap> {

    /* renamed from: a */
    private final C3869n f14737a;

    public C3850g(C3869n c3869n) {
        this.f14737a = c3869n;
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<Bitmap> mo14253b(ByteBuffer byteBuffer, int i, int i2, C3615j c3615j) {
        return this.f14737a.m14392f(C4015a.m13901f(byteBuffer), i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(ByteBuffer byteBuffer, C3615j c3615j) {
        return this.f14737a.m14381q(byteBuffer);
    }
}
