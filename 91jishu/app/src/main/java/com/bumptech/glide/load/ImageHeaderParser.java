package com.bumptech.glide.load;

import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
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
    ImageType mo13455a(ByteBuffer byteBuffer);

    /* renamed from: b */
    ImageType mo13454b(InputStream inputStream);

    /* renamed from: c */
    int mo13453c(InputStream inputStream, AbstractC3554b abstractC3554b);
}
