package com.seven.movie.lvideo.mvp.view.rangeseek;

import android.graphics.Bitmap;

/* loaded from: classes14.dex */
public class ShareableBitmap extends AtomicShareable<ShareableBitmap> {
    private final Bitmap data;

    public ShareableBitmap(Recycler<ShareableBitmap> recycler, int i, int i2) {
        super(recycler);
        this.data = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
    }

    public ShareableBitmap(Bitmap bitmap) {
        super(null);
        this.data = bitmap;
    }

    @Override // com.seven.movie.lvideo.mvp.view.rangeseek.AtomicShareable, com.seven.movie.lvideo.mvp.view.rangeseek.AtomicRefCounted
    protected void onLastRef() {
        Recycler<T> recycler = this._Recycler;
        if (recycler != 0) {
            recycler.recycle(this);
        } else {
            this.data.recycle();
        }
    }

    public Bitmap getData() {
        return this.data;
    }
}
