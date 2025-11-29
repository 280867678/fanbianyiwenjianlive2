package com.bumptech.glide.load;

import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface ImageHeaderParser {

    /* loaded from: classes.dex */
    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        UNKNOWN(false);
        
        private final boolean hasAlpha;

        ImageType(boolean z) {
            this.hasAlpha = z;
        }

        public boolean hasAlpha() {
            return this.hasAlpha;
        }
    }

    /* renamed from: a */
    ImageType mo14366a(ByteBuffer byteBuffer);

    /* renamed from: b */
    ImageType mo14365b(InputStream inputStream);

    /* renamed from: c */
    int mo14364c(InputStream inputStream, AbstractC3627b abstractC3627b);
}
