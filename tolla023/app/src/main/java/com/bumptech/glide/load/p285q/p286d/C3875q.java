package com.bumptech.glide.load.p285q.p286d;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p006b.p047k.p048a.C1224a;

/* renamed from: com.bumptech.glide.load.q.d.q */
/* loaded from: classes.dex */
public final class C3875q implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo14366a(ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: b */
    public ImageHeaderParser.ImageType mo14365b(InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: c */
    public int mo14364c(InputStream inputStream, AbstractC3627b abstractC3627b) {
        int m22303f = new C1224a(inputStream).m22303f("Orientation", 1);
        if (m22303f == 0) {
            return -1;
        }
        return m22303f;
    }
}
