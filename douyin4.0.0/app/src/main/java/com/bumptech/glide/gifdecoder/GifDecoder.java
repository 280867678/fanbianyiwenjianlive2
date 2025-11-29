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

    /* renamed from: a */
    public static final int f13068a = 0;

    /* renamed from: b */
    public static final int f13069b = 1;

    /* renamed from: c */
    public static final int f13070c = 2;

    /* renamed from: d */
    public static final int f13071d = 3;

    /* renamed from: e */
    public static final int f13072e = 0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface GifDecodeStatus {
    }

    /* renamed from: com.bumptech.glide.gifdecoder.GifDecoder$a */
    /* loaded from: classes.dex */
    public interface AbstractC2036a {
        @NonNull
        /* renamed from: a */
        Bitmap mo27732a(int i, int i2, @NonNull Bitmap.Config config);

        /* renamed from: a */
        void mo27731a(@NonNull Bitmap bitmap);

        /* renamed from: a */
        void mo27730a(@NonNull byte[] bArr);

        /* renamed from: a */
        void mo27729a(@NonNull int[] iArr);

        @NonNull
        /* renamed from: a */
        byte[] mo27733a(int i);

        @NonNull
        /* renamed from: b */
        int[] mo27728b(int i);
    }

    /* renamed from: a */
    int mo28531a();

    /* renamed from: a */
    int mo28530a(int i);

    /* renamed from: a */
    int mo28522a(@Nullable InputStream inputStream, int i);

    /* renamed from: a */
    int mo28521a(@Nullable byte[] bArr);

    /* renamed from: a */
    void mo28528a(@NonNull Bitmap.Config config);

    /* renamed from: a */
    void mo28525a(@NonNull GifHeader bVar, @NonNull ByteBuffer byteBuffer);

    /* renamed from: a */
    void mo28524a(@NonNull GifHeader bVar, @NonNull ByteBuffer byteBuffer, int i);

    /* renamed from: a */
    void mo28523a(@NonNull GifHeader bVar, @NonNull byte[] bArr);

    /* renamed from: b */
    int mo28520b();

    @NonNull
    /* renamed from: c */
    ByteBuffer mo28518c();

    /* renamed from: d */
    int mo28516d();

    /* renamed from: e */
    void mo28515e();

    /* renamed from: f */
    int mo28514f();

    /* renamed from: g */
    int mo28513g();

    /* renamed from: h */
    int mo28512h();

    /* renamed from: i */
    void mo28511i();

    @Deprecated
    /* renamed from: j */
    int mo28510j();

    /* renamed from: k */
    int mo28509k();

    /* renamed from: l */
    int mo28508l();

    /* renamed from: m */
    int mo28507m();

    @Nullable
    /* renamed from: n */
    Bitmap mo28506n();

    /* renamed from: o */
    void mo28505o();
}
