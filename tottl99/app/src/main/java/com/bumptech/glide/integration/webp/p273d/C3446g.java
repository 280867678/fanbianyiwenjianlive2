package com.bumptech.glide.integration.webp.p273d;

import com.bumptech.glide.integration.webp.C3434c;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3521i;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.g */
/* loaded from: classes.dex */
public class C3446g implements AbstractC3526l<InputStream, C3452k> {

    /* renamed from: a */
    public static final C3521i<Boolean> f13914a = C3521i.m16026f("com.bumptech.glide.integration.webp.decoder.StreamWebpDecoder.DisableAnimation", Boolean.FALSE);

    /* renamed from: b */
    private final AbstractC3526l<ByteBuffer, C3452k> f13915b;

    /* renamed from: c */
    private final AbstractC3536b f13916c;

    public C3446g(AbstractC3526l<ByteBuffer, C3452k> abstractC3526l, AbstractC3536b abstractC3536b) {
        this.f13915b = abstractC3526l;
        this.f13916c = abstractC3536b;
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<C3452k> mo6925b(InputStream inputStream, int i, int i2, C3524j c3524j) {
        byte[] m15733b = C3447h.m15733b(inputStream);
        if (m15733b == null) {
            return null;
        }
        return this.f13915b.mo6925b(ByteBuffer.wrap(m15733b), i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(InputStream inputStream, C3524j c3524j) {
        if (((Boolean) c3524j.mo13002b(f13914a)).booleanValue()) {
            return false;
        }
        return C3434c.m15692e(C3434c.m15689b(inputStream, this.f13916c));
    }
}
