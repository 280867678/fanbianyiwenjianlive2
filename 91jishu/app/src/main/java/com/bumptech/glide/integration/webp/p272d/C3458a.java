package com.bumptech.glide.integration.webp.p272d;

import android.graphics.Bitmap;
import com.bumptech.glide.integration.webp.C3452c;
import com.bumptech.glide.integration.webp.WebpImage;
import com.bumptech.glide.load.C3539i;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p280q.p281d.C3775e;
import com.bumptech.glide.load.p280q.p285h.C3830b;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.a */
/* loaded from: classes.dex */
public class C3458a {

    /* renamed from: a */
    public static final C3539i<Boolean> f13907a = C3539i.m13928f("com.bumptech.glide.integration.webp.decoder.AnimatedWebpBitmapDecoder.DisableBitmap", Boolean.FALSE);

    /* renamed from: b */
    private final AbstractC3554b f13908b;

    /* renamed from: c */
    private final AbstractC3559e f13909c;

    /* renamed from: d */
    private final C3830b f13910d;

    public C3458a(AbstractC3554b abstractC3554b, AbstractC3559e abstractC3559e) {
        this.f13908b = abstractC3554b;
        this.f13909c = abstractC3559e;
        this.f13910d = new C3830b(abstractC3559e, abstractC3554b);
    }

    /* renamed from: a */
    public AbstractC3658v<Bitmap> m14138a(InputStream inputStream, int i, int i2, C3542j c3542j) {
        byte[] m14121b = C3465h.m14121b(inputStream);
        if (m14121b == null) {
            return null;
        }
        return m14137b(ByteBuffer.wrap(m14121b), i, i2, c3542j);
    }

    /* renamed from: b */
    public AbstractC3658v<Bitmap> m14137b(ByteBuffer byteBuffer, int i, int i2, C3542j c3542j) {
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.get(bArr, 0, remaining);
        WebpImage create = WebpImage.create(bArr);
        C3466i c3466i = new C3466i(this.f13910d, create, byteBuffer, C3465h.m14122a(create.getWidth(), create.getHeight(), i, i2));
        try {
            c3466i.mo13172b();
            return C3775e.m13508d(c3466i.mo13173a(), this.f13909c);
        } finally {
            c3466i.clear();
        }
    }

    /* renamed from: c */
    public boolean m14136c(InputStream inputStream, C3542j c3542j) {
        if (((Boolean) c3542j.m13926b(f13907a)).booleanValue()) {
            return false;
        }
        return C3452c.m14144e(C3452c.m14147b(inputStream, this.f13908b));
    }

    /* renamed from: d */
    public boolean m14135d(ByteBuffer byteBuffer, C3542j c3542j) {
        if (((Boolean) c3542j.m13926b(f13907a)).booleanValue()) {
            return false;
        }
        return C3452c.m14144e(C3452c.m14146c(byteBuffer));
    }
}
