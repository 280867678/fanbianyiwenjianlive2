package com.zhihu.matisse.p452b.p453a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.zhihu.matisse.p452b.AbstractC17382a;

/* renamed from: com.zhihu.matisse.b.a.a */
/* loaded from: classes5.dex */
public class C17383a implements AbstractC17382a {
    @Override // com.zhihu.matisse.p452b.AbstractC17382a
    /* renamed from: a */
    public boolean mo18534a() {
        return true;
    }

    @Override // com.zhihu.matisse.p452b.AbstractC17382a
    /* renamed from: a */
    public void mo18532a(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions<?>) new RequestOptions().centerCrop().placeholder(drawable).override(i, i)).into(imageView);
    }

    @Override // com.zhihu.matisse.p452b.AbstractC17382a
    /* renamed from: b */
    public void mo18530b(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Glide.with(context).asGif().load(uri).apply((BaseRequestOptions<?>) new RequestOptions().centerCrop().placeholder(drawable).override(i, i)).into(imageView);
    }

    @Override // com.zhihu.matisse.p452b.AbstractC17382a
    /* renamed from: a */
    public void mo18533a(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Glide.with(context).load(uri).apply((BaseRequestOptions<?>) new RequestOptions().centerCrop().override(i, i2).priority(Priority.HIGH)).into(imageView);
    }

    @Override // com.zhihu.matisse.p452b.AbstractC17382a
    /* renamed from: b */
    public void mo18531b(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Glide.with(context).asGif().load(uri).apply((BaseRequestOptions<?>) new RequestOptions().centerCrop().override(i, i2)).into(imageView);
    }
}
