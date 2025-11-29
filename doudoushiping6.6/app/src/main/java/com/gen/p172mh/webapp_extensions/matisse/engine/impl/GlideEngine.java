package com.gen.p172mh.webapp_extensions.matisse.engine.impl;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.p262mh.webappStart.util.HandlerC8254i;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;

/* renamed from: com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine */
/* loaded from: classes3.dex */
public class GlideEngine implements ImageEngine {
    boolean isUseProxy;

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public boolean supportAnimatedGif() {
        return true;
    }

    public GlideEngine() {
        this.isUseProxy = false;
    }

    public GlideEngine(boolean z) {
        this.isUseProxy = false;
        this.isUseProxy = z;
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void init(Application application) {
        if (application != null && this.isUseProxy) {
            Glide.get(application).getRegistry().replace(GlideUrl.class, InputStream.class, new OurLoadFactory());
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Logger.m51441i("glide load::" + uri.getPath());
        RequestOptions requestOptions = new RequestOptions();
        requestOptions.placeholder(drawable).override(i, i).centerCrop();
        Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadGifThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Logger.m51441i("glide load:" + uri.getPath());
        RequestOptions requestOptions = new RequestOptions();
        requestOptions.placeholder(drawable).override(i, i).centerCrop();
        Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Logger.m51441i("glide load:" + uri.getPath());
        RequestOptions requestOptions = new RequestOptions();
        requestOptions.override(i, i2).centerCrop().priority(Priority.HIGH).fitCenter();
        Glide.with(context).load(uri).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadGifImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Logger.m51441i("glide load:" + uri.getPath());
        RequestOptions requestOptions = new RequestOptions();
        requestOptions.override(i, i2).centerCrop().priority(Priority.HIGH).fitCenter();
        Glide.with(context).asGif().load(uri).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, Uri uri) {
        Logger.m51441i("glide load:" + uri.getPath());
        Glide.with(context).load(uri).into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, String str) {
        Logger.m51441i("glide load:" + str);
        Glide.with(context).load(str).into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, File file) {
        Logger.m51441i("glide load:" + file.getPath());
        Glide.with(context).load(file).into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, int i) {
        Glide.with(context).load(Integer.valueOf(i)).into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, String str, final CommonCallBack<Drawable> commonCallBack) {
        Logger.m51441i("glide load:" + str);
        Glide.with(context).load(str).into((RequestBuilder<Drawable>) new SimpleTarget<Drawable>() { // from class: com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine.1
            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(@AbstractC0208af Drawable drawable, @AbstractC0209ag Transition<? super Drawable> transition) {
                CommonCallBack commonCallBack2;
                if (drawable != null && (commonCallBack2 = commonCallBack) != null) {
                    commonCallBack2.onResult(drawable);
                }
            }
        });
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadImage(Context context, String str, final CommonCallBack<Drawable> commonCallBack) {
        Glide.with(context).load(str).into((RequestBuilder<Drawable>) new SimpleTarget<Drawable>() { // from class: com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine.2
            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(@AbstractC0208af Drawable drawable, @AbstractC0209ag Transition<? super Drawable> transition) {
                CommonCallBack commonCallBack2;
                if (drawable != null && (commonCallBack2 = commonCallBack) != null) {
                    commonCallBack2.onResult(drawable);
                }
            }
        });
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, String str, final CommonCallBack<byte[]> commonCallBack) {
        Glide.with(context).load(str).into((RequestBuilder<Drawable>) new SimpleTarget<Drawable>() { // from class: com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine.3
            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(@AbstractC0208af Drawable drawable, @AbstractC0209ag Transition<? super Drawable> transition) {
                if (drawable != null) {
                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    commonCallBack.onResult(byteArrayOutputStream.toByteArray());
                }
            }
        });
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void download(final Context context, final String str, final CommonCallBack<File> commonCallBack) {
        Logger.m51441i("glide load:" + str);
        HandlerC8254i.m43332a().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine.4
            @Override // java.lang.Runnable
            @SuppressLint({"CheckResult"})
            public void run() {
                Glide.with(context).load(str).downloadOnly(new SimpleTarget<File>() { // from class: com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine.4.1
                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                        onResourceReady((File) obj, (Transition<? super File>) transition);
                    }

                    public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                        if (commonCallBack != null) {
                            commonCallBack.onResult(file);
                        }
                    }
                });
            }
        });
    }
}
