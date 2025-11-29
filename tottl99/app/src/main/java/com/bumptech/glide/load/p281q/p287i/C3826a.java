package com.bumptech.glide.load.p281q.p287i;

import android.graphics.Bitmap;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p281q.p283e.C3800b;
import java.io.ByteArrayOutputStream;

/* renamed from: com.bumptech.glide.load.q.i.a */
/* loaded from: classes.dex */
public class C3826a implements AbstractC3830e<Bitmap, byte[]> {

    /* renamed from: a */
    private final Bitmap.CompressFormat f14686a;

    /* renamed from: b */
    private final int f14687b;

    public C3826a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public C3826a(Bitmap.CompressFormat compressFormat, int i) {
        this.f14686a = compressFormat;
        this.f14687b = i;
    }

    @Override // com.bumptech.glide.load.p281q.p287i.AbstractC3830e
    /* renamed from: a */
    public AbstractC3640v<byte[]> mo6934a(AbstractC3640v<Bitmap> abstractC3640v, C3524j c3524j) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        abstractC3640v.get().compress(this.f14686a, this.f14687b, byteArrayOutputStream);
        abstractC3640v.recycle();
        return new C3800b(byteArrayOutputStream.toByteArray());
    }
}
