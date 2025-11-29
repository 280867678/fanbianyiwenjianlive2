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
    public static final int f11324a = 0;

    /* renamed from: b */
    public static final int f11325b = 1;

    /* renamed from: c */
    public static final int f11326c = 2;

    /* renamed from: d */
    public static final int f11327d = 3;

    /* renamed from: e */
    public static final int f11328e = 0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface GifDecodeStatus {
    }

    /* renamed from: com.bumptech.glide.gifdecoder.GifDecoder$a */
    /* loaded from: classes.dex */
    public interface AbstractC1752a {
        @NonNull
        /* renamed from: a */
        Bitmap mo24599a(int i, int i2, @NonNull Bitmap.Config config);

        /* renamed from: a */
        void mo24598a(@NonNull Bitmap bitmap);

        /* renamed from: a */
        void mo24597a(@NonNull byte[] bArr);

        /* renamed from: a */
        void mo24596a(@NonNull int[] iArr);

        @NonNull
        /* renamed from: a */
        byte[] mo24600a(int i);

        @NonNull
        /* renamed from: b */
        int[] mo24595b(int i);
    }

    /* renamed from: a */
    int mo25398a();

    /* renamed from: a */
    int mo25397a(int i);

    /* renamed from: a */
    int mo25389a(@Nullable InputStream inputStream, int i);

    /* renamed from: a */
    int mo25388a(@Nullable byte[] bArr);

    /* renamed from: a */
    void mo25395a(@NonNull Bitmap.Config config);

    /* renamed from: a */
    void mo25392a(@NonNull GifHeader bVar, @NonNull ByteBuffer byteBuffer);

    /* renamed from: a */
    void mo25391a(@NonNull GifHeader bVar, @NonNull ByteBuffer byteBuffer, int i);

    /* renamed from: a */
    void mo25390a(@NonNull GifHeader bVar, @NonNull byte[] bArr);

    /* renamed from: b */
    int mo25387b();

    @NonNull
    /* renamed from: c */
    ByteBuffer mo25385c();

    /* renamed from: d */
    int mo25383d();

    /* renamed from: e */
    void mo25382e();

    /* renamed from: f */
    int mo25381f();

    /* renamed from: g */
    int mo25380g();

    /* renamed from: h */
    int mo25379h();

    /* renamed from: i */
    void mo25378i();

    @Deprecated
    /* renamed from: j */
    int mo25377j();

    /* renamed from: k */
    int mo25376k();

    /* renamed from: l */
    int mo25375l();

    /* renamed from: m */
    int mo25374m();

    @Nullable
    /* renamed from: n */
    Bitmap mo25373n();

    /* renamed from: o */
    void mo25372o();
}
