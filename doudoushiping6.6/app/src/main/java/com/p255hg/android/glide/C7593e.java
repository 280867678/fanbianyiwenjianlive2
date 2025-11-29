package com.p255hg.android.glide;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0212aj;
import android.support.annotation.AbstractC0236j;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.AbstractC0243q;
import android.support.annotation.AbstractC0250x;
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

/* renamed from: com.hg.android.glide.e */
/* loaded from: classes4.dex */
public class C7593e<TranscodeType> extends RequestBuilder<TranscodeType> implements Cloneable {
    @Override // com.bumptech.glide.request.BaseRequestOptions
    @AbstractC0208af
    @AbstractC0236j
    public /* synthetic */ BaseRequestOptions decode(@AbstractC0208af Class cls) {
        return m44424a((Class<?>) cls);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @AbstractC0208af
    @AbstractC0236j
    public /* synthetic */ BaseRequestOptions set(@AbstractC0208af Option option, @AbstractC0208af Object obj) {
        return m44431a((Option<Option>) option, (Option) obj);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @AbstractC0208af
    @AbstractC0236j
    public /* synthetic */ BaseRequestOptions transform(@AbstractC0208af Transformation transformation) {
        return m44430a((Transformation<Bitmap>) transformation);
    }

    @Override // com.bumptech.glide.request.BaseRequestOptions
    @AbstractC0208af
    @AbstractC0236j
    public /* synthetic */ BaseRequestOptions transform(@AbstractC0208af Transformation[] transformationArr) {
        return m44415a((Transformation<Bitmap>[]) transformationArr);
    }

    C7593e(@AbstractC0208af Class<TranscodeType> cls, @AbstractC0208af RequestBuilder<?> requestBuilder) {
        super(cls, requestBuilder);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7593e(@AbstractC0208af Glide glide, @AbstractC0208af RequestManager requestManager, @AbstractC0208af Class<TranscodeType> cls, @AbstractC0208af Context context) {
        super(glide, requestManager, cls, context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<File> getDownloadOnlyRequest() {
        return new C7593e(File.class, this).m44427a((BaseRequestOptions<?>) DOWNLOAD_ONLY_OPTIONS);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> sizeMultiplier(@AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        return (C7593e) super.sizeMultiplier(f);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> useUnlimitedSourceGeneratorsPool(boolean z) {
        return (C7593e) super.useUnlimitedSourceGeneratorsPool(z);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7593e<TranscodeType> useAnimationPool(boolean z) {
        return (C7593e) super.useAnimationPool(z);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public C7593e<TranscodeType> onlyRetrieveFromCache(boolean z) {
        return (C7593e) super.onlyRetrieveFromCache(z);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> diskCacheStrategy(@AbstractC0208af DiskCacheStrategy diskCacheStrategy) {
        return (C7593e) super.diskCacheStrategy(diskCacheStrategy);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> priority(@AbstractC0208af Priority priority) {
        return (C7593e) super.priority(priority);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> placeholder(@AbstractC0209ag Drawable drawable) {
        return (C7593e) super.placeholder(drawable);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> placeholder(@AbstractC0242p int i) {
        return (C7593e) super.placeholder(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7593e<TranscodeType> fallback(@AbstractC0209ag Drawable drawable) {
        return (C7593e) super.fallback(drawable);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7593e<TranscodeType> fallback(@AbstractC0242p int i) {
        return (C7593e) super.fallback(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public C7593e<TranscodeType> error(@AbstractC0209ag Drawable drawable) {
        return (C7593e) super.error(drawable);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public C7593e<TranscodeType> error(@AbstractC0242p int i) {
        return (C7593e) super.error(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> theme(@AbstractC0209ag Resources.Theme theme) {
        return (C7593e) super.theme(theme);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public C7593e<TranscodeType> skipMemoryCache(boolean z) {
        return (C7593e) super.skipMemoryCache(z);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> override(int i, int i2) {
        return (C7593e) super.override(i, i2);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public C7593e<TranscodeType> override(int i) {
        return (C7593e) super.override(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> signature(@AbstractC0208af Key key) {
        return (C7593e) super.signature(key);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public <Y> C7593e<TranscodeType> m44431a(@AbstractC0208af Option<Y> option, @AbstractC0208af Y y) {
        return (C7593e) super.set(option, y);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> m44424a(@AbstractC0208af Class<?> cls) {
        return (C7593e) super.decode(cls);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> encodeFormat(@AbstractC0208af Bitmap.CompressFormat compressFormat) {
        return (C7593e) super.encodeFormat(compressFormat);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: e */
    public C7593e<TranscodeType> encodeQuality(@AbstractC0250x(m72204a = 0, m72203b = 100) int i) {
        return (C7593e) super.encodeQuality(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> frame(@AbstractC0250x(m72204a = 0) long j) {
        return (C7593e) super.frame(j);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> format(@AbstractC0208af DecodeFormat decodeFormat) {
        return (C7593e) super.format(decodeFormat);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7593e<TranscodeType> disallowHardwareConfig() {
        return (C7593e) super.disallowHardwareConfig();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> downsample(@AbstractC0208af DownsampleStrategy downsampleStrategy) {
        return (C7593e) super.downsample(downsampleStrategy);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: f */
    public C7593e<TranscodeType> timeout(@AbstractC0250x(m72204a = 0) int i) {
        return (C7593e) super.timeout(i);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public C7593e<TranscodeType> optionalCenterCrop() {
        return (C7593e) super.optionalCenterCrop();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public C7593e<TranscodeType> centerCrop() {
        return (C7593e) super.centerCrop();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: e */
    public C7593e<TranscodeType> optionalFitCenter() {
        return (C7593e) super.optionalFitCenter();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: f */
    public C7593e<TranscodeType> fitCenter() {
        return (C7593e) super.fitCenter();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: g */
    public C7593e<TranscodeType> optionalCenterInside() {
        return (C7593e) super.optionalCenterInside();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: h */
    public C7593e<TranscodeType> centerInside() {
        return (C7593e) super.centerInside();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: i */
    public C7593e<TranscodeType> optionalCircleCrop() {
        return (C7593e) super.optionalCircleCrop();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: j */
    public C7593e<TranscodeType> circleCrop() {
        return (C7593e) super.circleCrop();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> m44430a(@AbstractC0208af Transformation<Bitmap> transformation) {
        return (C7593e) super.transform(transformation);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> m44415a(@AbstractC0208af Transformation<Bitmap>... transformationArr) {
        return (C7593e) super.transform(transformationArr);
    }

    @AbstractC0208af
    @AbstractC0236j
    @Deprecated
    /* renamed from: b */
    public C7593e<TranscodeType> transforms(@AbstractC0208af Transformation<Bitmap>... transformationArr) {
        return (C7593e) super.transforms(transformationArr);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7593e<TranscodeType> optionalTransform(@AbstractC0208af Transformation<Bitmap> transformation) {
        return (C7593e) super.optionalTransform(transformation);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public <Y> C7593e<TranscodeType> optionalTransform(@AbstractC0208af Class<Y> cls, @AbstractC0208af Transformation<Y> transformation) {
        return (C7593e) super.optionalTransform(cls, transformation);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public <Y> C7593e<TranscodeType> transform(@AbstractC0208af Class<Y> cls, @AbstractC0208af Transformation<Y> transformation) {
        return (C7593e) super.transform(cls, transformation);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: k */
    public C7593e<TranscodeType> dontTransform() {
        return (C7593e) super.dontTransform();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: l */
    public C7593e<TranscodeType> dontAnimate() {
        return (C7593e) super.dontAnimate();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> m44427a(@AbstractC0208af BaseRequestOptions<?> baseRequestOptions) {
        return (C7593e) super.apply(baseRequestOptions);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> transition(@AbstractC0208af TransitionOptions<?, ? super TranscodeType> transitionOptions) {
        return (C7593e) super.transition(transitionOptions);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> listener(@AbstractC0209ag RequestListener<TranscodeType> requestListener) {
        return (C7593e) super.listener(requestListener);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7593e<TranscodeType> addListener(@AbstractC0209ag RequestListener<TranscodeType> requestListener) {
        return (C7593e) super.addListener(requestListener);
    }

    @AbstractC0208af
    /* renamed from: a */
    public C7593e<TranscodeType> error(@AbstractC0209ag RequestBuilder<TranscodeType> requestBuilder) {
        return (C7593e) super.error(requestBuilder);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7593e<TranscodeType> thumbnail(@AbstractC0209ag RequestBuilder<TranscodeType> requestBuilder) {
        return (C7593e) super.thumbnail(requestBuilder);
    }

    @SafeVarargs
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public final C7593e<TranscodeType> thumbnail(@AbstractC0209ag RequestBuilder<TranscodeType>... requestBuilderArr) {
        return (C7593e) super.thumbnail(requestBuilderArr);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7593e<TranscodeType> thumbnail(float f) {
        return (C7593e) super.thumbnail(f);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> load(@AbstractC0209ag Object obj) {
        return (C7593e) super.load(obj);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> load(@AbstractC0209ag Bitmap bitmap) {
        return (C7593e) super.load(bitmap);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public C7593e<TranscodeType> load(@AbstractC0209ag Drawable drawable) {
        return (C7593e) super.load(drawable);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> load(@AbstractC0209ag String str) {
        return (C7593e) super.load(str);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> load(@AbstractC0209ag Uri uri) {
        return (C7593e) super.load(uri);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> load(@AbstractC0209ag File file) {
        return (C7593e) super.load(file);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> load(@AbstractC0209ag @AbstractC0242p @AbstractC0212aj Integer num) {
        return (C7593e) super.load(num);
    }

    @AbstractC0236j
    @Deprecated
    /* renamed from: a */
    public C7593e<TranscodeType> load(@AbstractC0209ag URL url) {
        return (C7593e) super.load(url);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<TranscodeType> load(@AbstractC0209ag byte[] bArr) {
        return (C7593e) super.load(bArr);
    }

    @AbstractC0236j
    /* renamed from: m */
    public C7593e<TranscodeType> clone() {
        return (C7593e) super.clone();
    }
}
