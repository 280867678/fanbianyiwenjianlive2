package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface ImageHeaderParser {

    /* renamed from: a */
    public static final int f13194a = -1;

    /* renamed from: a */
    int mo27769a(@NonNull InputStream inputStream, @NonNull ArrayPool bVar) throws IOException;

    /* renamed from: a */
    int mo27767a(@NonNull ByteBuffer byteBuffer, @NonNull ArrayPool bVar) throws IOException;

    @NonNull
    /* renamed from: a */
    ImageType mo27770a(@NonNull InputStream inputStream) throws IOException;

    @NonNull
    /* renamed from: a */
    ImageType mo27768a(@NonNull ByteBuffer byteBuffer) throws IOException;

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
