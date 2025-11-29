package com.zzhoujay.richtext.ig;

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

/* loaded from: classes4.dex */
public class DefaultImageGetter implements ImageGetter, ImageLoadNotify {
    private static final int TASK_TAG = R$id.zhou_default_image_tag_id;
    private ImageLoadNotify notify;
    private int loadedCount = 0;
    private final HashSet<Cancelable> tasks = new HashSet<>();
    private final WeakHashMap<ImageLoader, Cancelable> taskMap = new WeakHashMap<>();

    private void checkTarget(TextView textView) {
        synchronized (DefaultImageGetter.class) {
            HashSet<Cancelable> hashSet = (HashSet) textView.getTag(TASK_TAG);
            if (hashSet != null) {
                if (hashSet != this.tasks) {
                    HashSet hashSet2 = new HashSet(hashSet);
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        ((Cancelable) it2.next()).cancel();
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
    /* JADX WARN: Removed duplicated region for block: B:30:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.zzhoujay.richtext.ig.LocalFileImageLoader, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r0v17, types: [com.zzhoujay.richtext.ig.Base64ImageLoader, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.concurrent.ExecutorService] */
    @Override // com.zzhoujay.richtext.callback.DrawableGetter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Drawable getDrawable(ImageHolder imageHolder, RichTextConfig richTextConfig, TextView textView) {
        Cancelable cancelable;
        InputStreamImageLoader inputStreamImageLoader;
        Cancelable cancelable2;
        CallbackImageLoader callbackImageLoader;
        Exception e;
        InputStreamImageLoader inputStreamImageLoader2;
        checkTarget(textView);
        BitmapPool pool = BitmapPool.getPool();
        String key = imageHolder.getKey();
        DrawableSizeHolder sizeHolder = pool.getSizeHolder(key);
        Bitmap bitmap = pool.getBitmap(key);
        DrawableWrapper drawableWrapper = (richTextConfig.cacheType.intValue() <= CacheType.none.intValue() || sizeHolder == null) ? new DrawableWrapper(imageHolder) : new DrawableWrapper(sizeHolder);
        boolean hasBitmapLocalCache = pool.hasBitmapLocalCache(key);
        InputStreamImageLoader inputStreamImageLoader3 = null;
        try {
        } catch (Exception e2) {
            e = e2;
            inputStreamImageLoader2 = null;
            cancelable2 = null;
        }
        if (richTextConfig.cacheType.intValue() > CacheType.layout.intValue()) {
            if (bitmap != null) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(textView.getResources(), bitmap);
                bitmapDrawable.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                drawableWrapper.setDrawable(bitmapDrawable);
                drawableWrapper.calculate();
                return drawableWrapper;
            } else if (hasBitmapLocalCache) {
                InputStreamImageLoader inputStreamImageLoader4 = new InputStreamImageLoader(imageHolder, richTextConfig, textView, drawableWrapper, this, pool.readBitmapFromTemp(key));
                inputStreamImageLoader3 = inputStreamImageLoader4;
                cancelable2 = new FutureCancelableWrapper(getExecutorService().submit(inputStreamImageLoader4));
                if (inputStreamImageLoader3 != null) {
                    try {
                    } catch (Exception e3) {
                        e = e3;
                        inputStreamImageLoader2 = inputStreamImageLoader3;
                        errorHandle(imageHolder, richTextConfig, textView, drawableWrapper, e);
                        callbackImageLoader = inputStreamImageLoader2;
                        cancelable = cancelable2;
                        inputStreamImageLoader = callbackImageLoader;
                        checkTarget(textView);
                        if (cancelable != null) {
                        }
                        return drawableWrapper;
                    }
                    if (Base64.isBase64(imageHolder.getSource())) {
                        ?? base64ImageLoader = new Base64ImageLoader(imageHolder, richTextConfig, textView, drawableWrapper, this);
                        cancelable = new FutureCancelableWrapper(getExecutorService().submit(base64ImageLoader));
                        inputStreamImageLoader = base64ImageLoader;
                    } else if (TextKit.isAssetPath(imageHolder.getSource())) {
                        InputStreamImageLoader assetsImageLoader = new AssetsImageLoader(imageHolder, richTextConfig, textView, drawableWrapper, this);
                        cancelable = new FutureCancelableWrapper(getExecutorService().submit(assetsImageLoader));
                        inputStreamImageLoader = assetsImageLoader;
                    } else if (TextKit.isLocalPath(imageHolder.getSource())) {
                        ?? localFileImageLoader = new LocalFileImageLoader(imageHolder, richTextConfig, textView, drawableWrapper, this);
                        cancelable = new FutureCancelableWrapper(getExecutorService().submit(localFileImageLoader));
                        inputStreamImageLoader = localFileImageLoader;
                    } else {
                        CallbackImageLoader callbackImageLoader2 = new CallbackImageLoader(imageHolder, richTextConfig, textView, drawableWrapper, this);
                        cancelable2 = ImageDownloaderManager.getImageDownloaderManager().addTask(imageHolder, richTextConfig.imageDownloader, callbackImageLoader2);
                        callbackImageLoader = callbackImageLoader2;
                        cancelable = cancelable2;
                        inputStreamImageLoader = callbackImageLoader;
                    }
                } else {
                    cancelable = cancelable2;
                    inputStreamImageLoader = inputStreamImageLoader3;
                }
                checkTarget(textView);
                if (cancelable != null) {
                    addTask(cancelable, inputStreamImageLoader);
                }
                return drawableWrapper;
            }
        }
        cancelable2 = null;
        if (inputStreamImageLoader3 != null) {
        }
        checkTarget(textView);
        if (cancelable != null) {
        }
        return drawableWrapper;
    }

    private void errorHandle(ImageHolder imageHolder, RichTextConfig richTextConfig, TextView textView, DrawableWrapper drawableWrapper, Exception exc) {
        new AbstractImageLoader<Object>(this, imageHolder, richTextConfig, textView, drawableWrapper, this, null) { // from class: com.zzhoujay.richtext.ig.DefaultImageGetter.1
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

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static class ExecutorServiceHolder {
        private static final ExecutorService EXECUTOR_SERVICE = Executors.newCachedThreadPool();
    }
}
