package com.bumptech.glide.integration.webp.p273d;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.integration.webp.C3434c;
import com.bumptech.glide.integration.webp.WebpImage;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3521i;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p281q.C3738c;
import com.bumptech.glide.load.p281q.p286h.C3812b;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.d */
/* loaded from: classes.dex */
public class C3443d implements AbstractC3526l<ByteBuffer, C3452k> {

    /* renamed from: a */
    public static final C3521i<Boolean> f13907a = C3521i.m16026f("com.bumptech.glide.integration.webp.decoder.ByteBufferWebpDecoder.DisableAnimation", Boolean.FALSE);

    /* renamed from: b */
    private final Context f13908b;

    /* renamed from: c */
    private final AbstractC3541e f13909c;

    /* renamed from: d */
    private final C3812b f13910d;

    public C3443d(Context context, AbstractC3536b abstractC3536b, AbstractC3541e abstractC3541e) {
        this.f13908b = context.getApplicationContext();
        this.f13909c = abstractC3541e;
        this.f13910d = new C3812b(abstractC3541e, abstractC3536b);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<C3452k> mo6925b(ByteBuffer byteBuffer, int i, int i2, C3524j c3524j) {
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.get(bArr, 0, remaining);
        WebpImage create = WebpImage.create(bArr);
        C3448i c3448i = new C3448i(this.f13910d, create, byteBuffer, C3447h.m15732a(create.getWidth(), create.getHeight(), i, i2), (C3456n) c3524j.mo13002b(C3460o.f13958a));
        c3448i.mo12795b();
        Bitmap mo12794a = c3448i.mo12794a();
        if (mo12794a == null) {
            return null;
        }
        return new C3455m(new C3452k(this.f13908b, c3448i, this.f13909c, C3738c.m16640b(), i, i2, mo12794a));
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(ByteBuffer byteBuffer, C3524j c3524j) {
        if (((Boolean) c3524j.mo13002b(f13907a)).booleanValue()) {
            return false;
        }
        return C3434c.m15692e(C3434c.m15690c(byteBuffer));
    }
}
