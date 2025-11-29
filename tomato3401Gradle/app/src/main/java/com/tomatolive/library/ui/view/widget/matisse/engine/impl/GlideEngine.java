package com.tomatolive.library.ui.view.widget.matisse.engine.impl;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.bumptech.glide.Priority;
import com.tomatolive.library.ui.view.widget.matisse.GlideApp;
import com.tomatolive.library.ui.view.widget.matisse.engine.ImageEngine;

/* loaded from: classes4.dex */
public class GlideEngine implements ImageEngine {
    @Override // com.tomatolive.library.ui.view.widget.matisse.engine.ImageEngine
    public boolean supportAnimatedGif() {
        return true;
    }

    @Override // com.tomatolive.library.ui.view.widget.matisse.engine.ImageEngine
    public void loadThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        GlideApp.with(context).asBitmap().load(uri).placeholder(drawable).override(i, i).centerCrop().into(imageView);
    }

    @Override // com.tomatolive.library.ui.view.widget.matisse.engine.ImageEngine
    public void loadGifThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        GlideApp.with(context).asBitmap().load(uri).placeholder(drawable).override(i, i).centerCrop().into(imageView);
    }

    @Override // com.tomatolive.library.ui.view.widget.matisse.engine.ImageEngine
    public void loadImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        GlideApp.with(context).asBitmap().load(uri).override(i, i2).priority(Priority.HIGH).fitCenter().into(imageView);
    }

    @Override // com.tomatolive.library.ui.view.widget.matisse.engine.ImageEngine
    public void loadGifImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        GlideApp.with(context).asGif().load(uri).override(i, i2).priority(Priority.HIGH).into(imageView);
    }
}
