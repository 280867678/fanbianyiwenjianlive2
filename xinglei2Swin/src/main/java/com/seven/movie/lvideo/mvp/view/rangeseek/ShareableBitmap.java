package com.seven.movie.lvideo.mvp.view.rangeseek;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;

public class ShareableBitmap extends AtomicShareable<ShareableBitmap> {
    private final Bitmap data;

    public ShareableBitmap(Recycler<ShareableBitmap> recycler, int i, int i2) {
        super(recycler);
        this.data = Bitmap.createBitmap(i, i2, Config.ARGB_8888);
    }

    public ShareableBitmap(Bitmap bitmap) {
        super(null);
        this.data = bitmap;
    }

    protected void onLastRef() {
        Recycler recycler = this._Recycler;
        if (recycler != null) {
            recycler.recycle(this);
        } else {
            this.data.recycle();
        }
    }

    public Bitmap getData() {
        return this.data;
    }
}
