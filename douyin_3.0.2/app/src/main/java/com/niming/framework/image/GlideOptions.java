package com.niming.framework.image;

import android.content.res.Resources;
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
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;

/* renamed from: com.niming.framework.image.b */
/* loaded from: classes2.dex */
public final class GlideOptions extends RequestOptions implements Cloneable {

    /* renamed from: a */
    private static GlideOptions f26560a;

    /* renamed from: b */
    private static GlideOptions f26561b;

    /* renamed from: c */
    private static GlideOptions f26562c;

    /* renamed from: d */
    private static GlideOptions f26563d;

    /* renamed from: e */
    private static GlideOptions f26564e;

    /* renamed from: f */
    private static GlideOptions f26565f;

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public /* synthetic */ RequestOptions mo9554a(@NonNull Option eVar, @NonNull Object obj) {
        return m9601d((Option<Option>) eVar, (Option) obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m9620c(@FloatRange(from = 0.0d, m38906to = 1.0d) float f) {
        return new GlideOptions().mo9534b(f);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m9612c(@NonNull DiskCacheStrategy jVar) {
        return new GlideOptions().mo9553a(jVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m9616c(@NonNull Priority priority) {
        return new GlideOptions().mo9559a(priority);
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public static GlideOptions m9593f(@Nullable Drawable drawable) {
        return new GlideOptions().mo9501c(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: l */
    public static GlideOptions m9582l(@DrawableRes int i) {
        return new GlideOptions().mo9563a(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public static GlideOptions m9590g(@Nullable Drawable drawable) {
        return new GlideOptions().mo9473e(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: m */
    public static GlideOptions m9581m(@DrawableRes int i) {
        return new GlideOptions().mo9503c(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public static GlideOptions m9591f(boolean z) {
        return new GlideOptions().mo9478d(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static GlideOptions m9622b(int i, int i2) {
        return new GlideOptions().mo9474e(i, i2);
    }

    @NonNull
    @CheckResult
    /* renamed from: n */
    public static GlideOptions m9580n(int i) {
        return new GlideOptions().mo9484d(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m9614c(@NonNull Key cVar) {
        return new GlideOptions().mo9555a(cVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: Y */
    public static GlideOptions m9643Y() {
        if (f26560a == null) {
            f26560a = new GlideOptions().mo9452m().mo9572u();
        }
        return f26560a;
    }

    @NonNull
    @CheckResult
    /* renamed from: Z */
    public static GlideOptions m9642Z() {
        if (f26561b == null) {
            f26561b = new GlideOptions().mo9450o().mo9572u();
        }
        return f26561b;
    }

    @NonNull
    @CheckResult
    /* renamed from: aa */
    public static GlideOptions m9640aa() {
        if (f26562c == null) {
            f26562c = new GlideOptions().mo9456k().mo9572u();
        }
        return f26562c;
    }

    @NonNull
    @CheckResult
    /* renamed from: ab */
    public static GlideOptions m9639ab() {
        if (f26563d == null) {
            f26563d = new GlideOptions().mo9448q().mo9572u();
        }
        return f26563d;
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public static GlideOptions m9599d(@NonNull Transformation<Bitmap> iVar) {
        return new GlideOptions().mo9552a(iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: ac */
    public static GlideOptions m9638ac() {
        if (f26564e == null) {
            f26564e = new GlideOptions().mo9447r().mo9572u();
        }
        return f26564e;
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static <T> GlideOptions m9613c(@NonNull Option<T> eVar, @NonNull T t) {
        return new GlideOptions().m9601d((Option<Option<T>>) eVar, (Option<T>) t);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m9610c(@NonNull Class<?> cls) {
        return new GlideOptions().mo9548a(cls);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m9615c(@NonNull DecodeFormat decodeFormat) {
        return new GlideOptions().mo9556a(decodeFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m9618c(@IntRange(from = 0) long j) {
        return new GlideOptions().mo9562a(j);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m9611c(@NonNull DownsampleStrategy downsampleStrategy) {
        return new GlideOptions().mo9551a(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: o */
    public static GlideOptions m9579o(@IntRange(from = 0) int i) {
        return new GlideOptions().mo9471f(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: p */
    public static GlideOptions m9578p(@IntRange(from = 0, m38905to = 100) int i) {
        return new GlideOptions().mo9475e(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m9617c(@NonNull Bitmap.CompressFormat compressFormat) {
        return new GlideOptions().mo9560a(compressFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: ad */
    public static GlideOptions m9637ad() {
        if (f26565f == null) {
            f26565f = new GlideOptions().mo9446s().mo9572u();
        }
        return f26565f;
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo9534b(@FloatRange(from = 0.0d, m38906to = 1.0d) float f) {
        return (GlideOptions) super.mo9534b(f);
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public GlideOptions mo9546a(boolean z) {
        return (GlideOptions) super.mo9546a(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: h */
    public GlideOptions mo9508b(boolean z) {
        return (GlideOptions) super.mo9508b(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: i */
    public GlideOptions mo9489c(boolean z) {
        return (GlideOptions) super.mo9489c(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo9553a(@NonNull DiskCacheStrategy jVar) {
        return (GlideOptions) super.mo9553a(jVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo9559a(@NonNull Priority priority) {
        return (GlideOptions) super.mo9559a(priority);
    }

    @NonNull
    @CheckResult
    /* renamed from: h */
    public GlideOptions mo9501c(@Nullable Drawable drawable) {
        return (GlideOptions) super.mo9501c(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: q */
    public GlideOptions mo9563a(@DrawableRes int i) {
        return (GlideOptions) super.mo9563a(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: i */
    public GlideOptions mo9483d(@Nullable Drawable drawable) {
        return (GlideOptions) super.mo9483d(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: r */
    public GlideOptions mo9533b(@DrawableRes int i) {
        return (GlideOptions) super.mo9533b(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: j */
    public GlideOptions mo9473e(@Nullable Drawable drawable) {
        return (GlideOptions) super.mo9473e(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: s */
    public GlideOptions mo9503c(@DrawableRes int i) {
        return (GlideOptions) super.mo9503c(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideOptions mo9561a(@Nullable Resources.Theme theme) {
        return (GlideOptions) super.mo9561a(theme);
    }

    @NonNull
    @CheckResult
    /* renamed from: j */
    public GlideOptions mo9478d(boolean z) {
        return (GlideOptions) super.mo9478d(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideOptions mo9474e(int i, int i2) {
        return (GlideOptions) super.mo9474e(i, i2);
    }

    @NonNull
    @CheckResult
    /* renamed from: t */
    public GlideOptions mo9484d(int i) {
        return (GlideOptions) super.mo9484d(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo9555a(@NonNull Key cVar) {
        return (GlideOptions) super.mo9555a(cVar);
    }

    @CheckResult
    /* renamed from: ae */
    public GlideOptions mo9476e() {
        return (GlideOptions) super.clone();
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public <Y> GlideOptions m9601d(@NonNull Option<Y> eVar, @NonNull Y y) {
        return (GlideOptions) super.mo9554a((Option<Option<Y>>) eVar, (Option<Y>) y);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo9548a(@NonNull Class<?> cls) {
        return (GlideOptions) super.mo9548a(cls);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo9560a(@NonNull Bitmap.CompressFormat compressFormat) {
        return (GlideOptions) super.mo9560a(compressFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: u */
    public GlideOptions mo9475e(@IntRange(from = 0, m38905to = 100) int i) {
        return (GlideOptions) super.mo9475e(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo9562a(@IntRange(from = 0) long j) {
        return (GlideOptions) super.mo9562a(j);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo9556a(@NonNull DecodeFormat decodeFormat) {
        return (GlideOptions) super.mo9556a(decodeFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: af */
    public GlideOptions mo9461i() {
        return (GlideOptions) super.mo9461i();
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo9551a(@NonNull DownsampleStrategy downsampleStrategy) {
        return (GlideOptions) super.mo9551a(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: v */
    public GlideOptions mo9471f(@IntRange(from = 0) int i) {
        return (GlideOptions) super.mo9471f(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: ag */
    public GlideOptions mo9458j() {
        return (GlideOptions) super.mo9458j();
    }

    @NonNull
    @CheckResult
    /* renamed from: ah */
    public GlideOptions mo9456k() {
        return (GlideOptions) super.mo9456k();
    }

    @NonNull
    @CheckResult
    /* renamed from: ai */
    public GlideOptions mo9454l() {
        return (GlideOptions) super.mo9454l();
    }

    @NonNull
    @CheckResult
    /* renamed from: aj */
    public GlideOptions mo9452m() {
        return (GlideOptions) super.mo9452m();
    }

    @NonNull
    @CheckResult
    /* renamed from: ak */
    public GlideOptions mo9451n() {
        return (GlideOptions) super.mo9451n();
    }

    @NonNull
    @CheckResult
    /* renamed from: al */
    public GlideOptions mo9450o() {
        return (GlideOptions) super.mo9450o();
    }

    @NonNull
    @CheckResult
    /* renamed from: am */
    public GlideOptions mo9449p() {
        return (GlideOptions) super.mo9449p();
    }

    @NonNull
    @CheckResult
    /* renamed from: an */
    public GlideOptions mo9448q() {
        return (GlideOptions) super.mo9448q();
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public GlideOptions mo9552a(@NonNull Transformation<Bitmap> iVar) {
        return (GlideOptions) super.mo9552a(iVar);
    }

    @NonNull
    @SafeVarargs
    @CheckResult
    /* renamed from: c */
    public final GlideOptions mo9544a(@NonNull Transformation<Bitmap>... iVarArr) {
        return (GlideOptions) super.mo9544a(iVarArr);
    }

    @NonNull
    @Deprecated
    @SafeVarargs
    @CheckResult
    /* renamed from: d */
    public final GlideOptions mo9505b(@NonNull Transformation<Bitmap>... iVarArr) {
        return (GlideOptions) super.mo9505b(iVarArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public GlideOptions mo9519b(@NonNull Transformation<Bitmap> iVar) {
        return (GlideOptions) super.mo9519b(iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public <Y> GlideOptions mo9547a(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar) {
        return (GlideOptions) super.mo9547a(cls, iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public <Y> GlideOptions mo9513b(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar) {
        return (GlideOptions) super.mo9513b(cls, iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: ao */
    public GlideOptions mo9447r() {
        return (GlideOptions) super.mo9447r();
    }

    @NonNull
    @CheckResult
    /* renamed from: ap */
    public GlideOptions mo9446s() {
        return (GlideOptions) super.mo9446s();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideOptions mo9517b(@NonNull BaseRequestOptions<?> aVar) {
        return (GlideOptions) super.mo9517b(aVar);
    }

    @NonNull
    /* renamed from: aq */
    public GlideOptions mo9574t() {
        return (GlideOptions) super.mo9574t();
    }

    @NonNull
    /* renamed from: ar */
    public GlideOptions mo9572u() {
        return (GlideOptions) super.mo9572u();
    }
}
