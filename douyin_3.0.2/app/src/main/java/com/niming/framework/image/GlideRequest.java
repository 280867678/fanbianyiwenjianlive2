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
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.Key;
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
    public /* synthetic */ RequestBuilder mo9550a(@NonNull BaseRequestOptions aVar) {
        return m9497c((BaseRequestOptions<?>) aVar);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public /* synthetic */ BaseRequestOptions mo9554a(@NonNull Option eVar, @NonNull Object obj) {
        return m9521b((Option<Option>) eVar, (Option) obj);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public /* synthetic */ BaseRequestOptions mo9552a(@NonNull Transformation iVar) {
        return m9498c((Transformation<Bitmap>) iVar);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public /* synthetic */ BaseRequestOptions mo9548a(@NonNull Class cls) {
        return m9514b((Class<?>) cls);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: a */
    public /* synthetic */ BaseRequestOptions mo9544a(@NonNull Transformation[] iVarArr) {
        return m9487c((Transformation<Bitmap>[]) iVarArr);
    }

    @Override // com.bumptech.glide.RequestBuilder, com.bumptech.glide.request.BaseRequestOptions
    @NonNull
    @CheckResult
    /* renamed from: b */
    public /* synthetic */ BaseRequestOptions mo9517b(@NonNull BaseRequestOptions aVar) {
        return m9497c((BaseRequestOptions<?>) aVar);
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
    public GlideRequest<File> mo9486d() {
        return new GlideRequest(File.class, this).m9497c((BaseRequestOptions<?>) f11411a);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo9534b(@FloatRange(from = 0.0d, m38906to = 1.0d) float f) {
        return (GlideRequest) super.mo9534b(f);
    }

    @NonNull
    @CheckResult
    /* renamed from: e */
    public GlideRequest<TranscodeType> mo9546a(boolean z) {
        return (GlideRequest) super.mo9546a(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public GlideRequest<TranscodeType> mo9508b(boolean z) {
        return (GlideRequest) super.mo9508b(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public GlideRequest<TranscodeType> mo9489c(boolean z) {
        return (GlideRequest) super.mo9489c(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo9553a(@NonNull DiskCacheStrategy jVar) {
        return (GlideRequest) super.mo9553a(jVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo9559a(@NonNull Priority priority) {
        return (GlideRequest) super.mo9559a(priority);
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public GlideRequest<TranscodeType> mo9501c(@Nullable Drawable drawable) {
        return (GlideRequest) super.mo9501c(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public GlideRequest<TranscodeType> mo9563a(@DrawableRes int i) {
        return (GlideRequest) super.mo9563a(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: g */
    public GlideRequest<TranscodeType> mo9483d(@Nullable Drawable drawable) {
        return (GlideRequest) super.mo9483d(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: h */
    public GlideRequest<TranscodeType> mo9533b(@DrawableRes int i) {
        return (GlideRequest) super.mo9533b(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: h */
    public GlideRequest<TranscodeType> mo9473e(@Nullable Drawable drawable) {
        return (GlideRequest) super.mo9473e(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: i */
    public GlideRequest<TranscodeType> mo9503c(@DrawableRes int i) {
        return (GlideRequest) super.mo9503c(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo9561a(@Nullable Resources.Theme theme) {
        return (GlideRequest) super.mo9561a(theme);
    }

    @NonNull
    @CheckResult
    /* renamed from: h */
    public GlideRequest<TranscodeType> mo9478d(boolean z) {
        return (GlideRequest) super.mo9478d(z);
    }

    @NonNull
    @CheckResult
    /* renamed from: f */
    public GlideRequest<TranscodeType> mo9474e(int i, int i2) {
        return (GlideRequest) super.mo9474e(i, i2);
    }

    @NonNull
    @CheckResult
    /* renamed from: j */
    public GlideRequest<TranscodeType> mo9484d(int i) {
        return (GlideRequest) super.mo9484d(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo9555a(@NonNull Key cVar) {
        return (GlideRequest) super.mo9555a(cVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public <Y> GlideRequest<TranscodeType> m9521b(@NonNull Option<Y> eVar, @NonNull Y y) {
        return (GlideRequest) super.mo9554a((Option<Option<Y>>) eVar, (Option<Y>) y);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> m9514b(@NonNull Class<?> cls) {
        return (GlideRequest) super.mo9548a(cls);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo9560a(@NonNull Bitmap.CompressFormat compressFormat) {
        return (GlideRequest) super.mo9560a(compressFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: k */
    public GlideRequest<TranscodeType> mo9475e(@IntRange(from = 0, m38905to = 100) int i) {
        return (GlideRequest) super.mo9475e(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo9562a(@IntRange(from = 0) long j) {
        return (GlideRequest) super.mo9562a(j);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo9556a(@NonNull DecodeFormat decodeFormat) {
        return (GlideRequest) super.mo9556a(decodeFormat);
    }

    @NonNull
    @CheckResult
    /* renamed from: X */
    public GlideRequest<TranscodeType> mo9461i() {
        return (GlideRequest) super.mo9461i();
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo9551a(@NonNull DownsampleStrategy downsampleStrategy) {
        return (GlideRequest) super.mo9551a(downsampleStrategy);
    }

    @NonNull
    @CheckResult
    /* renamed from: l */
    public GlideRequest<TranscodeType> mo9471f(@IntRange(from = 0) int i) {
        return (GlideRequest) super.mo9471f(i);
    }

    @NonNull
    @CheckResult
    /* renamed from: Y */
    public GlideRequest<TranscodeType> mo9458j() {
        return (GlideRequest) super.mo9458j();
    }

    @NonNull
    @CheckResult
    /* renamed from: Z */
    public GlideRequest<TranscodeType> mo9456k() {
        return (GlideRequest) super.mo9456k();
    }

    @NonNull
    @CheckResult
    /* renamed from: aa */
    public GlideRequest<TranscodeType> mo9454l() {
        return (GlideRequest) super.mo9454l();
    }

    @NonNull
    @CheckResult
    /* renamed from: ab */
    public GlideRequest<TranscodeType> mo9452m() {
        return (GlideRequest) super.mo9452m();
    }

    @NonNull
    @CheckResult
    /* renamed from: ac */
    public GlideRequest<TranscodeType> mo9451n() {
        return (GlideRequest) super.mo9451n();
    }

    @NonNull
    @CheckResult
    /* renamed from: ad */
    public GlideRequest<TranscodeType> mo9450o() {
        return (GlideRequest) super.mo9450o();
    }

    @NonNull
    @CheckResult
    /* renamed from: ae */
    public GlideRequest<TranscodeType> mo9449p() {
        return (GlideRequest) super.mo9449p();
    }

    @NonNull
    @CheckResult
    /* renamed from: af */
    public GlideRequest<TranscodeType> mo9448q() {
        return (GlideRequest) super.mo9448q();
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> m9498c(@NonNull Transformation<Bitmap> iVar) {
        return (GlideRequest) super.mo9552a(iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> m9487c(@NonNull Transformation<Bitmap>... iVarArr) {
        return (GlideRequest) super.mo9544a(iVarArr);
    }

    @NonNull
    @CheckResult
    @Deprecated
    /* renamed from: d */
    public GlideRequest<TranscodeType> mo9505b(@NonNull Transformation<Bitmap>... iVarArr) {
        return (GlideRequest) super.mo9505b(iVarArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideRequest<TranscodeType> mo9519b(@NonNull Transformation<Bitmap> iVar) {
        return (GlideRequest) super.mo9519b(iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public <Y> GlideRequest<TranscodeType> mo9547a(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar) {
        return (GlideRequest) super.mo9547a(cls, iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public <Y> GlideRequest<TranscodeType> mo9513b(@NonNull Class<Y> cls, @NonNull Transformation<Y> iVar) {
        return (GlideRequest) super.mo9513b(cls, iVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: ag */
    public GlideRequest<TranscodeType> mo9447r() {
        return (GlideRequest) super.mo9447r();
    }

    @NonNull
    @CheckResult
    /* renamed from: ah */
    public GlideRequest<TranscodeType> mo9446s() {
        return (GlideRequest) super.mo9446s();
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> m9497c(@NonNull BaseRequestOptions<?> aVar) {
        return (GlideRequest) super.mo9550a(aVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: b */
    public GlideRequest<TranscodeType> mo9557a(@NonNull TransitionOptions<?, ? super TranscodeType> jVar) {
        return (GlideRequest) super.mo9557a((TransitionOptions) jVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo9549a(@Nullable RequestListener<TranscodeType> fVar) {
        return (GlideRequest) super.mo9549a((RequestListener) fVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideRequest<TranscodeType> mo9516b(@Nullable RequestListener<TranscodeType> fVar) {
        return (GlideRequest) super.mo9516b((RequestListener) fVar);
    }

    @NonNull
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo9558a(@Nullable RequestBuilder<TranscodeType> hVar) {
        return (GlideRequest) super.mo9558a((RequestBuilder) hVar);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideRequest<TranscodeType> mo9525b(@Nullable RequestBuilder<TranscodeType> hVar) {
        return (GlideRequest) super.mo9525b((RequestBuilder) hVar);
    }

    @NonNull
    @SafeVarargs
    @CheckResult
    /* renamed from: b */
    public final GlideRequest<TranscodeType> mo9545a(@Nullable RequestBuilder<TranscodeType>... hVarArr) {
        return (GlideRequest) super.mo9545a((RequestBuilder[]) hVarArr);
    }

    @NonNull
    @CheckResult
    /* renamed from: d */
    public GlideRequest<TranscodeType> mo9564a(float f) {
        return (GlideRequest) super.mo9564a(f);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo9511b(@Nullable Object obj) {
        return (GlideRequest) super.mo9437a(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo9529b(@Nullable Bitmap bitmap) {
        return (GlideRequest) super.mo9445a(bitmap);
    }

    @NonNull
    @CheckResult
    /* renamed from: i */
    public GlideRequest<TranscodeType> mo9528b(@Nullable Drawable drawable) {
        return (GlideRequest) super.mo9444a(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo9510b(@Nullable String str) {
        return (GlideRequest) super.mo9436a(str);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo9527b(@Nullable Uri uri) {
        return (GlideRequest) super.mo9443a(uri);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo9515b(@Nullable File file) {
        return (GlideRequest) super.mo9440a(file);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo9512b(@Nullable @DrawableRes @RawRes Integer num) {
        return (GlideRequest) super.mo9438a(num);
    }

    @CheckResult
    @Deprecated
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo9509b(@Nullable URL url) {
        return (GlideRequest) super.mo9435a(url);
    }

    @NonNull
    @CheckResult
    /* renamed from: c */
    public GlideRequest<TranscodeType> mo9507b(@Nullable byte[] bArr) {
        return (GlideRequest) super.mo9434a(bArr);
    }

    @CheckResult
    /* renamed from: ai */
    public GlideRequest<TranscodeType> mo9476e() {
        return (GlideRequest) super.mo9476e();
    }
}
