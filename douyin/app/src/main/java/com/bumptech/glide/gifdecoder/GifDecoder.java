package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public interface GifDecoder {

    /* renamed from: a  reason: collision with root package name */
    public static final int f3678a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f3679b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f3680c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f3681d = 3;
    public static final int e = 0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface GifDecodeStatus {
    }

    /* loaded from: classes.dex */
    public interface a {
        @NonNull
        Bitmap a(int i, int i2, @NonNull Bitmap.Config config);

        void a(@NonNull Bitmap bitmap);

        void a(@NonNull byte[] bArr);

        void a(@NonNull int[] iArr);

        @NonNull
        int[] a(int i);

        @NonNull
        byte[] b(int i);
    }

    int U();

    @NonNull
    ByteBuffer V();

    @Nullable
    Bitmap W();

    void X();

    int Y();

    int Z();

    int a(int i);

    int a(@Nullable InputStream inputStream, int i);

    void a(@NonNull Bitmap.Config config);

    void a(@NonNull b bVar, @NonNull ByteBuffer byteBuffer);

    void a(@NonNull b bVar, @NonNull ByteBuffer byteBuffer, int i);

    void a(@NonNull b bVar, @NonNull byte[] bArr);

    int a0();

    int b();

    void b0();

    int c0();

    void clear();

    int d0();

    int e0();

    int f0();

    @Deprecated
    int g0();

    int read(@Nullable byte[] bArr);
}
