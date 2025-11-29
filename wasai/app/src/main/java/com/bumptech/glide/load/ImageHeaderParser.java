package com.bumptech.glide.load;

import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface ImageHeaderParser {
    /* renamed from: a */
    int mo10636a(InputStream inputStream, ArrayPool bVar) throws IOException;

    /* renamed from: a */
    ImageType mo10637a(InputStream inputStream) throws IOException;

    /* renamed from: a */
    ImageType mo10635a(ByteBuffer byteBuffer) throws IOException;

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
        

        /* renamed from: a */
        private final boolean f13709a;

        ImageType(boolean z) {
            this.f13709a = z;
        }

        public boolean hasAlpha() {
            return this.f13709a;
        }
    }
}
