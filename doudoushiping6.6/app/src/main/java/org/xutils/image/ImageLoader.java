package org.xutils.image;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.animation.Animation;
import android.widget.ImageView;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import org.xutils.C21620x;
import org.xutils.cache.LruCache;
import org.xutils.cache.LruDiskCache;
import org.xutils.common.Callback;
import org.xutils.common.task.Priority;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.http.RequestParams;
import org.xutils.image.ImageOptions;
import org.xutils.p603ex.FileLockedException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class ImageLoader implements Callback.CacheCallback<Drawable>, Callback.Cancelable, Callback.PrepareCallback<File, Drawable>, Callback.ProgressCallback<Drawable>, Callback.TypedCallback<Drawable> {

    /* renamed from: m */
    private static final String f67027m = "xUtils_img";

    /* renamed from: o */
    private static final int f67029o = 4194304;

    /* renamed from: q */
    private static final HashMap<String, FakeImageView> f67031q;

    /* renamed from: r */
    private static final Type f67032r;

    /* renamed from: a */
    private C21615a f67033a;

    /* renamed from: b */
    private ImageOptions f67034b;

    /* renamed from: c */
    private WeakReference<ImageView> f67035c;

    /* renamed from: h */
    private Callback.Cancelable f67039h;

    /* renamed from: i */
    private Callback.CommonCallback<Drawable> f67040i;

    /* renamed from: j */
    private Callback.PrepareCallback<File, Drawable> f67041j;

    /* renamed from: k */
    private Callback.CacheCallback<Drawable> f67042k;

    /* renamed from: l */
    private Callback.ProgressCallback<Drawable> f67043l;

    /* renamed from: d */
    private static final AtomicLong f67026d = new AtomicLong(0);

    /* renamed from: n */
    private static final Executor f67028n = new PriorityExecutor(10, false);

    /* renamed from: p */
    private static final LruCache<C21615a, Drawable> f67030p = new LruCache<C21615a, Drawable>(4194304) { // from class: org.xutils.image.ImageLoader.1

        /* renamed from: a */
        private boolean f67045a = false;

        /* JADX INFO: Access modifiers changed from: protected */
        public int sizeOf(C21615a aVar, Drawable drawable) {
            if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (bitmap == null) {
                    return 0;
                }
                return bitmap.getByteCount();
            } else if (drawable instanceof GifDrawable) {
                return ((GifDrawable) drawable).getByteCount();
            } else {
                return super.sizeOf((C216081) aVar, (C21615a) drawable);
            }
        }

        @Override // org.xutils.cache.LruCache
        public void trimToSize(int i) {
            if (i < 0) {
                this.f67045a = true;
            }
            super.trimToSize(i);
            this.f67045a = false;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void entryRemoved(boolean z, C21615a aVar, Drawable drawable, Drawable drawable2) {
            super.entryRemoved(z, (boolean) aVar, drawable, drawable2);
            if (z && this.f67045a && (drawable instanceof AbstractC21617c)) {
                ((AbstractC21617c) drawable).setMemCacheKey(null);
            }
        }
    };

    /* renamed from: e */
    private final long f67036e = f67026d.incrementAndGet();

    /* renamed from: f */
    private volatile boolean f67037f = false;

    /* renamed from: g */
    private volatile boolean f67038g = false;

    /* renamed from: s */
    private boolean f67044s = false;

    static {
        int memoryClass = (((ActivityManager) C21620x.app().getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getMemoryClass() * 1048576) / 8;
        if (memoryClass < 4194304) {
            memoryClass = 4194304;
        }
        f67030p.resize(memoryClass);
        f67031q = new HashMap<>();
        f67032r = File.class;
    }

    private ImageLoader() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m892a() {
        f67030p.evictAll();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m883b() {
        LruDiskCache.getDiskCache(f67027m).clearCacheFiles();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Callback.Cancelable m886a(String str, ImageOptions imageOptions, Callback.CommonCallback<Drawable> commonCallback) {
        FakeImageView fakeImageView;
        if (TextUtils.isEmpty(str)) {
            m889a((ImageView) null, imageOptions, "url is null", commonCallback);
            return null;
        }
        synchronized (f67031q) {
            fakeImageView = f67031q.get(str);
            if (fakeImageView == null) {
                fakeImageView = new FakeImageView();
            }
        }
        return m890a(fakeImageView, str, imageOptions, commonCallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Callback.Cancelable m887a(String str, ImageOptions imageOptions, Callback.CacheCallback<File> cacheCallback) {
        if (TextUtils.isEmpty(str)) {
            m889a((ImageView) null, imageOptions, "url is null", cacheCallback);
            return null;
        }
        return C21620x.http().get(m888a(str, imageOptions), cacheCallback);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:56:0x00bb
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    static org.xutils.common.Callback.Cancelable m890a(android.widget.ImageView r5, java.lang.String r6, org.xutils.image.ImageOptions r7, org.xutils.common.Callback.CommonCallback<android.graphics.drawable.Drawable> r8) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xutils.image.ImageLoader.m890a(android.widget.ImageView, java.lang.String, org.xutils.image.ImageOptions, org.xutils.common.Callback$CommonCallback):org.xutils.common.Callback$Cancelable");
    }

    /* renamed from: b */
    private Callback.Cancelable m882b(ImageView imageView, String str, ImageOptions imageOptions, Callback.CommonCallback<Drawable> commonCallback) {
        this.f67035c = new WeakReference<>(imageView);
        this.f67034b = imageOptions;
        this.f67033a = new C21615a(str, imageOptions);
        this.f67040i = commonCallback;
        if (commonCallback instanceof Callback.ProgressCallback) {
            this.f67043l = (Callback.ProgressCallback) commonCallback;
        }
        if (commonCallback instanceof Callback.PrepareCallback) {
            this.f67041j = (Callback.PrepareCallback) commonCallback;
        }
        if (commonCallback instanceof Callback.CacheCallback) {
            this.f67042k = (Callback.CacheCallback) commonCallback;
        }
        if (imageOptions.isForceLoadingDrawable()) {
            Drawable loadingDrawable = imageOptions.getLoadingDrawable(imageView);
            imageView.setScaleType(imageOptions.getPlaceholderScaleType());
            imageView.setImageDrawable(new AsyncDrawable(this, loadingDrawable));
        } else {
            imageView.setImageDrawable(new AsyncDrawable(this, imageView.getDrawable()));
        }
        RequestParams a = m888a(str, imageOptions);
        if (imageView instanceof FakeImageView) {
            synchronized (f67031q) {
                f67031q.put(str, (FakeImageView) imageView);
            }
        }
        Callback.Cancelable cancelable = C21620x.http().get(a, this);
        this.f67039h = cancelable;
        return cancelable;
    }

    @Override // org.xutils.common.Callback.Cancelable
    public void cancel() {
        this.f67037f = true;
        this.f67038g = true;
        Callback.Cancelable cancelable = this.f67039h;
        if (cancelable != null) {
            cancelable.cancel();
        }
    }

    @Override // org.xutils.common.Callback.Cancelable
    public boolean isCancelled() {
        return this.f67038g || !m884a(false);
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onWaiting() {
        Callback.ProgressCallback<Drawable> progressCallback = this.f67043l;
        if (progressCallback != null) {
            progressCallback.onWaiting();
        }
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onStarted() {
        Callback.ProgressCallback<Drawable> progressCallback;
        if (m884a(true) && (progressCallback = this.f67043l) != null) {
            progressCallback.onStarted();
        }
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onLoading(long j, long j2, boolean z) {
        Callback.ProgressCallback<Drawable> progressCallback;
        if (m884a(true) && (progressCallback = this.f67043l) != null) {
            progressCallback.onLoading(j, j2, z);
        }
    }

    @Override // org.xutils.common.Callback.TypedCallback
    public Type getLoadType() {
        return f67032r;
    }

    public Drawable prepare(File file) {
        if (!m884a(true)) {
            return null;
        }
        try {
            Drawable prepare = this.f67041j != null ? this.f67041j.prepare(file) : null;
            if (prepare == null) {
                prepare = ImageDecoder.m894a(file, this.f67034b, this);
            }
            if (prepare != null && (prepare instanceof AbstractC21617c)) {
                ((AbstractC21617c) prepare).setMemCacheKey(this.f67033a);
                f67030p.put(this.f67033a, prepare);
            }
            return prepare;
        } catch (IOException e) {
            IOUtil.deleteFileOrDir(file);
            LogUtil.m967w(e.getMessage(), e);
            return null;
        }
    }

    public boolean onCache(Drawable drawable) {
        if (!m884a(true) || drawable == null) {
            return false;
        }
        this.f67044s = true;
        m891a(drawable);
        Callback.CacheCallback<Drawable> cacheCallback = this.f67042k;
        if (cacheCallback != null) {
            return cacheCallback.onCache(drawable);
        }
        Callback.CommonCallback<Drawable> commonCallback = this.f67040i;
        if (commonCallback != null) {
            commonCallback.onSuccess(drawable);
        }
        return true;
    }

    public void onSuccess(Drawable drawable) {
        if (m884a(!this.f67044s) && drawable != null) {
            m891a(drawable);
            Callback.CommonCallback<Drawable> commonCallback = this.f67040i;
            if (commonCallback != null) {
                commonCallback.onSuccess(drawable);
            }
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onError(Throwable th, boolean z) {
        this.f67037f = true;
        if (m884a(false)) {
            if (th instanceof FileLockedException) {
                LogUtil.m976d("ImageFileLocked: " + this.f67033a.f67093a);
                C21620x.task().postDelayed(new Runnable() { // from class: org.xutils.image.ImageLoader.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ImageLoader.m890a((ImageView) ImageLoader.this.f67035c.get(), ImageLoader.this.f67033a.f67093a, ImageLoader.this.f67034b, ImageLoader.this.f67040i);
                    }
                }, 10L);
                return;
            }
            m880c();
            Callback.CommonCallback<Drawable> commonCallback = this.f67040i;
            if (commonCallback != null) {
                commonCallback.onError(th, z);
            }
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onCancelled(Callback.CancelledException cancelledException) {
        Callback.CommonCallback<Drawable> commonCallback;
        this.f67037f = true;
        if (m884a(false) && (commonCallback = this.f67040i) != null) {
            commonCallback.onCancelled(cancelledException);
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onFinished() {
        Callback.CommonCallback<Drawable> commonCallback;
        this.f67037f = true;
        if (this.f67035c.get() instanceof FakeImageView) {
            synchronized (f67031q) {
                f67031q.remove(this.f67033a.f67093a);
            }
        }
        if (m884a(false) && (commonCallback = this.f67040i) != null) {
            commonCallback.onFinished();
        }
    }

    /* renamed from: a */
    private static RequestParams m888a(String str, ImageOptions imageOptions) {
        ImageOptions.ParamsBuilder paramsBuilder;
        RequestParams requestParams = new RequestParams(str);
        requestParams.setCacheDirName(f67027m);
        requestParams.setConnectTimeout(8000);
        requestParams.setPriority(Priority.BG_LOW);
        requestParams.setExecutor(f67028n);
        requestParams.setCancelFast(true);
        requestParams.setUseCookie(false);
        return (imageOptions == null || (paramsBuilder = imageOptions.getParamsBuilder()) == null) ? requestParams : paramsBuilder.buildParams(requestParams, imageOptions);
    }

    /* renamed from: a */
    private boolean m884a(boolean z) {
        ImageView imageView = this.f67035c.get();
        if (imageView == null) {
            return false;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof AsyncDrawable) {
            ImageLoader imageLoader = ((AsyncDrawable) drawable).getImageLoader();
            if (imageLoader != null) {
                if (imageLoader == this) {
                    if (imageView.getVisibility() == 0) {
                        return true;
                    }
                    imageLoader.cancel();
                    return false;
                } else if (this.f67036e > imageLoader.f67036e) {
                    imageLoader.cancel();
                    return true;
                } else {
                    cancel();
                    return false;
                }
            }
        } else if (z) {
            cancel();
            return false;
        }
        return true;
    }

    /* renamed from: a */
    private void m891a(Drawable drawable) {
        ImageView imageView = this.f67035c.get();
        if (imageView != null) {
            imageView.setScaleType(this.f67034b.getImageScaleType());
            if (drawable instanceof GifDrawable) {
                if (imageView.getScaleType() == ImageView.ScaleType.CENTER) {
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                }
                imageView.setLayerType(1, null);
            }
            if (this.f67034b.getAnimation() != null) {
                ImageAnimationHelper.animationDisplay(imageView, drawable, this.f67034b.getAnimation());
            } else if (this.f67034b.isFadeIn()) {
                ImageAnimationHelper.fadeInDisplay(imageView, drawable);
            } else {
                imageView.setImageDrawable(drawable);
            }
        }
    }

    /* renamed from: c */
    private void m880c() {
        ImageView imageView = this.f67035c.get();
        if (imageView != null) {
            Drawable failureDrawable = this.f67034b.getFailureDrawable(imageView);
            imageView.setScaleType(this.f67034b.getPlaceholderScaleType());
            imageView.setImageDrawable(failureDrawable);
        }
    }

    /* renamed from: a */
    private static void m889a(final ImageView imageView, final ImageOptions imageOptions, final String str, final Callback.CommonCallback<?> commonCallback) {
        C21620x.task().autoPost(new Runnable() { // from class: org.xutils.image.ImageLoader.3
            /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
                jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:16:0x0046
                	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
                	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
                */
            @Override // java.lang.Runnable
            public void run() {
                /*
                    r3 = this;
                    org.xutils.common.Callback$CommonCallback r0 = org.xutils.common.Callback.CommonCallback.this     // Catch: java.lang.Throwable -> L48
                    boolean r0 = r0 instanceof org.xutils.common.Callback.ProgressCallback     // Catch: java.lang.Throwable -> L48
                    if (r0 == 0) goto Ld
                    org.xutils.common.Callback$CommonCallback r0 = org.xutils.common.Callback.CommonCallback.this     // Catch: java.lang.Throwable -> L48
                    org.xutils.common.Callback$ProgressCallback r0 = (org.xutils.common.Callback.ProgressCallback) r0     // Catch: java.lang.Throwable -> L48
                    r0.onWaiting()     // Catch: java.lang.Throwable -> L48
                Ld:
                    android.widget.ImageView r0 = r2     // Catch: java.lang.Throwable -> L48
                    if (r0 == 0) goto L2d
                    org.xutils.image.ImageOptions r0 = r3     // Catch: java.lang.Throwable -> L48
                    if (r0 == 0) goto L2d
                    android.widget.ImageView r0 = r2     // Catch: java.lang.Throwable -> L48
                    org.xutils.image.ImageOptions r1 = r3     // Catch: java.lang.Throwable -> L48
                    android.widget.ImageView$ScaleType r1 = r1.getPlaceholderScaleType()     // Catch: java.lang.Throwable -> L48
                    r0.setScaleType(r1)     // Catch: java.lang.Throwable -> L48
                    android.widget.ImageView r0 = r2     // Catch: java.lang.Throwable -> L48
                    org.xutils.image.ImageOptions r1 = r3     // Catch: java.lang.Throwable -> L48
                    android.widget.ImageView r2 = r2     // Catch: java.lang.Throwable -> L48
                    android.graphics.drawable.Drawable r1 = r1.getFailureDrawable(r2)     // Catch: java.lang.Throwable -> L48
                    r0.setImageDrawable(r1)     // Catch: java.lang.Throwable -> L48
                L2d:
                    org.xutils.common.Callback$CommonCallback r0 = org.xutils.common.Callback.CommonCallback.this     // Catch: java.lang.Throwable -> L48
                    if (r0 == 0) goto L3e
                    org.xutils.common.Callback$CommonCallback r0 = org.xutils.common.Callback.CommonCallback.this     // Catch: java.lang.Throwable -> L48
                    java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L48
                    java.lang.String r2 = r4     // Catch: java.lang.Throwable -> L48
                    r1.<init>(r2)     // Catch: java.lang.Throwable -> L48
                    r2 = 0
                    r0.onError(r1, r2)     // Catch: java.lang.Throwable -> L48
                L3e:
                    org.xutils.common.Callback$CommonCallback r0 = org.xutils.common.Callback.CommonCallback.this
                    if (r0 == 0) goto L6c
                    r0.onFinished()     // Catch: java.lang.Throwable -> L64
                    goto L6c
                L46:
                    r0 = move-exception
                    goto L6d
                L48:
                    r0 = move-exception
                    org.xutils.common.Callback$CommonCallback r1 = org.xutils.common.Callback.CommonCallback.this     // Catch: java.lang.Throwable -> L46
                    if (r1 == 0) goto L5c
                    org.xutils.common.Callback$CommonCallback r1 = org.xutils.common.Callback.CommonCallback.this     // Catch: java.lang.Throwable -> L54
                    r2 = 1
                    r1.onError(r0, r2)     // Catch: java.lang.Throwable -> L54
                    goto L5c
                L54:
                    r0 = move-exception
                    java.lang.String r1 = r0.getMessage()     // Catch: java.lang.Throwable -> L46
                    org.xutils.common.util.LogUtil.m973e(r1, r0)     // Catch: java.lang.Throwable -> L46
                L5c:
                    org.xutils.common.Callback$CommonCallback r0 = org.xutils.common.Callback.CommonCallback.this
                    if (r0 == 0) goto L6c
                    r0.onFinished()     // Catch: java.lang.Throwable -> L64
                    goto L6c
                L64:
                    r0 = move-exception
                    java.lang.String r1 = r0.getMessage()
                    org.xutils.common.util.LogUtil.m973e(r1, r0)
                L6c:
                    return
                L6d:
                    org.xutils.common.Callback$CommonCallback r1 = org.xutils.common.Callback.CommonCallback.this
                    if (r1 == 0) goto L7d
                    r1.onFinished()     // Catch: java.lang.Throwable -> L75
                    goto L7d
                L75:
                    r1 = move-exception
                    java.lang.String r2 = r1.getMessage()
                    org.xutils.common.util.LogUtil.m973e(r2, r1)
                L7d:
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: org.xutils.image.ImageLoader.RunnableC216103.run():void");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ViewConstructor"})
    /* loaded from: classes.dex */
    public static final class FakeImageView extends ImageView {

        /* renamed from: a */
        private Drawable f67051a;

        @Override // android.view.View
        public void setLayerType(int i, Paint paint) {
        }

        @Override // android.widget.ImageView
        public void setScaleType(ImageView.ScaleType scaleType) {
        }

        @Override // android.view.View
        public void startAnimation(Animation animation) {
        }

        public FakeImageView() {
            super(C21620x.app());
        }

        @Override // android.widget.ImageView
        public void setImageDrawable(Drawable drawable) {
            this.f67051a = drawable;
        }

        @Override // android.widget.ImageView
        public Drawable getDrawable() {
            return this.f67051a;
        }
    }
}
