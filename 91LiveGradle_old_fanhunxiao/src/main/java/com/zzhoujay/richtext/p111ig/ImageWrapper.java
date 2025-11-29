package com.zzhoujay.richtext.p111ig;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.zzhoujay.richtext.callback.Recyclable;
import com.zzhoujay.richtext.drawable.GifDrawable;
import com.zzhoujay.richtext.exceptions.ImageWrapperMultiSourceException;

/* renamed from: com.zzhoujay.richtext.ig.ImageWrapper */
class ImageWrapper implements Recyclable {
    private final Bitmap bitmap;
    private final GifDrawable gifDrawable;
    private final int height;
    private final int width;

    private ImageWrapper(GifDrawable gifDrawable2, Bitmap bitmap2) {
        this.gifDrawable = gifDrawable2;
        this.bitmap = bitmap2;
        if (gifDrawable2 == null) {
            if (bitmap2 != null) {
                this.height = bitmap2.getHeight();
                this.width = bitmap2.getWidth();
                return;
            }
            throw new ImageWrapperMultiSourceException();
        } else if (bitmap2 == null) {
            this.height = gifDrawable2.getHeight();
            this.width = gifDrawable2.getWidth();
        } else {
            throw new ImageWrapperMultiSourceException();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean isGif() {
        return this.gifDrawable != null;
    }

    /* access modifiers changed from: package-private */
    public GifDrawable getAsGif() {
        return this.gifDrawable;
    }

    /* access modifiers changed from: package-private */
    public Bitmap getAsBitmap() {
        return this.bitmap;
    }

    /* access modifiers changed from: package-private */
    public int getHeight() {
        return this.height;
    }

    /* access modifiers changed from: package-private */
    public int getWidth() {
        return this.width;
    }

    /* access modifiers changed from: package-private */
    public Drawable getDrawable(Resources resources) {
        GifDrawable gifDrawable2 = this.gifDrawable;
        if (gifDrawable2 != null) {
            return gifDrawable2;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, this.bitmap);
        bitmapDrawable.setBounds(0, 0, this.bitmap.getWidth(), this.bitmap.getHeight());
        return bitmapDrawable;
    }

    static ImageWrapper createAsGif(GifDrawable gifDrawable2) {
        return new ImageWrapper(gifDrawable2, null);
    }

    static ImageWrapper createAsBitmap(Bitmap bitmap2) {
        return new ImageWrapper(null, bitmap2);
    }
}
