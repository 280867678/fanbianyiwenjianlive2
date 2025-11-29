package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.squareup.picasso.Picasso.LoadedFrom;

class ImageViewAction extends Action<ImageView> {
    Callback callback;

    ImageViewAction(Picasso picasso, ImageView imageView, Request request, int i, int i2, int i3, Drawable drawable, String str, Object obj, Callback callback, boolean z) {
        super(picasso, imageView, request, i, i2, i3, drawable, str, obj, z);
        this.callback = callback;
    }

    public void complete(Bitmap bitmap, LoadedFrom loadedFrom) {
        if (bitmap != null) {
            ImageView imageView = (ImageView) this.target.get();
            if (imageView != null) {
                Picasso picasso = this.picasso;
                Bitmap bitmap2 = bitmap;
                LoadedFrom loadedFrom2 = loadedFrom;
                PicassoDrawable.setBitmap(imageView, picasso.context, bitmap2, loadedFrom2, this.noFade, picasso.indicatorsEnabled);
                bitmap = this.callback;
                if (bitmap != null) {
                    bitmap.onSuccess();
                }
                return;
            }
            return;
        }
        throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", new Object[]{this}));
    }

    public void error(Exception exception) {
        ImageView imageView = (ImageView) this.target.get();
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).stop();
            }
            int i = this.errorResId;
            if (i != 0) {
                imageView.setImageResource(i);
            } else {
                drawable = this.errorDrawable;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            Callback callback = this.callback;
            if (callback != null) {
                callback.onError(exception);
            }
        }
    }

    void cancel() {
        super.cancel();
        if (this.callback != null) {
            this.callback = null;
        }
    }
}
