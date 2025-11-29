package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface ImageHeaderParser {

    /* renamed from: a */
    public static final int f11450a = -1;

    /* renamed from: a */
    int mo24636a(@NonNull InputStream inputStream, @NonNull ArrayPool bVar) throws IOException;

    /* renamed from: a */
    int mo24634a(@NonNull ByteBuffer byteBuffer, @NonNull ArrayPool bVar) throws IOException;

    @NonNull
    /* renamed from: a */
    ImageType mo24637a(@NonNull InputStream inputStream) throws IOException;

    @NonNull
    /* renamed from: a */
    ImageType mo24635a(@NonNull ByteBuffer byteBuffer) throws IOException;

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
}
