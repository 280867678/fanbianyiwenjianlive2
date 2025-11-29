package com.gen.mh.webapp_extensions.matisse.engine;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.io.File;

/* loaded from: classes.dex */
public interface ImageEngine {
    void download(Context context, String str, a9<File> a9Var);

    void load(Context context, ImageView imageView, int i);

    void load(Context context, ImageView imageView, Uri uri);

    void load(Context context, ImageView imageView, File file);

    void load(Context context, ImageView imageView, String str);

    void load(Context context, ImageView imageView, String str, a9<Drawable> a9Var);

    void loadGifImage(Context context, int i, int i2, ImageView imageView, Uri uri);

    void loadGifThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri);

    void loadImage(Context context, int i, int i2, ImageView imageView, Uri uri);

    void loadThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri);

    boolean supportAnimatedGif();
}
