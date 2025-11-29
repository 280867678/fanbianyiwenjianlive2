package com.bumptech.glide.integration.webp.p277d;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.integration.webp.C3525c;
import com.bumptech.glide.integration.webp.WebpImage;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3612i;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p285q.C3829c;
import com.bumptech.glide.load.p285q.p290h.C3903b;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.d */
/* loaded from: classes.dex */
public class C3534d implements AbstractC3617l<ByteBuffer, C3543k> {

    /* renamed from: a */
    public static final C3612i<Boolean> f14086a = C3612i.m14839f("com.bumptech.glide.integration.webp.decoder.ByteBufferWebpDecoder.DisableAnimation", Boolean.FALSE);

    /* renamed from: b */
    private final Context f14087b;

    /* renamed from: c */
    private final AbstractC3632e f14088c;

    /* renamed from: d */
    private final C3903b f14089d;

    public C3534d(Context context, AbstractC3627b abstractC3627b, AbstractC3632e abstractC3632e) {
        this.f14087b = context.getApplicationContext();
        this.f14088c = abstractC3632e;
        this.f14089d = new C3903b(abstractC3632e, abstractC3627b);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<C3543k> mo14253b(ByteBuffer byteBuffer, int i, int i2, C3615j c3615j) {
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.get(bArr, 0, remaining);
        WebpImage create = WebpImage.create(bArr);
        C3539i c3539i = new C3539i(this.f14089d, create, byteBuffer, C3538h.m15033a(create.getWidth(), create.getHeight(), i, i2), (C3547n) c3615j.m14837b(C3551o.f14137a));
        c3539i.mo14083b();
        Bitmap mo14084a = c3539i.mo14084a();
        if (mo14084a == null) {
            return null;
        }
        return new C3546m(new C3543k(this.f14087b, c3539i, this.f14088c, C3829c.m14457b(), i, i2, mo14084a));
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(ByteBuffer byteBuffer, C3615j c3615j) {
        if (((Boolean) c3615j.m14837b(f14086a)).booleanValue()) {
            return false;
        }
        return C3525c.m15055e(C3525c.m15057c(byteBuffer));
    }
}
