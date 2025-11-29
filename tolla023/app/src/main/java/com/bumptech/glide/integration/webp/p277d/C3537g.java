package com.bumptech.glide.integration.webp.p277d;

import com.bumptech.glide.integration.webp.C3525c;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3612i;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.g */
/* loaded from: classes.dex */
public class C3537g implements AbstractC3617l<InputStream, C3543k> {

    /* renamed from: a */
    public static final C3612i<Boolean> f14093a = C3612i.m14839f("com.bumptech.glide.integration.webp.decoder.StreamWebpDecoder.DisableAnimation", Boolean.FALSE);

    /* renamed from: b */
    private final AbstractC3617l<ByteBuffer, C3543k> f14094b;

    /* renamed from: c */
    private final AbstractC3627b f14095c;

    public C3537g(AbstractC3617l<ByteBuffer, C3543k> abstractC3617l, AbstractC3627b abstractC3627b) {
        this.f14094b = abstractC3617l;
        this.f14095c = abstractC3627b;
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<C3543k> mo14253b(InputStream inputStream, int i, int i2, C3615j c3615j) {
        byte[] m15032b = C3538h.m15032b(inputStream);
        if (m15032b == null) {
            return null;
        }
        return this.f14094b.mo14253b(ByteBuffer.wrap(m15032b), i, i2, c3615j);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(InputStream inputStream, C3615j c3615j) {
        if (((Boolean) c3615j.m14837b(f14093a)).booleanValue()) {
            return false;
        }
        return C3525c.m15055e(C3525c.m15058b(inputStream, this.f14095c));
    }
}
