package com.bumptech.glide.load.p281q.p282d;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p006b.p047k.p048a.C1198a;

/* renamed from: com.bumptech.glide.load.q.d.q */
/* loaded from: classes.dex */
public final class C3784q implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo12938a(ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: b */
    public ImageHeaderParser.ImageType mo12939b(InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: c */
    public int mo12940c(InputStream inputStream, AbstractC3536b abstractC3536b) {
        int mo6257f = new C1198a(inputStream).mo6257f("Orientation", 1);
        if (mo6257f == 0) {
            return -1;
        }
        return mo6257f;
    }
}
