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
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.DecodeFormat;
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
    private static GlideOptions f28770a;

    /* renamed from: b */
    private static GlideOptions f28771b;

    /* renamed from: c */
    private static GlideOptions f28772c;

    /* renamed from: d */
    private static GlideOptions f28773d;

    /* renamed from: e */
    private static GlideOptions f28774e;

    /* renamed from: f */
    private static GlideOptions f28775f;

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public /* synthetic */ RequestOptions mo11934a(@NonNull Option eVar, @NonNull Object obj) {
        return m11981d((Option<Option>) eVar, (Option) obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m12000c(@FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        return new GlideOptions().mo11914b(f);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m11992c(@NonNull DiskCacheStrategy jVar) {
        return new GlideOptions().mo11933a(jVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m11996c(@NonNull Priority priority) {
        return new GlideOptions().mo11939a(priority);
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public static GlideOptions m11973f(@Nullable Drawable drawable) {
        return new GlideOptions().mo11881c(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: l */
    public static GlideOptions m11962l(@DrawableRes int i) {
        return new GlideOptions().mo11943a(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public static GlideOptions m11970g(@Nullable Drawable drawable) {
        return new GlideOptions().mo11853e(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: m */
    public static GlideOptions m11961m(@DrawableRes int i) {
        return new GlideOptions().mo11883c(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public static GlideOptions m11971f(boolean z) {
        return new GlideOptions().mo11858d(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public static GlideOptions m12002b(int i, int i2) {
        return new GlideOptions().mo11854e(i, i2);
    }

    @NonNull
    @CheckResult
    /* renamed from: n */
    public static GlideOptions m11960n(int i) {
        return new GlideOptions().mo11864d(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m11994c(@NonNull AbstractC2119c cVar) {
        return new GlideOptions().mo11935a(cVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: Y */
    public static GlideOptions m12023Y() {
        if (f28770a == null) {
            f28770a = new GlideOptions().mo11832m().mo11952u();
        }
        return f28770a;
    }

    @NonNull
    @CheckResult
    /* renamed from: Z */
    public static GlideOptions m12022Z() {
        if (f28771b == null) {
            f28771b = new GlideOptions().mo11830o().mo11952u();
        }
        return f28771b;
    }

    @NonNull
    @CheckResult
    /* renamed from: aa */
    public static GlideOptions m12020aa() {
        if (f28772c == null) {
            f28772c = new GlideOptions().mo11836k().mo11952u();
        }
        return f28772c;
    }

    @NonNull
    @CheckResult
    /* renamed from: ab */
    public static GlideOptions m12019ab() {
        if (f28773d == null) {
            f28773d = new GlideOptions().mo11828q().mo11952u();
        }
        return f28773d;
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public static GlideOptions m11979d(@NonNull Transformation<Bitmap> iVar) {
        return new GlideOptions().mo11932a(iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: ac */
    public static GlideOptions m12018ac() {
        if (f28774e == null) {
            f28774e = new GlideOptions().mo11827r().mo11952u();
        }
        return f28774e;
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static <T> GlideOptions m11993c(@NonNull Option<T> eVar, @NonNull T t) {
        return new GlideOptions().m11981d((Option<Option<T>>) eVar, (Option<T>) t);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m11990c(@NonNull Class<?> cls) {
        return new GlideOptions().mo11928a(cls);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m11995c(@NonNull DecodeFormat decodeFormat) {
        return new GlideOptions().mo11936a(decodeFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m11998c(@IntRange(from = 0) long j) {
        return new GlideOptions().mo11942a(j);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m11991c(@NonNull DownsampleStrategy downsampleStrategy) {
        return new GlideOptions().mo11931a(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: o */
    public static GlideOptions m11959o(@IntRange(from = 0) int i) {
        return new GlideOptions().mo11851f(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: p */
    public static GlideOptions m11958p(@IntRange(from = 0, m43838to = 100) int i) {
        return new GlideOptions().mo11855e(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public static GlideOptions m11997c(@NonNull Bitmap.CompressFormat compressFormat) {
        return new GlideOptions().mo11940a(compressFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: ad */
    public static GlideOptions m12017ad() {
        if (f28775f == null) {
            f28775f = new GlideOptions().mo11826s().mo11952u();
        }
        return f28775f;
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo11914b(@FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        return (GlideOptions) super.mo11914b(f);
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public GlideOptions mo11926a(boolean z) {
        return (GlideOptions) super.mo11926a(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: h */
    public GlideOptions mo11888b(boolean z) {
        return (GlideOptions) super.mo11888b(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: i */
    public GlideOptions mo11869c(boolean z) {
        return (GlideOptions) super.mo11869c(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo11933a(@NonNull DiskCacheStrategy jVar) {
        return (GlideOptions) super.mo11933a(jVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo11939a(@NonNull Priority priority) {
        return (GlideOptions) super.mo11939a(priority);
    }

    @NonNull
    @CheckResult
    /* renamed from: h */
    public GlideOptions mo11881c(@Nullable Drawable drawable) {
        return (GlideOptions) super.mo11881c(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: q */
    public GlideOptions mo11943a(@DrawableRes int i) {
        return (GlideOptions) super.mo11943a(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: i */
    public GlideOptions mo11863d(@Nullable Drawable drawable) {
        return (GlideOptions) super.mo11863d(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: r */
    public GlideOptions mo11913b(@DrawableRes int i) {
        return (GlideOptions) super.mo11913b(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: j */
    public GlideOptions mo11853e(@Nullable Drawable drawable) {
        return (GlideOptions) super.mo11853e(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: s */
    public GlideOptions mo11883c(@DrawableRes int i) {
        return (GlideOptions) super.mo11883c(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideOptions mo11941a(@Nullable Resources.Theme theme) {
        return (GlideOptions) super.mo11941a(theme);
    }

    @NonNull
    @CheckResult
    /* renamed from: j */
    public GlideOptions mo11858d(boolean z) {
        return (GlideOptions) super.mo11858d(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideOptions mo11854e(int i, int i2) {
        return (GlideOptions) super.mo11854e(i, i2);
    }

    @NonNull
    @CheckResult
    /* renamed from: t */
    public GlideOptions mo11864d(int i) {
        return (GlideOptions) super.mo11864d(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo11935a(@NonNull AbstractC2119c cVar) {
        return (GlideOptions) super.mo11935a(cVar);
    }

    @CheckResult
    /* renamed from: ae */
    public GlideOptions mo11856e() {
        return (GlideOptions) super.clone();
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public <Y> GlideOptions m11981d(@NonNull Option<Y> eVar, @NonNull Y y) {
        return (GlideOptions) super.mo11934a((Option<Option<Y>>) eVar, (Option<Y>) y);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo11928a(@NonNull Class<?> cls) {
        return (GlideOptions) super.mo11928a(cls);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo11940a(@NonNull Bitmap.CompressFormat compressFormat) {
        return (GlideOptions) super.mo11940a(compressFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: u */
    public GlideOptions mo11855e(@IntRange(from = 0, m43838to = 100) int i) {
        return (GlideOptions) super.mo11855e(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo11942a(@IntRange(from = 0) long j) {
        return (GlideOptions) super.mo11942a(j);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo11936a(@NonNull DecodeFormat decodeFormat) {
        return (GlideOptions) super.mo11936a(decodeFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: af */
    public GlideOptions mo11841i() {
        return (GlideOptions) super.mo11841i();
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideOptions mo11931a(@NonNull DownsampleStrategy downsampleStrategy) {
        return (GlideOptions) super.mo11931a(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: v */
    public GlideOptions mo11851f(@IntRange(from = 0) int i) {
        return (GlideOptions) super.mo11851f(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: ag */
    public GlideOptions mo11838j() {
        return (GlideOptions) super.mo11838j();
    }

    @NonNull
    @CheckResult
    /* renamed from: ah */
    public GlideOptions mo11836k() {
        return (GlideOptions) super.mo11836k();
    }

    @NonNull
    @CheckResult
    /* renamed from: ai */
    public GlideOptions mo11834l() {
        return (GlideOptions) super.mo11834l();
    }

    @NonNull
    @CheckResult
    /* renamed from: aj */
    public GlideOptions mo11832m() {
        return (GlideOptions) super.mo11832m();
    }

    @NonNull
    @CheckResult
    /* renamed from: ak */
    public GlideOptions mo11831n() {
        return (GlideOptions) super.mo11831n();
    }

    @NonNull
    @CheckResult
    /* renamed from: al */
    public GlideOptions mo11830o() {
        return (GlideOptions) super.mo11830o();
    }

    @NonNull
    @CheckResult
    /* renamed from: am */
    public GlideOptions mo11829p() {
        return (GlideOptions) super.mo11829p();
    }

    @NonNull
    @CheckResult
    /* renamed from: an */
    public GlideOptions mo11828q() {
        return (GlideOptions) super.mo11828q();
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public GlideOptions mo11932a(@NonNull Transformation<Bitmap> iVar) {
        return (GlideOptions) super.mo11932a(iVar);
    }

    @NonNull
    @SafeVarargs
    @CheckResult
    /* renamed from: c */
    public final GlideOptions mo11924a(@NonNull Transformation<Bitmap>... iVarArr) {
        return (GlideOptions) super.mo11924a(iVarArr);
    }

    @NonNull
    @Deprecated
    @SafeVarargs
    @CheckResult
    /* renamed from: d */
    public final GlideOptions mo11885b(@NonNull Transformation<Bitmap>... iVarArr) {
        return (GlideOptions) super.mo11885b(iVarArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public GlideOptions mo11899b(@NonNull Transformation<Bitmap> iVar) {
        return (GlideOptions) super.mo11899b(iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public <Y> GlideOptions mo11927a(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar) {
        return (GlideOptions) super.mo11927a(cls, iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public <Y> GlideOptions mo11893b(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar) {
        return (GlideOptions) super.mo11893b(cls, iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: ao */
    public GlideOptions mo11827r() {
        return (GlideOptions) super.mo11827r();
    }

    @NonNull
    @CheckResult
    /* renamed from: ap */
    public GlideOptions mo11826s() {
        return (GlideOptions) super.mo11826s();
    }

    @NonNull
    @CheckResult
    /* renamed from: a */
    public GlideOptions mo11897b(@NonNull BaseRequestOptions<?> aVar) {
        return (GlideOptions) super.mo11897b(aVar);
    }

    @NonNull
    /* renamed from: aq */
    public GlideOptions mo11954t() {
        return (GlideOptions) super.mo11954t();
    }

    @NonNull
    /* renamed from: ar */
    public GlideOptions mo11952u() {
        return (GlideOptions) super.mo11952u();
    }
}
