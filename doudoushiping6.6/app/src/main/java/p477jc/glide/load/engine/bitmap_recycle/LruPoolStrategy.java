package p477jc.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.support.annotation.AbstractC0209ag;

/* renamed from: jc.glide.load.engine.bitmap_recycle.LruPoolStrategy */
/* loaded from: classes.dex */
interface LruPoolStrategy {
    @AbstractC0209ag
    Bitmap get(int i, int i2, Bitmap.Config config);

    int getSize(Bitmap bitmap);

    String logBitmap(int i, int i2, Bitmap.Config config);

    String logBitmap(Bitmap bitmap);

    void put(Bitmap bitmap);

    @AbstractC0209ag
    Bitmap removeLast();
}
