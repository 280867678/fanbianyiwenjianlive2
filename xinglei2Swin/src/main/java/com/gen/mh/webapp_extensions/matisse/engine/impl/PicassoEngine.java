package com.gen.mh.webapp_extensions.matisse.engine.impl;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapp_extensions.matisse.engine.ImageEngine;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.mh.webappStart.util.MainHandler;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Picasso.Builder;
import com.squareup.picasso.Picasso.LoadedFrom;
import com.squareup.picasso.Picasso.Priority;
import com.squareup.picasso.Target;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URLDecoder;

public class PicassoEngine implements ImageEngine {
    boolean isUseProxy = false;

    public void load(Context context, String str, CommonCallBack<byte[]> commonCallBack) {
    }

    public boolean supportAnimatedGif() {
        return false;
    }

    public PicassoEngine(boolean z) {
        this.isUseProxy = z;
    }

    public void init(Application application) {
        if (application != null && this.isUseProxy) {
            Picasso.setSingletonInstance(new Builder(application).downloader(new OurDownloader()).build());
        }
    }

    public void loadThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        context = new StringBuilder();
        context.append("picasso load:");
        context.append(uri.getPath());
        Logger.i(context.toString());
        Picasso.get().load(uri).placeholder(drawable).resize(i, i).centerCrop().into(imageView);
    }

    public void loadGifThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        loadThumbnail(context, i, drawable, imageView, uri);
    }

    public void loadImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        context = new StringBuilder();
        context.append("picasso load:");
        context.append(uri.getPath());
        Logger.i(context.toString());
        Picasso.get().load(uri).resize(i, i2).priority(Priority.HIGH).centerInside().into(imageView);
    }

    public void loadGifImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("picasso load:");
        stringBuilder.append(uri.getPath());
        Logger.i(stringBuilder.toString());
        loadImage(context, i, i2, imageView, uri);
    }

    public void load(Context context, ImageView imageView, Uri uri) {
        context = new StringBuilder();
        context.append("picasso load:");
        context.append(uri.getPath());
        Logger.i(context.toString());
        Picasso.get().load(uri).into(imageView);
    }

    public void load(Context context, ImageView imageView, String str) {
        context = new StringBuilder();
        context.append("picasso load:");
        context.append(str);
        Logger.i(context.toString());
        Picasso.get().load(str).into(imageView);
    }

    public void load(Context context, ImageView imageView, String str, boolean z) {
        if (z) {
            new PicassoEngine$1(this, context, str, imageView).start();
        } else {
            load(context, imageView, str);
        }
    }

    public void load(Context context, ImageView imageView, File file) {
        context = new StringBuilder();
        context.append("picasso load:");
        context.append(file.getPath());
        Logger.i(context.toString());
        Picasso.get().load(file).into(imageView);
    }

    public void load(Context context, ImageView imageView, int i) {
        context = new StringBuilder();
        context.append("picasso load:");
        context.append(i);
        Logger.i(context.toString());
        Picasso.get().load(i).into(imageView);
    }

    public void load(final Context context, ImageView imageView, String str, final CommonCallBack<Drawable> commonCallBack) {
        imageView = new StringBuilder();
        imageView.append("picasso load:");
        imageView.append(str);
        Logger.i(imageView.toString());
        Picasso.get().load(str).into(new Target() {
            public void onPrepareLoad(Drawable drawable) {
            }

            public void onBitmapLoaded(Bitmap bitmap, LoadedFrom loadedFrom) {
                if (bitmap != null) {
                    loadedFrom = new BitmapDrawable(context.getResources(), bitmap);
                    bitmap = commonCallBack;
                    if (bitmap != null) {
                        bitmap.onResult(loadedFrom);
                    }
                }
            }

            public void onBitmapFailed(Exception exception, Drawable drawable) {
                drawable = commonCallBack;
                if (drawable != null) {
                    drawable.onFailure(exception);
                }
            }
        });
    }

    public void loadImage(final Context context, String str, final CommonCallBack<Drawable> commonCallBack) {
        Picasso.get().load(str).into(new Target() {
            public void onPrepareLoad(Drawable drawable) {
            }

            public void onBitmapLoaded(Bitmap bitmap, LoadedFrom loadedFrom) {
                if (bitmap != null) {
                    loadedFrom = new BitmapDrawable(context.getResources(), bitmap);
                    bitmap = commonCallBack;
                    if (bitmap != null) {
                        bitmap.onResult(loadedFrom);
                    }
                }
            }

            public void onBitmapFailed(Exception exception, Drawable drawable) {
                drawable = commonCallBack;
                if (drawable != null) {
                    drawable.onFailure(exception);
                }
            }
        });
    }

    public void loadImage(Context context, String str, CommonCallBack<Drawable> commonCallBack, boolean z) {
        if (z) {
            new PicassoEngine$4(this, context, str, commonCallBack).start();
        } else {
            loadImage(context, str, commonCallBack);
        }
    }

    public void download(Context context, String str, final CommonCallBack<File> commonCallBack) {
        context = URLDecoder.decode(str);
        str = new StringBuilder();
        str.append("picasso download ");
        str.append(context);
        Logger.i(str.toString());
        Picasso.get().load(Uri.parse(context)).into(new Target() {
            public void onPrepareLoad(Drawable drawable) {
            }

            public void onBitmapLoaded(Bitmap bitmap, LoadedFrom loadedFrom) {
                loadedFrom = new StringBuilder();
                loadedFrom.append(System.currentTimeMillis());
                loadedFrom.append(".png");
                File file = new File(WebApplication.getInstance().getApplication().getFilesDir(), loadedFrom.toString());
                try {
                    loadedFrom = new FileOutputStream(file);
                    bitmap.compress(CompressFormat.PNG, 100, loadedFrom);
                    loadedFrom.close();
                } catch (Bitmap bitmap2) {
                    bitmap2.printStackTrace();
                }
                if (commonCallBack != null) {
                    MainHandler.getInstance().post(new -$$Lambda$PicassoEngine$5$xFJH--RmtGY0yQUVOnzexRf_d9c(commonCallBack, file));
                }
            }

            public void onBitmapFailed(Exception exception, Drawable drawable) {
                exception.printStackTrace();
                if (commonCallBack != null) {
                    MainHandler.getInstance().post(new -$$Lambda$PicassoEngine$5$ARl495mB4PoiG2p2Sulm9OlHBb4(commonCallBack, exception));
                }
            }
        });
    }

    public void download(Context context, String str, CommonCallBack<File> commonCallBack, boolean z) {
        if (z) {
            new PicassoEngine$6(this, context, str, commonCallBack).start();
        } else {
            download(context, str, commonCallBack);
        }
    }
}
