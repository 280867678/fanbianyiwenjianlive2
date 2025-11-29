package com.bumptech.glide.integration.webp.p272d;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.integration.webp.C3452c;
import com.bumptech.glide.integration.webp.WebpImage;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3539i;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p280q.C3756c;
import com.bumptech.glide.load.p280q.p285h.C3830b;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.d */
/* loaded from: classes.dex */
public class C3461d implements AbstractC3544l<ByteBuffer, C3470k> {

    /* renamed from: a */
    public static final C3539i<Boolean> f13913a = C3539i.m13928f("com.bumptech.glide.integration.webp.decoder.ByteBufferWebpDecoder.DisableAnimation", Boolean.FALSE);

    /* renamed from: b */
    private final Context f13914b;

    /* renamed from: c */
    private final AbstractC3559e f13915c;

    /* renamed from: d */
    private final C3830b f13916d;

    public C3461d(Context context, AbstractC3554b abstractC3554b, AbstractC3559e abstractC3559e) {
        this.f13914b = context.getApplicationContext();
        this.f13915c = abstractC3559e;
        this.f13916d = new C3830b(abstractC3559e, abstractC3554b);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<C3470k> mo13342b(ByteBuffer byteBuffer, int i, int i2, C3542j c3542j) {
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.get(bArr, 0, remaining);
        WebpImage create = WebpImage.create(bArr);
        C3466i c3466i = new C3466i(this.f13916d, create, byteBuffer, C3465h.m14122a(create.getWidth(), create.getHeight(), i, i2), (C3474n) c3542j.m13926b(C3478o.f13964a));
        c3466i.mo13172b();
        Bitmap mo13173a = c3466i.mo13173a();
        if (mo13173a == null) {
            return null;
        }
        return new C3473m(new C3470k(this.f13914b, c3466i, this.f13915c, C3756c.m13546b(), i, i2, mo13173a));
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(ByteBuffer byteBuffer, C3542j c3542j) {
        if (((Boolean) c3542j.m13926b(f13913a)).booleanValue()) {
            return false;
        }
        return C3452c.m14144e(C3452c.m14146c(byteBuffer));
    }
}
