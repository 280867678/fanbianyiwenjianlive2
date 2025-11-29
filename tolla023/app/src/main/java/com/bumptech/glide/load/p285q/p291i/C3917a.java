package com.bumptech.glide.load.p285q.p291i;

import android.graphics.Bitmap;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p285q.p287e.C3891b;
import java.io.ByteArrayOutputStream;

/* renamed from: com.bumptech.glide.load.q.i.a */
/* loaded from: classes.dex */
public class C3917a implements AbstractC3921e<Bitmap, byte[]> {

    /* renamed from: a */
    private final Bitmap.CompressFormat f14865a;

    /* renamed from: b */
    private final int f14866b;

    public C3917a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public C3917a(Bitmap.CompressFormat compressFormat, int i) {
        this.f14865a = compressFormat;
        this.f14866b = i;
    }

    @Override // com.bumptech.glide.load.p285q.p291i.AbstractC3921e
    /* renamed from: a */
    public AbstractC3731v<byte[]> mo14244a(AbstractC3731v<Bitmap> abstractC3731v, C3615j c3615j) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        abstractC3731v.get().compress(this.f14865a, this.f14866b, byteArrayOutputStream);
        abstractC3731v.recycle();
        return new C3891b(byteArrayOutputStream.toByteArray());
    }
}
