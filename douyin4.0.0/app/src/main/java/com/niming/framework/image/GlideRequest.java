package com.niming.framework.image;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import java.io.File;
import java.net.URL;

/* renamed from: com.niming.framework.image.c */
/* loaded from: classes2.dex */
public class GlideRequest<TranscodeType> extends RequestBuilder<TranscodeType> implements Cloneable {
    @Override // com.bumptech.glide.RequestBuilder
    @NonNull
    @CheckResult
    /* renamed from: a */
    public /* synthetic */ RequestBuilder mo11930a(@NonNull BaseRequestOptions aVar) {
        return m11877c((BaseRequestOptions<?>) aVar);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public /* synthetic */ BaseRequestOptions mo11934a(@NonNull Option eVar, @NonNull Object obj) {
        return m11901b((Option<Option>) eVar, (Option) obj);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public /* synthetic */ BaseRequestOptions mo11932a(@NonNull Transformation iVar) {
        return m11878c((Transformation<Bitmap>) iVar);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public /* synthetic */ BaseRequestOptions mo11928a(@NonNull Class cls) {
        return m11894b((Class<?>) cls);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public /* synthetic */ BaseRequestOptions mo11924a(@NonNull Transformation[] iVarArr) {
        return m11867c((Transformation<Bitmap>[]) iVarArr);
    }

    @Override // com.bumptech.glide.RequestBuilder, com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: b */
    public /* synthetic */ BaseRequestOptions mo11897b(@NonNull BaseRequestOptions aVar) {
        return m11877c((BaseRequestOptions<?>) aVar);
    }

    GlideRequest(@NonNull Class<TranscodeType> cls, @NonNull RequestBuilder<?> hVar) {
        super(cls, hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GlideRequest(@NonNull Glide cVar, @NonNull RequestManager iVar, @NonNull Class<TranscodeType> cls, @NonNull Context context) {
        super(cVar, iVar, cls, context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @NonNull
    @CheckResult
    /* renamed from: W */
    public GlideRequest<File> mo11866d() {
        return new GlideRequest(File.class, this).m11877c((BaseRequestOptions<?>) f13155a);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo11914b(@FloatRange(from = 0.0d, m43839to = 1.0d) float f) {
        return (GlideRequest) super.mo11914b(f);
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public GlideRequest<TranscodeType> mo11926a(boolean z) {
        return (GlideRequest) super.mo11926a(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public GlideRequest<TranscodeType> mo11888b(boolean z) {
        return (GlideRequest) super.mo11888b(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public GlideRequest<TranscodeType> mo11869c(boolean z) {
        return (GlideRequest) super.mo11869c(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo11933a(@NonNull DiskCacheStrategy jVar) {
        return (GlideRequest) super.mo11933a(jVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo11939a(@NonNull Priority priority) {
        return (GlideRequest) super.mo11939a(priority);
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public GlideRequest<TranscodeType> mo11881c(@Nullable Drawable drawable) {
        return (GlideRequest) super.mo11881c(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public GlideRequest<TranscodeType> mo11943a(@DrawableRes int i) {
        return (GlideRequest) super.mo11943a(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public GlideRequest<TranscodeType> mo11863d(@Nullable Drawable drawable) {
        return (GlideRequest) super.mo11863d(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: h */
    public GlideRequest<TranscodeType> mo11913b(@DrawableRes int i) {
        return (GlideRequest) super.mo11913b(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: h */
    public GlideRequest<TranscodeType> mo11853e(@Nullable Drawable drawable) {
        return (GlideRequest) super.mo11853e(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: i */
    public GlideRequest<TranscodeType> mo11883c(@DrawableRes int i) {
        return (GlideRequest) super.mo11883c(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo11941a(@Nullable Resources.Theme theme) {
        return (GlideRequest) super.mo11941a(theme);
    }

    @NonNull
    @CheckResult
    /* renamed from: h */
    public GlideRequest<TranscodeType> mo11858d(boolean z) {
        return (GlideRequest) super.mo11858d(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public GlideRequest<TranscodeType> mo11854e(int i, int i2) {
        return (GlideRequest) super.mo11854e(i, i2);
    }

    @NonNull
    @CheckResult
    /* renamed from: j */
    public GlideRequest<TranscodeType> mo11864d(int i) {
        return (GlideRequest) super.mo11864d(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo11935a(@NonNull AbstractC2119c cVar) {
        return (GlideRequest) super.mo11935a(cVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public <Y> GlideRequest<TranscodeType> m11901b(@NonNull Option<Y> eVar, @NonNull Y y) {
        return (GlideRequest) super.mo11934a((Option<Option<Y>>) eVar, (Option<Y>) y);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> m11894b(@NonNull Class<?> cls) {
        return (GlideRequest) super.mo11928a(cls);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo11940a(@NonNull Bitmap.CompressFormat compressFormat) {
        return (GlideRequest) super.mo11940a(compressFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: k */
    public GlideRequest<TranscodeType> mo11855e(@IntRange(from = 0, m43838to = 100) int i) {
        return (GlideRequest) super.mo11855e(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo11942a(@IntRange(from = 0) long j) {
        return (GlideRequest) super.mo11942a(j);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo11936a(@NonNull DecodeFormat decodeFormat) {
        return (GlideRequest) super.mo11936a(decodeFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: X */
    public GlideRequest<TranscodeType> mo11841i() {
        return (GlideRequest) super.mo11841i();
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo11931a(@NonNull DownsampleStrategy downsampleStrategy) {
        return (GlideRequest) super.mo11931a(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: l */
    public GlideRequest<TranscodeType> mo11851f(@IntRange(from = 0) int i) {
        return (GlideRequest) super.mo11851f(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: Y */
    public GlideRequest<TranscodeType> mo11838j() {
        return (GlideRequest) super.mo11838j();
    }

    @NonNull
    @CheckResult
    /* renamed from: Z */
    public GlideRequest<TranscodeType> mo11836k() {
        return (GlideRequest) super.mo11836k();
    }

    @NonNull
    @CheckResult
    /* renamed from: aa */
    public GlideRequest<TranscodeType> mo11834l() {
        return (GlideRequest) super.mo11834l();
    }

    @NonNull
    @CheckResult
    /* renamed from: ab */
    public GlideRequest<TranscodeType> mo11832m() {
        return (GlideRequest) super.mo11832m();
    }

    @NonNull
    @CheckResult
    /* renamed from: ac */
    public GlideRequest<TranscodeType> mo11831n() {
        return (GlideRequest) super.mo11831n();
    }

    @NonNull
    @CheckResult
    /* renamed from: ad */
    public GlideRequest<TranscodeType> mo11830o() {
        return (GlideRequest) super.mo11830o();
    }

    @NonNull
    @CheckResult
    /* renamed from: ae */
    public GlideRequest<TranscodeType> mo11829p() {
        return (GlideRequest) super.mo11829p();
    }

    @NonNull
    @CheckResult
    /* renamed from: af */
    public GlideRequest<TranscodeType> mo11828q() {
        return (GlideRequest) super.mo11828q();
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> m11878c(@NonNull Transformation<Bitmap> iVar) {
        return (GlideRequest) super.mo11932a(iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> m11867c(@NonNull Transformation<Bitmap>... iVarArr) {
        return (GlideRequest) super.mo11924a(iVarArr);
    }

    @NonNull
    @CheckResult
    @Deprecated
    /* renamed from: d */
    public GlideRequest<TranscodeType> mo11885b(@NonNull Transformation<Bitmap>... iVarArr) {
        return (GlideRequest) super.mo11885b(iVarArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideRequest<TranscodeType> mo11899b(@NonNull Transformation<Bitmap> iVar) {
        return (GlideRequest) super.mo11899b(iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public <Y> GlideRequest<TranscodeType> mo11927a(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar) {
        return (GlideRequest) super.mo11927a(cls, iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public <Y> GlideRequest<TranscodeType> mo11893b(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar) {
        return (GlideRequest) super.mo11893b(cls, iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: ag */
    public GlideRequest<TranscodeType> mo11827r() {
        return (GlideRequest) super.mo11827r();
    }

    @NonNull
    @CheckResult
    /* renamed from: ah */
    public GlideRequest<TranscodeType> mo11826s() {
        return (GlideRequest) super.mo11826s();
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> m11877c(@NonNull BaseRequestOptions<?> aVar) {
        return (GlideRequest) super.mo11930a(aVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo11937a(@NonNull TransitionOptions<?, ? super TranscodeType> jVar) {
        return (GlideRequest) super.mo11937a((TransitionOptions) jVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo11929a(@Nullable RequestListener<TranscodeType> fVar) {
        return (GlideRequest) super.mo11929a((RequestListener) fVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideRequest<TranscodeType> mo11896b(@Nullable RequestListener<TranscodeType> fVar) {
        return (GlideRequest) super.mo11896b((RequestListener) fVar);
    }

    @NonNull
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo11938a(@Nullable RequestBuilder<TranscodeType> hVar) {
        return (GlideRequest) super.mo11938a((RequestBuilder) hVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideRequest<TranscodeType> mo11905b(@Nullable RequestBuilder<TranscodeType> hVar) {
        return (GlideRequest) super.mo11905b((RequestBuilder) hVar);
    }

    @NonNull
    @SafeVarargs
    @CheckResult
    /* renamed from: b */
    public final GlideRequest<TranscodeType> mo11925a(@Nullable RequestBuilder<TranscodeType>... hVarArr) {
        return (GlideRequest) super.mo11925a((RequestBuilder[]) hVarArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideRequest<TranscodeType> mo11944a(float f) {
        return (GlideRequest) super.mo11944a(f);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo11891b(@Nullable Object obj) {
        return (GlideRequest) super.mo11817a(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo11909b(@Nullable Bitmap bitmap) {
        return (GlideRequest) super.mo11825a(bitmap);
    }

    @NonNull
    @CheckResult
    /* renamed from: i */
    public GlideRequest<TranscodeType> mo11908b(@Nullable Drawable drawable) {
        return (GlideRequest) super.mo11824a(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo11890b(@Nullable String str) {
        return (GlideRequest) super.mo11816a(str);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo11907b(@Nullable Uri uri) {
        return (GlideRequest) super.mo11823a(uri);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo11895b(@Nullable File file) {
        return (GlideRequest) super.mo11820a(file);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo11892b(@Nullable @DrawableRes @RawRes Integer num) {
        return (GlideRequest) super.mo11818a(num);
    }

    @CheckResult
    @Deprecated
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo11889b(@Nullable URL url) {
        return (GlideRequest) super.mo11815a(url);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo11887b(@Nullable byte[] bArr) {
        return (GlideRequest) super.mo11814a(bArr);
    }

    @CheckResult
    /* renamed from: ai */
    public GlideRequest<TranscodeType> mo11856e() {
        return (GlideRequest) super.mo11856e();
    }
}
