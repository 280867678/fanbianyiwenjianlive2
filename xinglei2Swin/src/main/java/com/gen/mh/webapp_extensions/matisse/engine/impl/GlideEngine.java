package com.gen.mh.webapp_extensions.matisse.engine.impl;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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

    private void checkCache(String str) {
    }

    public boolean supportAnimatedGif() {
        return true;
    }

    public GlideEngine(boolean z) {
        this.isUseProxy = z;
    }

    public void init(Application application) {
        if (application != null && this.isUseProxy) {
            Glide.get(application).getRegistry().replace(GlideUrl.class, InputStream.class, new OurLoadFactory());
        }
    }

    public void loadThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("glide load::");
        stringBuilder.append(uri.getPath());
        Logger.i(stringBuilder.toString());
        BaseRequestOptions requestOptions = new RequestOptions();
        ((RequestOptions) ((RequestOptions) requestOptions.placeholder(drawable)).override(i, i)).centerCrop();
        Glide.with(context).asBitmap().load(uri).apply(requestOptions).into(imageView);
    }

    public void loadGifThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("glide load:");
        stringBuilder.append(uri.getPath());
        Logger.i(stringBuilder.toString());
        BaseRequestOptions requestOptions = new RequestOptions();
        ((RequestOptions) ((RequestOptions) requestOptions.placeholder(drawable)).override(i, i)).centerCrop();
        Glide.with(context).asBitmap().load(uri).apply(requestOptions).into(imageView);
    }

    public void loadImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("glide load:");
        stringBuilder.append(uri.getPath());
        Logger.i(stringBuilder.toString());
        BaseRequestOptions requestOptions = new RequestOptions();
        ((RequestOptions) ((RequestOptions) ((RequestOptions) requestOptions.override(i, i2)).centerCrop()).priority(Priority.HIGH)).fitCenter();
        Glide.with(context).load(uri).apply(requestOptions).into(imageView);
    }

    public void loadGifImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("glide load:");
        stringBuilder.append(uri.getPath());
        Logger.i(stringBuilder.toString());
        BaseRequestOptions requestOptions = new RequestOptions();
        ((RequestOptions) ((RequestOptions) ((RequestOptions) requestOptions.override(i, i2)).centerCrop()).priority(Priority.HIGH)).fitCenter();
        Glide.with(context).asGif().load(uri).apply(requestOptions).into(imageView);
    }

    public void load(Context context, ImageView imageView, Uri uri) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("glide load:");
        stringBuilder.append(uri.getPath());
        Logger.i(stringBuilder.toString());
        Glide.with(context).load(uri).into(imageView);
    }

    public void load(Context context, ImageView imageView, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("glide load:");
        stringBuilder.append(str);
        Logger.i(stringBuilder.toString());
        Glide.with(context).load(str).into(imageView);
    }

    public void load(Context context, ImageView imageView, String str, boolean z) {
        if (z) {
            new GlideEngine$1(this, context, str, imageView).start();
        } else {
            load(context, imageView, str);
        }
    }

    public void load(Context context, ImageView imageView, File file) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("glide load:");
        stringBuilder.append(file.getPath());
        Logger.i(stringBuilder.toString());
        Glide.with(context).load(file).into(imageView);
    }

    public void load(Context context, ImageView imageView, int i) {
        Glide.with(context).load(Integer.valueOf(i)).into(imageView);
    }

    public void load(Context context, ImageView imageView, String str, final CommonCallBack<Drawable> commonCallBack) {
        imageView = new StringBuilder();
        imageView.append("glide load:");
        imageView.append(str);
        Logger.i(imageView.toString());
        Glide.with(context).load(str).into(new SimpleTarget<Drawable>() {
            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                if (drawable != null) {
                    transition = commonCallBack;
                    if (transition != null) {
                        transition.onResult(drawable);
                    }
                }
            }
        });
    }

    public void loadImage(Context context, String str, final CommonCallBack<Drawable> commonCallBack) {
        Glide.with(context).load(str).into(new SimpleTarget<Drawable>() {
            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                if (drawable != null) {
                    transition = commonCallBack;
                    if (transition != null) {
                        transition.onResult(drawable);
                    }
                }
            }
        });
    }

    public void loadImage(Context context, String str, CommonCallBack<Drawable> commonCallBack, boolean z) {
        if (z) {
            new GlideEngine$4(this, context, str, commonCallBack).start();
        } else {
            loadImage(context, str, commonCallBack);
        }
    }

    public void load(Context context, String str, final CommonCallBack<byte[]> commonCallBack) {
        Glide.with(context).load(str).into(new SimpleTarget<Drawable>() {
            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                if (drawable != null) {
                    drawable = ((BitmapDrawable) drawable).getBitmap();
                    transition = new ByteArrayOutputStream();
                    drawable.compress(CompressFormat.PNG, 100, transition);
                    commonCallBack.onResult(transition.toByteArray());
                }
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public void download(Context context, String str, final CommonCallBack<File> commonCallBack) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("glide load:");
        stringBuilder.append(str);
        Logger.i(stringBuilder.toString());
        Glide.with(context).load(str).downloadOnly(new SimpleTarget<File>() {
            public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                if (commonCallBack != null) {
                    MainHandler.getInstance().post(new -$$Lambda$GlideEngine$6$3qmXuzWeV3yzuYKPu47uWwAL4UM(commonCallBack, file));
                }
            }
        });
    }

    public void download(Context context, String str, CommonCallBack<File> commonCallBack, boolean z) {
        if (z) {
            new GlideEngine$7(this, context, str, commonCallBack).start();
        } else {
            download(context, str, commonCallBack);
        }
    }
}
