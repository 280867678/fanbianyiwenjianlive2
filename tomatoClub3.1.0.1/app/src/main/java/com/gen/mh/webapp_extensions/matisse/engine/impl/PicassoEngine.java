package com.gen.mh.webapp_extensions.matisse.engine.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapp_extensions.matisse.engine.ImageEngine;
import com.gen.mh.webapps.utils.Logger;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URLDecoder;

/* loaded from: classes.dex */
public class PicassoEngine implements ImageEngine {
    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void download(Context context, String str, final a9<File> a9Var) {
        final String decode = URLDecoder.decode(str);
        Logger.e("picasso download " + decode);
        t8.a().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.matisse.engine.impl.PicassoEngine.2
            @Override // java.lang.Runnable
            public void run() {
                Picasso.get().load(Uri.parse(decode)).into(new Target() { // from class: com.gen.mh.webapp_extensions.matisse.engine.impl.PicassoEngine.2.1
                    public void onBitmapFailed(Exception exc, Drawable drawable) {
                        exc.printStackTrace();
                        a9 a9Var2 = a9Var;
                        if (a9Var2 != null) {
                            a9Var2.onFailure(exc);
                        }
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
                        a9 a9Var2 = a9Var;
                        if (a9Var2 != null) {
                            a9Var2.onResult(file);
                        }
                    }

                    public void onPrepareLoad(Drawable drawable) {
                    }
                });
            }
        });
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, int i) {
        Logger.e("picasso load" + i);
        Picasso.get().load(i).into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, Uri uri) {
        Logger.e("picasso load" + uri.getPath());
        Picasso.get().load(uri).into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, File file) {
        Logger.e("picasso load" + file.getPath());
        Picasso.get().load(file).into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, String str) {
        Logger.e("picasso load" + str);
        Picasso.get().load(str).into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(final Context context, ImageView imageView, String str, final a9<Drawable> a9Var) {
        Picasso.get().load(str).into(new Target() { // from class: com.gen.mh.webapp_extensions.matisse.engine.impl.PicassoEngine.1
            public void onBitmapFailed(Exception exc, Drawable drawable) {
                a9 a9Var2 = a9Var;
                if (a9Var2 != null) {
                    a9Var2.onFailure(exc);
                }
            }

            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
                if (bitmap != null) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
                    a9 a9Var2 = a9Var;
                    if (a9Var2 != null) {
                        a9Var2.onResult(bitmapDrawable);
                    }
                }
            }

            public void onPrepareLoad(Drawable drawable) {
            }
        });
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadGifImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Logger.e("picasso load" + uri.getPath());
        loadImage(context, i, i2, imageView, uri);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadGifThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        loadThumbnail(context, i, drawable, imageView, uri);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Logger.e("picasso load" + uri.getPath());
        Picasso.get().load(uri).resize(i, i2).priority(Picasso.Priority.HIGH).centerInside().into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Logger.e("picasso load" + uri.getPath());
        Picasso.get().load(uri).placeholder(drawable).resize(i, i).centerCrop().into(imageView);
    }

    @Override // com.gen.mh.webapp_extensions.matisse.engine.ImageEngine
    public boolean supportAnimatedGif() {
        return false;
    }
}
