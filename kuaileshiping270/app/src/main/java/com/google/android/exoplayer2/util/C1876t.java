package com.google.android.exoplayer2.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import java.io.File;
import java.net.URL;

/* renamed from: com.google.android.exoplayer2.util.t */
/* loaded from: classes3.dex */
public class C1876t extends RequestManager {
    public C1876t(@NonNull Glide glide, @NonNull Lifecycle lifecycle, @NonNull RequestManagerTreeNode requestManagerTreeNode, @NonNull Context context) {
        super(glide, lifecycle, requestManagerTreeNode, context);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooO */
    public C1839s<File> downloadOnly() {
        return (C1839s) super.downloadOnly();
    }

    @NonNull
    /* renamed from: OooO00o */
    public C1876t addDefaultRequestListener(RequestListener<Object> requestListener) {
        return (C1876t) super.addDefaultRequestListener(requestListener);
    }

    @NonNull
    /* renamed from: OooO0O0 */
    public synchronized C1876t applyDefaultRequestOptions(@NonNull RequestOptions requestOptions) {
        return (C1876t) super.applyDefaultRequestOptions(requestOptions);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooO0OO */
    public <ResourceType> C1839s<ResourceType> mo954as(@NonNull Class<ResourceType> cls) {
        return new C1839s<>(this.glide, this, cls, this.context);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooO0Oo */
    public C1839s<Bitmap> asBitmap() {
        return (C1839s) super.asBitmap();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooO0o */
    public C1839s<File> asFile() {
        return (C1839s) super.asFile();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooO0o0 */
    public C1839s<Drawable> asDrawable() {
        return (C1839s) super.asDrawable();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooO0oO */
    public C1839s<GifDrawable> asGif() {
        return (C1839s) super.asGif();
    }

    @NonNull
    @CheckResult
    /* renamed from: OooO0oo */
    public C1839s<File> download(@Nullable Object obj) {
        return (C1839s) super.download(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOO0 */
    public C1839s<Drawable> load2(@Nullable Bitmap bitmap) {
        return (C1839s) super.load(bitmap);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOO0O */
    public C1839s<Drawable> load2(@Nullable Drawable drawable) {
        return (C1839s) super.load(drawable);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOO0o */
    public C1839s<Drawable> load2(@Nullable Uri uri) {
        return (C1839s) super.load(uri);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOO */
    public C1839s<Drawable> load2(@Nullable @DrawableRes @RawRes Integer num) {
        return (C1839s) super.load(num);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOO0 */
    public C1839s<Drawable> load2(@Nullable File file) {
        return (C1839s) super.load(file);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOOO */
    public C1839s<Drawable> load2(@Nullable Object obj) {
        return (C1839s) super.load(obj);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOOo */
    public C1839s<Drawable> load2(@Nullable String str) {
        return (C1839s) super.load(str);
    }

    @NonNull
    @CheckResult
    /* renamed from: OooOOo */
    public C1839s<Drawable> load2(@Nullable byte[] bArr) {
        return (C1839s) super.load(bArr);
    }

    @CheckResult
    @Deprecated
    /* renamed from: OooOOo0 */
    public C1839s<Drawable> load2(@Nullable URL url) {
        return (C1839s) super.load(url);
    }

    @NonNull
    /* renamed from: OooOOoo */
    public synchronized C1876t setDefaultRequestOptions(@NonNull RequestOptions requestOptions) {
        return (C1876t) super.setDefaultRequestOptions(requestOptions);
    }

    @Override // com.bumptech.glide.RequestManager
    public void setRequestOptions(@NonNull RequestOptions requestOptions) {
        if (requestOptions instanceof C1803r) {
            super.setRequestOptions(requestOptions);
        } else {
            super.setRequestOptions(new C1803r().apply(requestOptions));
        }
    }
}
