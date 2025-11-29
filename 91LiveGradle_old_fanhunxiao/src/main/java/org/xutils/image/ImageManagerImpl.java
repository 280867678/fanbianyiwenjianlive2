package org.xutils.image;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.io.File;
import org.xutils.C5236x;
import org.xutils.ImageManager;
import org.xutils.common.Callback;

public final class ImageManagerImpl implements ImageManager {
    private static volatile ImageManagerImpl instance;
    private static final Object lock = new Object();

    private ImageManagerImpl() {
    }

    public static void registerInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new ImageManagerImpl();
                }
            }
        }
        C5236x.Ext.setImageManager(instance);
    }

    @Override // org.xutils.ImageManager
    public void bind(final ImageView imageView, final String str) {
        C5236x.task().autoPost(new Runnable(this) {
            /* class org.xutils.image.ImageManagerImpl.RunnableC52321 */

            public void run() {
                ImageLoader.doBind(imageView, str, null, null);
            }
        });
    }

    @Override // org.xutils.ImageManager
    public void bind(final ImageView imageView, final String str, final ImageOptions imageOptions) {
        C5236x.task().autoPost(new Runnable(this) {
            /* class org.xutils.image.ImageManagerImpl.RunnableC52332 */

            public void run() {
                ImageLoader.doBind(imageView, str, imageOptions, null);
            }
        });
    }

    @Override // org.xutils.ImageManager
    public void bind(final ImageView imageView, final String str, final Callback.CommonCallback<Drawable> commonCallback) {
        C5236x.task().autoPost(new Runnable(this) {
            /* class org.xutils.image.ImageManagerImpl.RunnableC52343 */

            public void run() {
                ImageLoader.doBind(imageView, str, null, commonCallback);
            }
        });
    }

    @Override // org.xutils.ImageManager
    public void bind(final ImageView imageView, final String str, final ImageOptions imageOptions, final Callback.CommonCallback<Drawable> commonCallback) {
        C5236x.task().autoPost(new Runnable(this) {
            /* class org.xutils.image.ImageManagerImpl.RunnableC52354 */

            public void run() {
                ImageLoader.doBind(imageView, str, imageOptions, commonCallback);
            }
        });
    }

    @Override // org.xutils.ImageManager
    public Callback.Cancelable loadDrawable(String str, ImageOptions imageOptions, Callback.CommonCallback<Drawable> commonCallback) {
        return ImageLoader.doLoadDrawable(str, imageOptions, commonCallback);
    }

    @Override // org.xutils.ImageManager
    public Callback.Cancelable loadFile(String str, ImageOptions imageOptions, Callback.CacheCallback<File> cacheCallback) {
        return ImageLoader.doLoadFile(str, imageOptions, cacheCallback);
    }

    @Override // org.xutils.ImageManager
    public void clearMemCache() {
        ImageLoader.clearMemCache();
    }

    @Override // org.xutils.ImageManager
    public void clearCacheFiles() {
        ImageLoader.clearCacheFiles();
        ImageDecoder.clearCacheFiles();
    }
}
