package com.bumptech.glide.integration.webp.p273d;

import android.graphics.Bitmap;
import com.bumptech.glide.integration.webp.C3434c;
import com.bumptech.glide.integration.webp.WebpImage;
import com.bumptech.glide.load.C3521i;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p281q.p282d.C3757e;
import com.bumptech.glide.load.p281q.p286h.C3812b;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.a */
/* loaded from: classes.dex */
public class C3440a {

    /* renamed from: a */
    public static final C3521i<Boolean> f13901a = C3521i.m16026f("com.bumptech.glide.integration.webp.decoder.AnimatedWebpBitmapDecoder.DisableBitmap", Boolean.FALSE);

    /* renamed from: b */
    private final AbstractC3536b f13902b;

    /* renamed from: c */
    private final AbstractC3541e f13903c;

    /* renamed from: d */
    private final C3812b f13904d;

    public C3440a(AbstractC3536b abstractC3536b, AbstractC3541e abstractC3541e) {
        this.f13902b = abstractC3536b;
        this.f13903c = abstractC3541e;
        this.f13904d = new C3812b(abstractC3541e, abstractC3536b);
    }

    /* renamed from: a */
    public AbstractC3640v<Bitmap> mo12778a(InputStream inputStream, int i, int i2, C3524j c3524j) {
        byte[] m15733b = C3447h.m15733b(inputStream);
        if (m15733b == null) {
            return null;
        }
        return mo12779b(ByteBuffer.wrap(m15733b), i, i2, c3524j);
    }

    /* renamed from: b */
    public AbstractC3640v<Bitmap> mo12779b(ByteBuffer byteBuffer, int i, int i2, C3524j c3524j) {
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.get(bArr, 0, remaining);
        WebpImage create = WebpImage.create(bArr);
        C3448i c3448i = new C3448i(this.f13904d, create, byteBuffer, C3447h.m15732a(create.getWidth(), create.getHeight(), i, i2));
        try {
            c3448i.mo12795b();
            return C3757e.m16693d(c3448i.mo12794a(), this.f13903c);
        } finally {
            c3448i.clear();
        }
    }

    /* renamed from: c */
    public boolean mo12780c(InputStream inputStream, C3524j c3524j) {
        if (((Boolean) c3524j.mo13002b(f13901a)).booleanValue()) {
            return false;
        }
        return C3434c.m15692e(C3434c.m15689b(inputStream, this.f13902b));
    }

    /* renamed from: d */
    public boolean mo12781d(ByteBuffer byteBuffer, C3524j c3524j) {
        if (((Boolean) c3524j.mo13002b(f13901a)).booleanValue()) {
            return false;
        }
        return C3434c.m15692e(C3434c.m15690c(byteBuffer));
    }
}
