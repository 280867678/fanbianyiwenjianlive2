package p477jc.imui.utils;

import android.graphics.Bitmap;
import android.util.LruCache;

/* renamed from: jc.imui.utils.BitmapCache */
/* loaded from: classes.dex */
public class BitmapCache {
    private static BitmapCache mInstance = new BitmapCache();
    private LruCache<String, Bitmap> mMemoryCache = new LruCache<String, Bitmap>(((int) (Runtime.getRuntime().maxMemory() / 1024)) / 4) { // from class: jc.imui.utils.BitmapCache.1
        /* JADX INFO: Access modifiers changed from: protected */
        public int sizeOf(String str, Bitmap bitmap) {
            return (bitmap.getRowBytes() * bitmap.getHeight()) / 1024;
        }
    };

    private BitmapCache() {
    }

    public static BitmapCache getInstance() {
        return mInstance;
    }

    public void setBitmapCache(String str, Bitmap bitmap) {
        if (getBitmapFromMemCache(str) == null && bitmap != null) {
            this.mMemoryCache.put(str, bitmap);
        }
    }

    public Bitmap getBitmapFromMemCache(String str) {
        if (str == null) {
            return null;
        }
        return this.mMemoryCache.get(str);
    }
}
