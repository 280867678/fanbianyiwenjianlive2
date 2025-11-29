package com.bumptech.glide.load.p280q.p286i;

import android.graphics.Bitmap;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p280q.p282e.C3818b;
import java.io.ByteArrayOutputStream;

/* renamed from: com.bumptech.glide.load.q.i.a */
/* loaded from: classes.dex */
public class C3844a implements AbstractC3848e<Bitmap, byte[]> {

    /* renamed from: a */
    private final Bitmap.CompressFormat f14692a;

    /* renamed from: b */
    private final int f14693b;

    public C3844a() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    public C3844a(Bitmap.CompressFormat compressFormat, int i) {
        this.f14692a = compressFormat;
        this.f14693b = i;
    }

    @Override // com.bumptech.glide.load.p280q.p286i.AbstractC3848e
    /* renamed from: a */
    public AbstractC3658v<byte[]> mo13333a(AbstractC3658v<Bitmap> abstractC3658v, C3542j c3542j) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        abstractC3658v.get().compress(this.f14692a, this.f14693b, byteArrayOutputStream);
        abstractC3658v.recycle();
        return new C3818b(byteArrayOutputStream.toByteArray());
    }
}
