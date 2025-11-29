package com.gen.mh.webapp_extensions.matisse.engine.impl;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.gen.mh.webapp_extensions.matisse.engine.ImageEngine;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.mh.webappStart.util.MainHandler;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;

public class GlideEngine implements ImageEngine {
    boolean isUseProxy = false;

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public boolean supportAnimatedGif() {
        return true;
    }

    public GlideEngine() {
    }

    public GlideEngine(boolean z) {
        this.isUseProxy = z;
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void init(Application application) {
        if (application != null && this.isUseProxy) {
            Glide.get(application).getRegistry().replace(GlideUrl.class, InputStream.class, new OurLoadFactory());
        }
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Logger.i("glide load::" + uri.getPath());
        RequestOptions requestOptions = new RequestOptions();
        requestOptions.placeholder(drawable).override(i, i).centerCrop();
        Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions) requestOptions).into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadGifThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Logger.i("glide load:" + uri.getPath());
        RequestOptions requestOptions = new RequestOptions();
        requestOptions.placeholder(drawable).override(i, i).centerCrop();
        Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions) requestOptions).into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Logger.i("glide load:" + uri.getPath());
        RequestOptions requestOptions = new RequestOptions();
        requestOptions.override(i, i2).centerCrop().priority(Priority.HIGH).fitCenter();
        Glide.with(context).load(uri).apply((BaseRequestOptions) requestOptions).into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadGifImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Logger.i("glide load:" + uri.getPath());
        RequestOptions requestOptions = new RequestOptions();
        requestOptions.override(i, i2).centerCrop().priority(Priority.HIGH).fitCenter();
        Glide.with(context).asGif().load(uri).apply((BaseRequestOptions) requestOptions).into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, Uri uri) {
        Logger.i("glide load:" + uri.getPath());
        Glide.with(context).load(uri).into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, String str) {
        Logger.i("glide load:" + str);
        Glide.with(context).load(str).into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, File file) {
        Logger.i("glide load:" + file.getPath());
        Glide.with(context).load(file).into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, int i) {
        Glide.with(context).load(Integer.valueOf(i)).into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, String str, final CommonCallBack<Drawable> commonCallBack) {
        Logger.i("glide load:" + str);
        Glide.with(context).load(str).into(new SimpleTarget<Drawable>() {
            /* class com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine.AnonymousClass1 */

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                CommonCallBack commonCallBack;
                if (drawable != null && (commonCallBack = commonCallBack) != null) {
                    commonCallBack.onResult(drawable);
                }
            }
        });
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadImage(Context context, String str, final CommonCallBack<Drawable> commonCallBack) {
        Glide.with(context).load(str).into(new SimpleTarget<Drawable>() {
            /* class com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine.AnonymousClass2 */

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                CommonCallBack commonCallBack;
                if (drawable != null && (commonCallBack = commonCallBack) != null) {
                    commonCallBack.onResult(drawable);
                }
            }
        });
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, String str, final CommonCallBack<byte[]> commonCallBack) {
        Glide.with(context).load(str).into(new SimpleTarget<Drawable>() {
            /* class com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine.AnonymousClass3 */

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                if (drawable != null) {
                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    commonCallBack.onResult(byteArrayOutputStream.toByteArray());
                }
            }
        });
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void download(final Context context, final String str, final CommonCallBack<File> commonCallBack) {
        Logger.i("glide load:" + str);
        MainHandler.getInstance().post(new Runnable() {
            /* class com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine.AnonymousClass4 */

            @SuppressLint({"CheckResult"})
            public void run() {
                Glide.with(context).load(str).downloadOnly(new SimpleTarget<File>() {
                    /* class com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine.AnonymousClass4.AnonymousClass1 */

                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                        onResourceReady((File) obj, (Transition<? super File>) transition);
                    }

                    public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                        if (commonCallBack != null) {
                            commonCallBack.onResult(file);
                        }
                    }
                });
            }
        });
    }
}
