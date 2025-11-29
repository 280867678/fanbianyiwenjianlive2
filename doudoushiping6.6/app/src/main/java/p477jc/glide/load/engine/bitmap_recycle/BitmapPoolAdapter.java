package p477jc.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0208af;

/* renamed from: jc.glide.load.engine.bitmap_recycle.BitmapPoolAdapter */
/* loaded from: classes.dex */
public class BitmapPoolAdapter implements BitmapPool {
    @Override // p477jc.glide.load.engine.bitmap_recycle.BitmapPool
    public void clearMemory() {
    }

    @Override // p477jc.glide.load.engine.bitmap_recycle.BitmapPool
    public long getMaxSize() {
        return 0L;
    }

    @Override // p477jc.glide.load.engine.bitmap_recycle.BitmapPool
    public void setSizeMultiplier(float f) {
    }

    @Override // p477jc.glide.load.engine.bitmap_recycle.BitmapPool
    public void trimMemory(int i) {
    }

    @Override // p477jc.glide.load.engine.bitmap_recycle.BitmapPool
    public void put(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // p477jc.glide.load.engine.bitmap_recycle.BitmapPool
    @AbstractC0208af
    public Bitmap get(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // p477jc.glide.load.engine.bitmap_recycle.BitmapPool
    @AbstractC0208af
    public Bitmap getDirty(int i, int i2, Bitmap.Config config) {
        return get(i, i2, config);
    }
}
