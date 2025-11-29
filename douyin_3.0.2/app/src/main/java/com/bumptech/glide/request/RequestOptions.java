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
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;

/* renamed from: com.bumptech.glide.request.g */
/* loaded from: classes.dex */
public class RequestOptions extends BaseRequestOptions<RequestOptions> {
    @Nullable

    /* renamed from: a */
    private static RequestOptions f12525a;
    @Nullable

    /* renamed from: b */
    private static RequestOptions f12526b;
    @Nullable

    /* renamed from: c */
    private static RequestOptions f12527c;
    @Nullable

    /* renamed from: d */
    private static RequestOptions f12528d;
    @Nullable

    /* renamed from: e */
    private static RequestOptions f12529e;
    @Nullable

    /* renamed from: f */
    private static RequestOptions f12530f;
    @Nullable

    /* renamed from: g */
    private static RequestOptions f12531g;
    @Nullable

    /* renamed from: h */
    private static RequestOptions f12532h;

    @NonNull
    @CheckResult
    /* renamed from: a */
    public static RequestOptions m24315a(@FloatRange(from = 0.0d, m38906to = 1.0d) float f) {
        return new RequestOptions().mo9534b(f);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m24304b(@NonNull DiskCacheStrategy jVar) {
        return new RequestOptions().mo9553a(jVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m24308b(@NonNull Priority priority) {
        return new RequestOptions().mo9559a(priority);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public static RequestOptions m24313a(@Nullable Drawable drawable) {
        return new RequestOptions().mo9501c(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public static RequestOptions m24297g(@DrawableRes int i) {
        return new RequestOptions().mo9563a(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m24309b(@Nullable Drawable drawable) {
        return new RequestOptions().mo9473e(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: h */
    public static RequestOptions m24296h(@DrawableRes int i) {
        return new RequestOptions().mo9503c(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public static RequestOptions m24298e(boolean z) {
        if (z) {
            if (f12525a == null) {
                f12525a = new RequestOptions().mo9478d(true).mo9572u();
            }
            return f12525a;
        }
        if (f12526b == null) {
            f12526b = new RequestOptions().mo9478d(false).mo9572u();
        }
        return f12526b;
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public static RequestOptions m24314a(int i, int i2) {
        return new RequestOptions().mo9474e(i, i2);
    }

    @NonNull
    @CheckResult
    /* renamed from: i */
    public static RequestOptions m24295i(int i) {
        return m24314a(i, i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m24306b(@NonNull Key cVar) {
        return new RequestOptions().mo9555a(cVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public static RequestOptions m24316a() {
        if (f12527c == null) {
            f12527c = new RequestOptions().mo9452m().mo9572u();
        }
        return f12527c;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m24312b() {
        if (f12528d == null) {
            f12528d = new RequestOptions().mo9450o().mo9572u();
        }
        return f12528d;
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static RequestOptions m24301c() {
        if (f12529e == null) {
            f12529e = new RequestOptions().mo9456k().mo9572u();
        }
        return f12529e;
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public static RequestOptions m24299d() {
        if (f12530f == null) {
            f12530f = new RequestOptions().mo9448q().mo9572u();
        }
        return f12530f;
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static RequestOptions m24300c(@NonNull Transformation<Bitmap> iVar) {
        return new RequestOptions().mo9552a(iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: W */
    public static RequestOptions m24318W() {
        if (f12531g == null) {
            f12531g = new RequestOptions().mo9447r().mo9572u();
        }
        return f12531g;
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static <T> RequestOptions m24305b(@NonNull Option<T> eVar, @NonNull T t) {
        return new RequestOptions().mo9554a((Option<Option<T>>) eVar, (Option<T>) t);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m24302b(@NonNull Class<?> cls) {
        return new RequestOptions().mo9548a(cls);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m24307b(@NonNull DecodeFormat decodeFormat) {
        return new RequestOptions().mo9556a(decodeFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m24311b(@IntRange(from = 0) long j) {
        return new RequestOptions().mo9562a(j);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m24303b(@NonNull DownsampleStrategy downsampleStrategy) {
        return new RequestOptions().mo9551a(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: j */
    public static RequestOptions m24294j(@IntRange(from = 0) int i) {
        return new RequestOptions().mo9471f(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: k */
    public static RequestOptions m24293k(@IntRange(from = 0, m38905to = 100) int i) {
        return new RequestOptions().mo9475e(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static RequestOptions m24310b(@NonNull Bitmap.CompressFormat compressFormat) {
        return new RequestOptions().mo9560a(compressFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: X */
    public static RequestOptions m24317X() {
        if (f12532h == null) {
            f12532h = new RequestOptions().mo9446s().mo9572u();
        }
        return f12532h;
    }
}
