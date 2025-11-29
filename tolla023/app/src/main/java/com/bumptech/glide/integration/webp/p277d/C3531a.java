package com.bumptech.glide.integration.webp.p277d;

import android.graphics.Bitmap;
import com.bumptech.glide.integration.webp.C3525c;
import com.bumptech.glide.integration.webp.WebpImage;
import com.bumptech.glide.load.C3612i;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p285q.p286d.C3848e;
import com.bumptech.glide.load.p285q.p290h.C3903b;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.a */
/* loaded from: classes.dex */
public class C3531a {

    /* renamed from: a */
    public static final C3612i<Boolean> f14080a = C3612i.m14839f("com.bumptech.glide.integration.webp.decoder.AnimatedWebpBitmapDecoder.DisableBitmap", Boolean.FALSE);

    /* renamed from: b */
    private final AbstractC3627b f14081b;

    /* renamed from: c */
    private final AbstractC3632e f14082c;

    /* renamed from: d */
    private final C3903b f14083d;

    public C3531a(AbstractC3627b abstractC3627b, AbstractC3632e abstractC3632e) {
        this.f14081b = abstractC3627b;
        this.f14082c = abstractC3632e;
        this.f14083d = new C3903b(abstractC3632e, abstractC3627b);
    }

    /* renamed from: a */
    public AbstractC3731v<Bitmap> m15049a(InputStream inputStream, int i, int i2, C3615j c3615j) {
        byte[] m15032b = C3538h.m15032b(inputStream);
        if (m15032b == null) {
            return null;
        }
        return m15048b(ByteBuffer.wrap(m15032b), i, i2, c3615j);
    }

    /* renamed from: b */
    public AbstractC3731v<Bitmap> m15048b(ByteBuffer byteBuffer, int i, int i2, C3615j c3615j) {
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.get(bArr, 0, remaining);
        WebpImage create = WebpImage.create(bArr);
        C3539i c3539i = new C3539i(this.f14083d, create, byteBuffer, C3538h.m15033a(create.getWidth(), create.getHeight(), i, i2));
        try {
            c3539i.mo14083b();
            return C3848e.m14419d(c3539i.mo14084a(), this.f14082c);
        } finally {
            c3539i.clear();
        }
    }

    /* renamed from: c */
    public boolean m15047c(InputStream inputStream, C3615j c3615j) {
        if (((Boolean) c3615j.m14837b(f14080a)).booleanValue()) {
            return false;
        }
        return C3525c.m15055e(C3525c.m15058b(inputStream, this.f14081b));
    }

    /* renamed from: d */
    public boolean m15046d(ByteBuffer byteBuffer, C3615j c3615j) {
        if (((Boolean) c3615j.m14837b(f14080a)).booleanValue()) {
            return false;
        }
        return C3525c.m15055e(C3525c.m15057c(byteBuffer));
    }
}
