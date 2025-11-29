package com.tencent.qcloud.tim.uikit.component.picture.imageEngine.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p245b.DiskCacheStrategy;
import com.bumptech.glide.load.p252d.p253a.RoundedCorners;
import com.bumptech.glide.p237e.BaseRequestOptions;
import com.bumptech.glide.p237e.RequestListener;
import com.bumptech.glide.p237e.RequestOptions;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.TUIKit;
import com.tencent.qcloud.tim.uikit.component.picture.imageEngine.ImageEngine;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class GlideEngine implements ImageEngine {
    private static final ExecutorService singleThreadExecutor = Executors.newSingleThreadExecutor();

    @Override // com.tencent.qcloud.tim.uikit.component.picture.imageEngine.ImageEngine
    public boolean supportAnimatedGif() {
        return true;
    }

    public static void loadCornerImage(ImageView imageView, String str, RequestListener gVar, float f) {
        if (f == 0.0f) {
            Glide.m11470b(TUIKit.getAppContext()).m11132a(str).m11402a(DiskCacheStrategy.f13960a).m11377i().m11159a(gVar).m11167a(imageView);
        } else {
            Glide.m11470b(TUIKit.getAppContext()).m11132a(str).m11402a(DiskCacheStrategy.f13960a).m11377i().m11396a((Transformation<Bitmap>) new RoundedCorners((int) f)).m11159a(gVar).m11167a(imageView);
        }
    }

    public static void loadImage(ImageView imageView, String str, RequestListener gVar) {
        Glide.m11470b(TUIKit.getAppContext()).m11132a(str).m11159a((RequestListener<Drawable>) gVar).m11167a(imageView);
    }

    public static void loadProfileImage(ImageView imageView, String str, RequestListener gVar) {
        Glide.m11470b(TUIKit.getAppContext()).m11132a(str).m11159a((RequestListener<Drawable>) gVar).m11161a((BaseRequestOptions<?>) new RequestOptions().m11406a(C4267R.C4268drawable.default_user_icon)).m11167a(imageView);
    }

    public static void clear(ImageView imageView) {
        Glide.m11470b(TUIKit.getAppContext()).m11140a((View) imageView);
    }

    public static void loadImage(ImageView imageView, Uri uri) {
        if (uri != null) {
            Glide.m11470b(TUIKit.getAppContext()).m11141a(uri).m11161a((BaseRequestOptions<?>) new RequestOptions().m11406a(C4267R.C4268drawable.default_user_icon)).m11167a(imageView);
        }
    }

    public static void loadImage(String str, final String str2, final RequestListener<File> gVar) {
        singleThreadExecutor.submit(new Runnable() { // from class: com.tencent.qcloud.tim.uikit.component.picture.imageEngine.impl.GlideEngine.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Glide.m11470b(TUIKit.getAppContext()).m11124i().m11159a(RequestListener.this).m11154a(str2).m11151b().get();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } catch (ExecutionException e2) {
                    e2.printStackTrace();
                }
            }
        });
    }

    public static void loadImage(ImageView imageView, Object obj) {
        if (obj != null) {
            Glide.m11470b(TUIKit.getAppContext()).m11133a(obj).m11161a((BaseRequestOptions<?>) new RequestOptions().m11406a(C4267R.C4268drawable.default_head)).m11167a(imageView);
        }
    }

    public static Bitmap loadBitmap(Object obj, int i) throws InterruptedException, ExecutionException {
        if (obj == null) {
            return null;
        }
        return Glide.m11470b(TUIKit.getAppContext()).m11127f().m11155a(obj).m11161a((BaseRequestOptions<?>) new RequestOptions().m11406a(C4267R.C4268drawable.default_head)).m11169a(i, i).get();
    }

    @Override // com.tencent.qcloud.tim.uikit.component.picture.imageEngine.ImageEngine
    public void loadThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Glide.m11470b(context).m11127f().m11168a(uri).m11161a((BaseRequestOptions<?>) new RequestOptions().m11385c(i, i).m11404a(drawable).m11379g()).m11167a(imageView);
    }

    @Override // com.tencent.qcloud.tim.uikit.component.picture.imageEngine.ImageEngine
    public void loadGifThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Glide.m11470b(context).m11127f().m11168a(uri).m11161a((BaseRequestOptions<?>) new RequestOptions().m11385c(i, i).m11404a(drawable).m11379g()).m11167a(imageView);
    }

    @Override // com.tencent.qcloud.tim.uikit.component.picture.imageEngine.ImageEngine
    public void loadImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Glide.m11470b(context).m11141a(uri).m11161a((BaseRequestOptions<?>) new RequestOptions().m11385c(i, i2).m11403a(Priority.HIGH).m11377i()).m11167a(imageView);
    }

    @Override // com.tencent.qcloud.tim.uikit.component.picture.imageEngine.ImageEngine
    public void loadGifImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Glide.m11470b(context).m11126g().m11168a(uri).m11161a((BaseRequestOptions<?>) new RequestOptions().m11385c(i, i2).m11403a(Priority.HIGH).m11377i()).m11167a(imageView);
    }
}
