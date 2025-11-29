package com.slzhibo.library.ui.view.sticker.core.file;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;

public abstract class IMGDecoder {
    private Uri uri;

    public abstract Bitmap decode(BitmapFactory.Options options);

    public IMGDecoder(Uri uri2) {
        this.uri = uri2;
    }

    public Uri getUri() {
        return this.uri;
    }

    public void setUri(Uri uri2) {
        this.uri = uri2;
    }

    public Bitmap decode() {
        return decode(null);
    }
}
