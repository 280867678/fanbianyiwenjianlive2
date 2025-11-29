package com.bumptech.glide.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;

/* renamed from: com.bumptech.glide.request.g */
/* loaded from: classes.dex */
public class RequestOptions extends BaseRequestOptions<RequestOptions> {
    @Nullable

    /* renamed from: a */
    private static RequestOptions f14269a;
    @Nullable

    /* renamed from: b */
    private static RequestOptions f14270b;
    @Nullable

    /* renamed from: c */
    private static RequestOptions f14271c;
    @Nullable

    /* renamed from: d */
    private static RequestOptions f14272d;
    @Nullable

    /* renamed from: e */
    private static RequestOptions f14273e;
    @Nullable

    /* renamed from: f */
    private static RequestOptions f14274f;
    @Nullable

    /* renamed from: g */
    private static RequestOptions f14275g;
    @Nullable

    /* renamed from: h */
    private static RequestOptions f14276h;

    @NonNull
    @CheckResult
    /* renamed from: a */
    public static RequestOptions m27448a(@FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        return new RequestOptions().mo11914b(f);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m27437b(@NonNull DiskCacheStrategy jVar) {
        return new RequestOptions().mo11933a(jVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m27441b(@NonNull Priority priority) {
        return new RequestOptions().mo11939a(priority);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public static RequestOptions m27446a(@Nullable Drawable drawable) {
        return new RequestOptions().mo11881c(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public static RequestOptions m27430g(@DrawableRes int i) {
        return new RequestOptions().mo11943a(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m27442b(@Nullable Drawable drawable) {
        return new RequestOptions().mo11853e(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: h */
    public static RequestOptions m27429h(@DrawableRes int i) {
        return new RequestOptions().mo11883c(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public static RequestOptions m27431e(boolean z) {
        if (z) {
            if (f14269a == null) {
                f14269a = new RequestOptions().mo11858d(true).mo11952u();
            }
            return f14269a;
        }
        if (f14270b == null) {
            f14270b = new RequestOptions().mo11858d(false).mo11952u();
        }
        return f14270b;
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public static RequestOptions m27447a(int i, int i2) {
        return new RequestOptions().mo11854e(i, i2);
    }

    @NonNull
    @CheckResult
    /* renamed from: i */
    public static RequestOptions m27428i(int i) {
        return m27447a(i, i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m27439b(@NonNull AbstractC2119c cVar) {
        return new RequestOptions().mo11935a(cVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public static RequestOptions m27449a() {
        if (f14271c == null) {
            f14271c = new RequestOptions().mo11832m().mo11952u();
        }
        return f14271c;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m27445b() {
        if (f14272d == null) {
            f14272d = new RequestOptions().mo11830o().mo11952u();
        }
        return f14272d;
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static RequestOptions m27434c() {
        if (f14273e == null) {
            f14273e = new RequestOptions().mo11836k().mo11952u();
        }
        return f14273e;
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public static RequestOptions m27432d() {
        if (f14274f == null) {
            f14274f = new RequestOptions().mo11828q().mo11952u();
        }
        return f14274f;
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static RequestOptions m27433c(@NonNull Transformation<Bitmap> iVar) {
        return new RequestOptions().mo11932a(iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: W */
    public static RequestOptions m27451W() {
        if (f14275g == null) {
            f14275g = new RequestOptions().mo11827r().mo11952u();
        }
        return f14275g;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static <T> RequestOptions m27438b(@NonNull Option<T> eVar, @NonNull T t) {
        return new RequestOptions().mo11934a((Option<Option<T>>) eVar, (Option<T>) t);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m27435b(@NonNull Class<?> cls) {
        return new RequestOptions().mo11928a(cls);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m27440b(@NonNull DecodeFormat decodeFormat) {
        return new RequestOptions().mo11936a(decodeFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m27444b(@IntRange(from = 0) long j) {
        return new RequestOptions().mo11942a(j);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m27436b(@NonNull DownsampleStrategy downsampleStrategy) {
        return new RequestOptions().mo11931a(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: j */
    public static RequestOptions m27427j(@IntRange(from = 0) int i) {
        return new RequestOptions().mo11851f(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: k */
    public static RequestOptions m27426k(@IntRange(from = 0, m43838to = 100) int i) {
        return new RequestOptions().mo11855e(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m27443b(@NonNull Bitmap.CompressFormat compressFormat) {
        return new RequestOptions().mo11940a(compressFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: X */
    public static RequestOptions m27450X() {
        if (f14276h == null) {
            f14276h = new RequestOptions().mo11826s().mo11952u();
        }
        return f14276h;
    }
}
