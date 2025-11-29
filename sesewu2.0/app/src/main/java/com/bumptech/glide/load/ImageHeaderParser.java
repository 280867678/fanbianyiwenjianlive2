package com.bumptech.glide.load;

import java.io.InputStream;
import java.nio.ByteBuffer;
import tencent.p336k2.ArrayPool;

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
    ImageType mo4749a(ByteBuffer byteBuffer);

    /* renamed from: b */
    int mo4748b(InputStream inputStream, ArrayPool bVar);

    /* renamed from: c */
    ImageType mo4747c(InputStream inputStream);
}
