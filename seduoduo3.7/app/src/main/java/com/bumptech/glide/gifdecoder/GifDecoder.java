package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface GifDecoder {

    /* loaded from: classes.dex */
    public interface BitmapProvider {
        @NonNull
        /* renamed from: a */
        Bitmap mo32426a(int i, int i2, @NonNull Bitmap.Config config);

        /* renamed from: a */
        void mo32425a(@NonNull Bitmap bitmap);

        /* renamed from: a */
        void mo32424a(@NonNull byte[] bArr);

        /* renamed from: a */
        void mo32423a(@NonNull int[] iArr);

        @NonNull
        /* renamed from: a */
        byte[] mo32427a(int i);

        @NonNull
        /* renamed from: b */
        int[] mo32422b(int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface GifDecodeStatus {
    }

    @Nullable
    /* renamed from: a */
    Bitmap mo33055a();

    /* renamed from: a */
    void mo33052a(@NonNull Bitmap.Config config);

    void advance();

    /* renamed from: b */
    int mo33048b();

    /* renamed from: c */
    int mo33046c();

    void clear();

    /* renamed from: d */
    void mo33044d();

    /* renamed from: e */
    int mo33043e();

    /* renamed from: f */
    int mo33042f();

    @NonNull
    ByteBuffer getData();
}
