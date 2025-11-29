package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.IOException;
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
        

        /* renamed from: a */
        public final boolean f11395a;

        ImageType(boolean z) {
            this.f11395a = z;
        }

        public boolean hasAlpha() {
            return this.f11395a;
        }
    }

    /* renamed from: a */
    int mo32522a(@NonNull InputStream inputStream, @NonNull ArrayPool arrayPool) throws IOException;

    @NonNull
    /* renamed from: a */
    ImageType mo32523a(@NonNull InputStream inputStream) throws IOException;

    @NonNull
    /* renamed from: a */
    ImageType mo32521a(@NonNull ByteBuffer byteBuffer) throws IOException;
}
