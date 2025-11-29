package com.zzhoujay.richtext.p111ig;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import com.zzhoujay.richtext.CacheType;
import com.zzhoujay.richtext.ImageHolder;
import com.zzhoujay.richtext.R$id;
import com.zzhoujay.richtext.RichTextConfig;
import com.zzhoujay.richtext.cache.BitmapPool;
import com.zzhoujay.richtext.callback.ImageGetter;
import com.zzhoujay.richtext.callback.ImageLoadNotify;
import com.zzhoujay.richtext.drawable.DrawableSizeHolder;
import com.zzhoujay.richtext.drawable.DrawableWrapper;
import com.zzhoujay.richtext.ext.Base64;
import com.zzhoujay.richtext.ext.TextKit;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.zzhoujay.richtext.ig.DefaultImageGetter */
public class DefaultImageGetter implements ImageGetter, ImageLoadNotify {
    private static final int TASK_TAG = R$id.zhou_default_image_tag_id;
    private int loadedCount = 0;
    private ImageLoadNotify notify;
    private final WeakHashMap<ImageLoader, Cancelable> taskMap = new WeakHashMap<>();
    private final HashSet<Cancelable> tasks = new HashSet<>();

    /* access modifiers changed from: private */
    /* renamed from: com.zzhoujay.richtext.ig.DefaultImageGetter$ExecutorServiceHolder */
    public static class ExecutorServiceHolder {
        private static final ExecutorService EXECUTOR_SERVICE = Executors.newCachedThreadPool();
    }

    private void checkTarget(TextView textView) {
        synchronized (DefaultImageGetter.class) {
            HashSet<Cancelable> hashSet = (HashSet) textView.getTag(TASK_TAG);
            if (hashSet != null) {
                if (hashSet != this.tasks) {
                    HashSet hashSet2 = new HashSet(hashSet);
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        ((Cancelable) it.next()).cancel();
                    }
                    hashSet2.clear();
                    hashSet.clear();
                } else {
                    return;
                }
            }
            textView.setTag(TASK_TAG, this.tasks);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.zzhoujay.richtext.ig.DefaultImageGetter, com.zzhoujay.richtext.callback.ImageLoadNotify] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.zzhoujay.richtext.ig.CallbackImageLoader] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.zzhoujay.richtext.ig.ImageDownloaderManager] */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.zzhoujay.richtext.ig.LocalFileImageLoader, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.zzhoujay.richtext.ig.Base64ImageLoader, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.concurrent.ExecutorService] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x008d A[SYNTHETIC, Splitter:B:17:0x008d] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0131  */
    /* JADX WARNING: Unknown variable types count: 6 */
    @Override // com.zzhoujay.richtext.callback.DrawableGetter
    public Drawable getDrawable(ImageHolder imageHolder, RichTextConfig richTextConfig, TextView textView) {
        Cancelable cancelable;
        AssetsImageLoader assetsImageLoader;
        Cancelable cancelable2;
        AssetsImageLoader assetsImageLoader2;
        Exception exc;
        AssetsImageLoader assetsImageLoader3;
        checkTarget(textView);
        BitmapPool pool = BitmapPool.getPool();
        String key = imageHolder.getKey();
        DrawableSizeHolder sizeHolder = pool.getSizeHolder(key);
        Bitmap bitmap = pool.getBitmap(key);
        DrawableWrapper drawableWrapper = (richTextConfig.cacheType.intValue() <= CacheType.none.intValue() || sizeHolder == null) ? new DrawableWrapper(imageHolder) : new DrawableWrapper(sizeHolder);
        boolean hasBitmapLocalCache = pool.hasBitmapLocalCache(key);
        InputStreamImageLoader inputStreamImageLoader = null;
        try {
            if (richTextConfig.cacheType.intValue() > CacheType.layout.intValue()) {
                if (bitmap != null) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getResources(), bitmap);
                    bitmapDrawable.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    drawableWrapper.setDrawable(bitmapDrawable);
                    drawableWrapper.calculate();
                    return drawableWrapper;
                } else if (hasBitmapLocalCache) {
                    InputStreamImageLoader inputStreamImageLoader2 = new InputStreamImageLoader(imageHolder, richTextConfig, textView, drawableWrapper, this, pool.readBitmapFromTemp(key));
                    inputStreamImageLoader = inputStreamImageLoader2;
                    cancelable2 = new FutureCancelableWrapper(getExecutorService().submit(inputStreamImageLoader2));
                    if (inputStreamImageLoader != null) {
                        try {
                            if (Base64.isBase64(imageHolder.getSource())) {
                                ?? base64ImageLoader = new Base64ImageLoader(imageHolder, richTextConfig, textView, drawableWrapper, this);
                                cancelable = new FutureCancelableWrapper(getExecutorService().submit(base64ImageLoader));
                                assetsImageLoader = base64ImageLoader;
                            } else if (TextKit.isAssetPath(imageHolder.getSource())) {
                                AssetsImageLoader assetsImageLoader4 = new AssetsImageLoader(imageHolder, richTextConfig, textView, drawableWrapper, this);
                                cancelable = new FutureCancelableWrapper(getExecutorService().submit(assetsImageLoader4));
                                assetsImageLoader = assetsImageLoader4;
                            } else if (TextKit.isLocalPath(imageHolder.getSource())) {
                                ?? localFileImageLoader = new LocalFileImageLoader(imageHolder, richTextConfig, textView, drawableWrapper, this);
                                cancelable = new FutureCancelableWrapper(getExecutorService().submit(localFileImageLoader));
                                assetsImageLoader = localFileImageLoader;
                            } else {
                                ?? callbackImageLoader = new CallbackImageLoader(imageHolder, richTextConfig, textView, drawableWrapper, this);
                                cancelable2 = ImageDownloaderManager.getImageDownloaderManager().addTask(imageHolder, richTextConfig.imageDownloader, callbackImageLoader);
                                assetsImageLoader2 = callbackImageLoader;
                                cancelable = cancelable2;
                                assetsImageLoader = assetsImageLoader2;
                            }
                        } catch (Exception e) {
                            exc = e;
                            assetsImageLoader3 = inputStreamImageLoader;
                            errorHandle(imageHolder, richTextConfig, textView, drawableWrapper, exc);
                            assetsImageLoader2 = assetsImageLoader3;
                            cancelable = cancelable2;
                            assetsImageLoader = assetsImageLoader2;
                            checkTarget(textView);
                            if (cancelable != null) {
                            }
                            return drawableWrapper;
                        }
                    } else {
                        cancelable = cancelable2;
                        assetsImageLoader = inputStreamImageLoader;
                    }
                    checkTarget(textView);
                    if (cancelable != null) {
                        addTask(cancelable, assetsImageLoader);
                    }
                    return drawableWrapper;
                }
            }
            cancelable2 = null;
            if (inputStreamImageLoader != null) {
            }
        } catch (Exception e2) {
            exc = e2;
            assetsImageLoader3 = null;
            cancelable2 = null;
            errorHandle(imageHolder, richTextConfig, textView, drawableWrapper, exc);
            assetsImageLoader2 = assetsImageLoader3;
            cancelable = cancelable2;
            assetsImageLoader = assetsImageLoader2;
            checkTarget(textView);
            if (cancelable != null) {
            }
            return drawableWrapper;
        }
        checkTarget(textView);
        if (cancelable != null) {
        }
        return drawableWrapper;
    }

    private void errorHandle(ImageHolder imageHolder, RichTextConfig richTextConfig, TextView textView, DrawableWrapper drawableWrapper, Exception exc) {
        new AbstractImageLoader<Object>(this, imageHolder, richTextConfig, textView, drawableWrapper, this, null) {
            /* class com.zzhoujay.richtext.p111ig.DefaultImageGetter.C48681 */
        }.onFailure(exc);
    }

    private void addTask(Cancelable cancelable, AbstractImageLoader abstractImageLoader) {
        synchronized (DefaultImageGetter.class) {
            this.tasks.add(cancelable);
            this.taskMap.put(abstractImageLoader, cancelable);
        }
    }

    @Override // com.zzhoujay.richtext.callback.ImageGetter
    public void registerImageLoadNotify(ImageLoadNotify imageLoadNotify) {
        this.notify = imageLoadNotify;
    }

    @Override // com.zzhoujay.richtext.callback.ImageLoadNotify
    public void done(Object obj) {
        if (obj instanceof AbstractImageLoader) {
            AbstractImageLoader abstractImageLoader = (AbstractImageLoader) obj;
            synchronized (DefaultImageGetter.class) {
                Cancelable cancelable = this.taskMap.get(abstractImageLoader);
                if (cancelable != null) {
                    this.tasks.remove(cancelable);
                }
                this.taskMap.remove(abstractImageLoader);
                this.loadedCount++;
                if (this.notify != null) {
                    this.notify.done(Integer.valueOf(this.loadedCount));
                }
            }
        }
    }

    private static ExecutorService getExecutorService() {
        return ExecutorServiceHolder.EXECUTOR_SERVICE;
    }
}
