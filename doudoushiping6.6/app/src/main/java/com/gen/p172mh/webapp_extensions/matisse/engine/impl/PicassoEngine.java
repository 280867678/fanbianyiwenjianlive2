package com.gen.p172mh.webapp_extensions.matisse.engine.impl;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.p262mh.webappStart.util.HandlerC8254i;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URLDecoder;

/* renamed from: com.gen.mh.webapp_extensions.matisse.engine.impl.PicassoEngine */
/* loaded from: classes4.dex */
public class PicassoEngine implements ImageEngine {
    boolean isUseProxy;

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, String str, CommonCallBack<byte[]> commonCallBack) {
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public boolean supportAnimatedGif() {
        return false;
    }

    public PicassoEngine() {
        this.isUseProxy = false;
    }

    public PicassoEngine(boolean z) {
        this.isUseProxy = false;
        this.isUseProxy = z;
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void init(Application application) {
        if (application != null && this.isUseProxy) {
            Picasso.setSingletonInstance(new Picasso.Builder(application).downloader(new OurDownloader()).build());
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Logger.m51441i("picasso load:" + uri.getPath());
        Picasso.get().load(uri).placeholder(drawable).resize(i, i).centerCrop().into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadGifThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        loadThumbnail(context, i, drawable, imageView, uri);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Logger.m51441i("picasso load:" + uri.getPath());
        Picasso.get().load(uri).resize(i, i2).priority(Picasso.Priority.HIGH).centerInside().into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadGifImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Logger.m51441i("picasso load:" + uri.getPath());
        loadImage(context, i, i2, imageView, uri);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, Uri uri) {
        Logger.m51441i("picasso load:" + uri.getPath());
        Picasso.get().load(uri).into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, String str) {
        Logger.m51441i("picasso load:" + str);
        Picasso.get().load(str).into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, File file) {
        Logger.m51441i("picasso load:" + file.getPath());
        Picasso.get().load(file).into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, int i) {
        Logger.m51441i("picasso load:" + i);
        Picasso.get().load(i).into(imageView);
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(final Context context, ImageView imageView, String str, final CommonCallBack<Drawable> commonCallBack) {
        Logger.m51441i("picasso load:" + str);
        Picasso.get().load(str).into(new Target() { // from class: com.gen.mh.webapp_extensions.matisse.engine.impl.PicassoEngine.1
            public void onPrepareLoad(Drawable drawable) {
            }

            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
                if (bitmap != null) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
                    CommonCallBack commonCallBack2 = commonCallBack;
                    if (commonCallBack2 != null) {
                        commonCallBack2.onResult(bitmapDrawable);
                    }
                }
            }

            public void onBitmapFailed(Exception exc, Drawable drawable) {
                CommonCallBack commonCallBack2 = commonCallBack;
                if (commonCallBack2 != null) {
                    commonCallBack2.onFailure(exc);
                }
            }
        });
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadImage(final Context context, String str, final CommonCallBack<Drawable> commonCallBack) {
        Picasso.get().load(str).into(new Target() { // from class: com.gen.mh.webapp_extensions.matisse.engine.impl.PicassoEngine.2
            public void onPrepareLoad(Drawable drawable) {
            }

            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
                if (bitmap != null) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
                    CommonCallBack commonCallBack2 = commonCallBack;
                    if (commonCallBack2 != null) {
                        commonCallBack2.onResult(bitmapDrawable);
                    }
                }
            }

            public void onBitmapFailed(Exception exc, Drawable drawable) {
                CommonCallBack commonCallBack2 = commonCallBack;
                if (commonCallBack2 != null) {
                    commonCallBack2.onFailure(exc);
                }
            }
        });
    }

    @Override // com.gen.p172mh.webapp_extensions.matisse.engine.ImageEngine
    public void download(Context context, String str, final CommonCallBack<File> commonCallBack) {
        final String decode = URLDecoder.decode(str);
        Logger.m51441i("picasso download " + decode);
        HandlerC8254i.m43332a().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.matisse.engine.impl.PicassoEngine.3
            @Override // java.lang.Runnable
            public void run() {
                Picasso.get().load(Uri.parse(decode)).into(new Target() { // from class: com.gen.mh.webapp_extensions.matisse.engine.impl.PicassoEngine.3.1
                    public void onPrepareLoad(Drawable drawable) {
                    }

                    public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
                        File file = new File(WebApplication.getInstance().getApplication().getFilesDir(), System.currentTimeMillis() + ".png");
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                            fileOutputStream.close();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        if (commonCallBack != null) {
                            commonCallBack.onResult(file);
                        }
                    }

                    public void onBitmapFailed(Exception exc, Drawable drawable) {
                        exc.printStackTrace();
                        if (commonCallBack != null) {
                            commonCallBack.onFailure(exc);
                        }
                    }
                });
            }
        });
    }
}
