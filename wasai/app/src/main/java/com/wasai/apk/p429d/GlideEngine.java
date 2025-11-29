package com.wasai.apk.p429d;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.zhihu.matisse.engine.ImageEngine;

/* renamed from: com.wasai.apk.d.f */
/* loaded from: classes2.dex */
public class GlideEngine implements ImageEngine {
    @Override // com.zhihu.matisse.engine.ImageEngine
    public boolean supportAnimatedGif() {
        return true;
    }

    @Override // com.zhihu.matisse.engine.ImageEngine
    public void loadThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Glide.m11470b(context).m11127f().m11168a(uri).m11404a(drawable).m11385c(i, i).m11379g().m11167a(imageView);
    }

    @Override // com.zhihu.matisse.engine.ImageEngine
    public void loadGifThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Glide.m11470b(context).m11127f().m11168a(uri).m11404a(drawable).m11385c(i, i).m11379g().m11167a(imageView);
    }

    @Override // com.zhihu.matisse.engine.ImageEngine
    public void loadImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Glide.m11470b(context).m11141a(uri).m11385c(i, i2).m11403a(Priority.HIGH).m11377i().m11167a(imageView);
    }

    @Override // com.zhihu.matisse.engine.ImageEngine
    public void loadGifImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Glide.m11470b(context).m11126g().m11168a(uri).m11385c(i, i2).m11403a(Priority.HIGH).m11167a(imageView);
    }
}
