package com.p255hg.android.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0212aj;
import android.support.annotation.AbstractC0236j;
import android.support.annotation.AbstractC0242p;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import java.io.File;
import java.net.URL;

/* renamed from: com.hg.android.glide.f */
/* loaded from: classes3.dex */
public class C7594f extends RequestManager {
    @Override // com.bumptech.glide.RequestManager
    @AbstractC0208af
    public /* synthetic */ RequestManager addDefaultRequestListener(RequestListener requestListener) {
        return m44381a((RequestListener<Object>) requestListener);
    }

    public C7594f(@AbstractC0208af Glide glide, @AbstractC0208af Lifecycle lifecycle, @AbstractC0208af RequestManagerTreeNode requestManagerTreeNode, @AbstractC0208af Context context) {
        super(glide, lifecycle, requestManagerTreeNode, context);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public <ResourceType> C7593e<ResourceType> mo44372as(@AbstractC0208af Class<ResourceType> cls) {
        return new C7593e<>(this.glide, this, cls, this.context);
    }

    @AbstractC0208af
    /* renamed from: a */
    public synchronized C7594f applyDefaultRequestOptions(@AbstractC0208af RequestOptions requestOptions) {
        return (C7594f) super.applyDefaultRequestOptions(requestOptions);
    }

    @AbstractC0208af
    /* renamed from: b */
    public synchronized C7594f setDefaultRequestOptions(@AbstractC0208af RequestOptions requestOptions) {
        return (C7594f) super.setDefaultRequestOptions(requestOptions);
    }

    @AbstractC0208af
    /* renamed from: a */
    public C7594f m44381a(RequestListener<Object> requestListener) {
        return (C7594f) super.addDefaultRequestListener(requestListener);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<Bitmap> asBitmap() {
        return (C7593e) super.asBitmap();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7593e<GifDrawable> asGif() {
        return (C7593e) super.asGif();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public C7593e<Drawable> asDrawable() {
        return (C7593e) super.asDrawable();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<Drawable> load2(@AbstractC0209ag Bitmap bitmap) {
        return (C7593e) super.load(bitmap);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<Drawable> load2(@AbstractC0209ag Drawable drawable) {
        return (C7593e) super.load(drawable);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<Drawable> load2(@AbstractC0209ag String str) {
        return (C7593e) super.load(str);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<Drawable> load2(@AbstractC0209ag Uri uri) {
        return (C7593e) super.load(uri);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<Drawable> load2(@AbstractC0209ag File file) {
        return (C7593e) super.load(file);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<Drawable> load2(@AbstractC0209ag @AbstractC0242p @AbstractC0212aj Integer num) {
        return (C7593e) super.load(num);
    }

    @AbstractC0236j
    @Deprecated
    /* renamed from: a */
    public C7593e<Drawable> load2(@AbstractC0209ag URL url) {
        return (C7593e) super.load(url);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<Drawable> load2(@AbstractC0209ag byte[] bArr) {
        return (C7593e) super.load(bArr);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public C7593e<Drawable> load2(@AbstractC0209ag Object obj) {
        return (C7593e) super.load(obj);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public C7593e<File> downloadOnly() {
        return (C7593e) super.downloadOnly();
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public C7593e<File> download(@AbstractC0209ag Object obj) {
        return (C7593e) super.download(obj);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: e */
    public C7593e<File> asFile() {
        return (C7593e) super.asFile();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.RequestManager
    public void setRequestOptions(@AbstractC0208af RequestOptions requestOptions) {
        if (requestOptions instanceof C7592d) {
            super.setRequestOptions(requestOptions);
        } else {
            super.setRequestOptions(new C7592d().apply(requestOptions));
        }
    }
}
