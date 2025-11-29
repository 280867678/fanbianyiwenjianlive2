package org.xutils.image;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.io.File;
import org.xutils.C21620x;
import org.xutils.ImageManager;
import org.xutils.common.Callback;

/* loaded from: classes3.dex */
public final class ImageManagerImpl implements ImageManager {

    /* renamed from: a */
    private static final Object f67052a = new Object();

    /* renamed from: b */
    private static volatile ImageManagerImpl f67053b;

    private ImageManagerImpl() {
    }

    public static void registerInstance() {
        if (f67053b == null) {
            synchronized (f67052a) {
                if (f67053b == null) {
                    f67053b = new ImageManagerImpl();
                }
            }
        }
        C21620x.Ext.setImageManager(f67053b);
    }

    @Override // org.xutils.ImageManager
    public void bind(final ImageView imageView, final String str) {
        C21620x.task().autoPost(new Runnable() { // from class: org.xutils.image.ImageManagerImpl.1
            @Override // java.lang.Runnable
            public void run() {
                ImageLoader.m890a(imageView, str, (ImageOptions) null, (Callback.CommonCallback<Drawable>) null);
            }
        });
    }

    @Override // org.xutils.ImageManager
    public void bind(final ImageView imageView, final String str, final ImageOptions imageOptions) {
        C21620x.task().autoPost(new Runnable() { // from class: org.xutils.image.ImageManagerImpl.2
            @Override // java.lang.Runnable
            public void run() {
                ImageLoader.m890a(imageView, str, imageOptions, (Callback.CommonCallback<Drawable>) null);
            }
        });
    }

    @Override // org.xutils.ImageManager
    public void bind(final ImageView imageView, final String str, final Callback.CommonCallback<Drawable> commonCallback) {
        C21620x.task().autoPost(new Runnable() { // from class: org.xutils.image.ImageManagerImpl.3
            @Override // java.lang.Runnable
            public void run() {
                ImageLoader.m890a(imageView, str, (ImageOptions) null, commonCallback);
            }
        });
    }

    @Override // org.xutils.ImageManager
    public void bind(final ImageView imageView, final String str, final ImageOptions imageOptions, final Callback.CommonCallback<Drawable> commonCallback) {
        C21620x.task().autoPost(new Runnable() { // from class: org.xutils.image.ImageManagerImpl.4
            @Override // java.lang.Runnable
            public void run() {
                ImageLoader.m890a(imageView, str, imageOptions, commonCallback);
            }
        });
    }

    @Override // org.xutils.ImageManager
    public Callback.Cancelable loadDrawable(String str, ImageOptions imageOptions, Callback.CommonCallback<Drawable> commonCallback) {
        return ImageLoader.m886a(str, imageOptions, commonCallback);
    }

    @Override // org.xutils.ImageManager
    public Callback.Cancelable loadFile(String str, ImageOptions imageOptions, Callback.CacheCallback<File> cacheCallback) {
        return ImageLoader.m887a(str, imageOptions, cacheCallback);
    }

    @Override // org.xutils.ImageManager
    public void clearMemCache() {
        ImageLoader.m892a();
    }

    @Override // org.xutils.ImageManager
    public void clearCacheFiles() {
        ImageLoader.m883b();
        ImageDecoder.m897a();
    }
}
