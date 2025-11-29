package com.bumptech.glide.integration.webp.p272d;

import com.bumptech.glide.integration.webp.C3452c;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3539i;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.integration.webp.d.g */
/* loaded from: classes.dex */
public class C3464g implements AbstractC3544l<InputStream, C3470k> {

    /* renamed from: a */
    public static final C3539i<Boolean> f13920a = C3539i.m13928f("com.bumptech.glide.integration.webp.decoder.StreamWebpDecoder.DisableAnimation", Boolean.FALSE);

    /* renamed from: b */
    private final AbstractC3544l<ByteBuffer, C3470k> f13921b;

    /* renamed from: c */
    private final AbstractC3554b f13922c;

    public C3464g(AbstractC3544l<ByteBuffer, C3470k> abstractC3544l, AbstractC3554b abstractC3554b) {
        this.f13921b = abstractC3544l;
        this.f13922c = abstractC3554b;
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<C3470k> mo13342b(InputStream inputStream, int i, int i2, C3542j c3542j) {
        byte[] m14121b = C3465h.m14121b(inputStream);
        if (m14121b == null) {
            return null;
        }
        return this.f13921b.mo13342b(ByteBuffer.wrap(m14121b), i, i2, c3542j);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(InputStream inputStream, C3542j c3542j) {
        if (((Boolean) c3542j.m13926b(f13920a)).booleanValue()) {
            return false;
        }
        return C3452c.m14144e(C3452c.m14147b(inputStream, this.f13922c));
    }
}
