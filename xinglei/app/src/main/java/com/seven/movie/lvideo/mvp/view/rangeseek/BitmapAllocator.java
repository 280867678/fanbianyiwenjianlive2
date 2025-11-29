package com.seven.movie.lvideo.mvp.view.rangeseek;

/* loaded from: classes14.dex */
public class BitmapAllocator implements Allocator<ShareableBitmap> {
    private final int height;
    private final int width;

    public void recycle(ShareableBitmap shareableBitmap) {
    }

    public BitmapAllocator(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    public ShareableBitmap allocate(Recycler<ShareableBitmap> recycler, ShareableBitmap shareableBitmap) {
        if (shareableBitmap == null) {
            return new ShareableBitmap(recycler, this.width, this.height);
        }
        shareableBitmap.reset();
        return shareableBitmap;
    }

    public void release(ShareableBitmap shareableBitmap) {
        shareableBitmap.getData().recycle();
    }
}
