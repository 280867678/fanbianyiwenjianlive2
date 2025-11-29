package com.bumptech.glide.load.p280q.p281d;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p006b.p047k.p048a.C1216a;

/* renamed from: com.bumptech.glide.load.q.d.q */
/* loaded from: classes.dex */
public final class C3802q implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo13455a(ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: b */
    public ImageHeaderParser.ImageType mo13454b(InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: c */
    public int mo13453c(InputStream inputStream, AbstractC3554b abstractC3554b) {
        int m21258f = new C1216a(inputStream).m21258f("Orientation", 1);
        if (m21258f == 0) {
            return -1;
        }
        return m21258f;
    }
}
