package com.koushikdutta.urlimageviewhelper;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.koushikdutta.urlimageviewhelper.UrlDownloader;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import org.apache.http.NameValuePair;

/* loaded from: classes6.dex */
public final class UrlImageViewHelper {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int CACHE_DURATION_FIVE_DAYS = 432000000;
    public static final int CACHE_DURATION_FOUR_DAYS = 345600000;
    public static final int CACHE_DURATION_INFINITE = Integer.MAX_VALUE;
    public static final int CACHE_DURATION_ONE_DAY = 86400000;
    public static final int CACHE_DURATION_ONE_WEEK = 604800000;
    public static final int CACHE_DURATION_SIX_DAYS = 518400000;
    public static final int CACHE_DURATION_THREE_DAYS = 259200000;
    public static final int CACHE_DURATION_TWO_DAYS = 172800000;
    private static LruBitmapCache mDeadCache = null;
    private static ArrayList<UrlDownloader> mDownloaders = null;
    private static boolean mHasCleaned = false;
    static DisplayMetrics mMetrics = null;
    private static RequestPropertiesCallback mRequestPropertiesCallback = null;
    static Resources mResources = null;
    private static boolean mUseBitmapScaling = true;
    private static HttpUrlDownloader mHttpDownloader = new HttpUrlDownloader();
    private static ContentUrlDownloader mContentDownloader = new ContentUrlDownloader();
    private static ContactContentUrlDownloader mContactDownloader = new ContactContentUrlDownloader();
    private static AssetUrlDownloader mAssetDownloader = new AssetUrlDownloader();
    private static FileUrlDownloader mFileDownloader = new FileUrlDownloader();
    private static DrawableCache mLiveCache = DrawableCache.getInstance();
    private static HashSet<Bitmap> mAllCache = new HashSet<>();
    private static Hashtable<ImageView, String> mPendingViews = new Hashtable<>();
    private static Hashtable<String, ArrayList<ImageView>> mPendingDownloads = new Hashtable<>();

    /* loaded from: classes6.dex */
    public interface RequestPropertiesCallback {
        ArrayList<NameValuePair> getHeadersForRequest(Context context, String str);
    }

    public static void clog(String str, Object... objArr) {
        if (objArr.length == 0) {
            return;
        }
        String.format(str, objArr);
    }

    public static int copyStream(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
                i += read;
            } else {
                return i;
            }
        }
    }

    private static void prepareResources(Context context) {
        if (mMetrics != null) {
            return;
        }
        mMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(mMetrics);
        mResources = new Resources(context.getAssets(), mMetrics, context.getResources().getConfiguration());
    }

    public static void setUseBitmapScaling(boolean z) {
        mUseBitmapScaling = z;
    }

    public static boolean getUseBitmapScaling() {
        return mUseBitmapScaling;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap loadBitmapFromStream(Context context, String str, String str2, int i, int i2) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        BufferedInputStream bufferedInputStream2;
        BitmapFactory.Options options;
        prepareResources(context);
        clog("Decoding: " + str + " " + str2, new Object[0]);
        try {
            if (mUseBitmapScaling) {
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inJustDecodeBounds = true;
                bufferedInputStream2 = new BufferedInputStream(new FileInputStream(str2), 8192);
                try {
                    BitmapFactory.decodeStream(bufferedInputStream2, null, options2);
                    bufferedInputStream2.close();
                    int i3 = 0;
                    while (true) {
                        if ((options2.outWidth >> i3) <= i && (options2.outHeight >> i3) <= i2) {
                            break;
                        }
                        i3++;
                    }
                    options = new BitmapFactory.Options();
                    options.inSampleSize = 1 << i3;
                } catch (IOException unused) {
                    if (bufferedInputStream2 != null) {
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                    }
                    throw th;
                }
            } else {
                options = null;
                bufferedInputStream2 = null;
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(str2), 8192);
        } catch (IOException unused2) {
            bufferedInputStream2 = null;
        } catch (Throwable th3) {
            bufferedInputStream = null;
            th = th3;
        }
        try {
            Bitmap decodeStream = BitmapFactory.decodeStream(bufferedInputStream, null, options);
            clog(String.format("Loaded bitmap (%dx%d).", Integer.valueOf(decodeStream.getWidth()), Integer.valueOf(decodeStream.getHeight())), new Object[0]);
            try {
                bufferedInputStream.close();
            } catch (IOException e) {
                Log.w(Constants.LOGTAG, "Failed to close FileInputStream", e);
            }
            return decodeStream;
        } catch (IOException unused3) {
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedInputStream2 != null) {
                try {
                    bufferedInputStream2.close();
                } catch (IOException e2) {
                    Log.w(Constants.LOGTAG, "Failed to close FileInputStream", e2);
                }
            }
            return null;
        } catch (Throwable th4) {
            th = th4;
            if (bufferedInputStream != null) {
                try {
                    bufferedInputStream.close();
                } catch (IOException e3) {
                    Log.w(Constants.LOGTAG, "Failed to close FileInputStream", e3);
                }
            }
            throw th;
        }
    }

    public static void setUrlDrawable(ImageView imageView, String str, int i) {
        setUrlDrawable(imageView.getContext(), imageView, str, i, 259200000L);
    }

    public static void setUrlDrawable(ImageView imageView, String str) {
        setUrlDrawable(imageView.getContext(), imageView, str, (Drawable) null, 259200000L, (UrlImageViewCallback) null);
    }

    public static void loadUrlDrawable(Context context, String str) {
        setUrlDrawable(context, (ImageView) null, str, (Drawable) null, 259200000L, (UrlImageViewCallback) null);
    }

    public static void setUrlDrawable(ImageView imageView, String str, Drawable drawable) {
        setUrlDrawable(imageView.getContext(), imageView, str, drawable, 259200000L, (UrlImageViewCallback) null);
    }

    public static void setUrlDrawable(ImageView imageView, String str, int i, long j) {
        setUrlDrawable(imageView.getContext(), imageView, str, i, j);
    }

    public static void loadUrlDrawable(Context context, String str, long j) {
        setUrlDrawable(context, (ImageView) null, str, (Drawable) null, j, (UrlImageViewCallback) null);
    }

    public static void setUrlDrawable(ImageView imageView, String str, Drawable drawable, long j) {
        setUrlDrawable(imageView.getContext(), imageView, str, drawable, j, (UrlImageViewCallback) null);
    }

    private static void setUrlDrawable(Context context, ImageView imageView, String str, int i, long j) {
        setUrlDrawable(context, imageView, str, i != 0 ? imageView.getResources().getDrawable(i) : null, j, (UrlImageViewCallback) null);
    }

    public static void setUrlDrawable(ImageView imageView, String str, int i, UrlImageViewCallback urlImageViewCallback) {
        setUrlDrawable(imageView.getContext(), imageView, str, i, 259200000L, urlImageViewCallback);
    }

    public static void setUrlDrawable(ImageView imageView, String str, UrlImageViewCallback urlImageViewCallback) {
        setUrlDrawable(imageView.getContext(), imageView, str, (Drawable) null, 259200000L, urlImageViewCallback);
    }

    public static void loadUrlDrawable(Context context, String str, UrlImageViewCallback urlImageViewCallback) {
        setUrlDrawable(context, (ImageView) null, str, (Drawable) null, 259200000L, urlImageViewCallback);
    }

    public static void setUrlDrawable(ImageView imageView, String str, Drawable drawable, UrlImageViewCallback urlImageViewCallback) {
        setUrlDrawable(imageView.getContext(), imageView, str, drawable, 259200000L, urlImageViewCallback);
    }

    public static void setUrlDrawable(ImageView imageView, String str, int i, long j, UrlImageViewCallback urlImageViewCallback) {
        setUrlDrawable(imageView.getContext(), imageView, str, i, j, urlImageViewCallback);
    }

    public static void loadUrlDrawable(Context context, String str, long j, UrlImageViewCallback urlImageViewCallback) {
        setUrlDrawable(context, (ImageView) null, str, (Drawable) null, j, urlImageViewCallback);
    }

    public static void setUrlDrawable(ImageView imageView, String str, Drawable drawable, long j, UrlImageViewCallback urlImageViewCallback) {
        setUrlDrawable(imageView.getContext(), imageView, str, drawable, j, urlImageViewCallback);
    }

    private static void setUrlDrawable(Context context, ImageView imageView, String str, int i, long j, UrlImageViewCallback urlImageViewCallback) {
        setUrlDrawable(context, imageView, str, i != 0 ? imageView.getResources().getDrawable(i) : null, j, urlImageViewCallback);
    }

    private static boolean isNullOrEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.equals("") || charSequence.equals("null") || charSequence.equals("NULL");
    }

    public static String getFilenameForUrl(String str) {
        return str.hashCode() + ".urlimage";
    }

    public static void cleanup(Context context, long j) {
        if (mHasCleaned) {
            return;
        }
        mHasCleaned = true;
        try {
            String[] list = context.getFilesDir().list();
            if (list == null) {
                return;
            }
            for (String str : list) {
                if (str.endsWith(".urlimage")) {
                    File file = new File(context.getFilesDir().getAbsolutePath() + '/' + str);
                    if (System.currentTimeMillis() > file.lastModified() + j) {
                        file.delete();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void cleanup(Context context) {
        cleanup(context, 604800000L);
    }

    private static boolean checkCacheDuration(File file, long j) {
        return j == 2147483647L || System.currentTimeMillis() < file.lastModified() + j;
    }

    public static Bitmap getCachedBitmap(String str) {
        if (str == null) {
            return null;
        }
        LruBitmapCache lruBitmapCache = mDeadCache;
        Bitmap bitmap = lruBitmapCache != null ? lruBitmapCache.get(str) : null;
        if (bitmap != null) {
            return bitmap;
        }
        DrawableCache drawableCache = mLiveCache;
        if (drawableCache != null) {
            Drawable drawable = drawableCache.get(str);
            if (drawable instanceof ZombieDrawable) {
                return ((ZombieDrawable) drawable).getBitmap();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.koushikdutta.urlimageviewhelper.UrlDownloader] */
    /* JADX WARN: Type inference failed for: r4v10, types: [com.koushikdutta.urlimageviewhelper.UrlDownloader$UrlDownloaderCallback] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.koushikdutta.urlimageviewhelper.UrlImageViewCallback] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v7, types: [android.widget.ImageView] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void setUrlDrawable(final Context context, ImageView imageView, final String str, final Drawable drawable, long j, UrlImageViewCallback urlImageViewCallback) {
        Drawable drawable2;
        ZombieDrawable zombieDrawable;
        ZombieDrawable zombieDrawable2;
        Iterator<UrlDownloader> it;
        cleanup(context);
        if (isNullOrEmpty(str)) {
            if (imageView == null) {
                return;
            }
            mPendingViews.remove(imageView);
            imageView.setImageDrawable(drawable);
            return;
        }
        if (mMetrics == null) {
            prepareResources(context);
        }
        int i = mMetrics.widthPixels;
        int i2 = mMetrics.heightPixels;
        final String absolutePath = context.getFileStreamPath(getFilenameForUrl(str)).getAbsolutePath();
        File file = new File(absolutePath);
        if (mDeadCache == null) {
            mDeadCache = new LruBitmapCache(getHeapSize(context) / 8);
        }
        Bitmap remove = mDeadCache.remove(str);
        if (remove != null) {
            clog("zombie load: " + str, new Object[0]);
            drawable2 = null;
        } else {
            drawable2 = mLiveCache.get(str);
        }
        if (drawable2 != null || remove != null) {
            clog("Cache hit on: " + str, new Object[0]);
            if (file.exists() && !checkCacheDuration(file, j)) {
                clog("Cache hit, but file is stale. Forcing reload: " + str, new Object[0]);
                if (drawable2 != null && (drawable2 instanceof ZombieDrawable)) {
                    ((ZombieDrawable) drawable2).headshot();
                }
                remove = null;
                zombieDrawable = null;
                if (zombieDrawable == null || remove != null) {
                    if (imageView != null) {
                        mPendingViews.remove(imageView);
                        if (zombieDrawable instanceof ZombieDrawable) {
                            zombieDrawable2 = zombieDrawable.clone(mResources);
                        } else {
                            if (remove != null) {
                                zombieDrawable2 = new ZombieDrawable(str, mResources, remove);
                            }
                            imageView.setImageDrawable(zombieDrawable);
                        }
                        zombieDrawable = zombieDrawable2;
                        imageView.setImageDrawable(zombieDrawable);
                    }
                    if (urlImageViewCallback != null) {
                        return;
                    }
                    if (remove == null && (zombieDrawable instanceof ZombieDrawable)) {
                        remove = zombieDrawable.getBitmap();
                    }
                    urlImageViewCallback.onLoaded(imageView, remove, str, true);
                    return;
                }
                clog("Waiting for " + str + " " + imageView, new Object[0]);
                if (imageView != null) {
                    imageView.setImageDrawable(drawable);
                    mPendingViews.put(imageView, str);
                }
                ArrayList<ImageView> arrayList = mPendingDownloads.get(str);
                if (arrayList != null) {
                    if (imageView == null) {
                        return;
                    }
                    arrayList.add(imageView);
                    return;
                }
                final ArrayList<ImageView> arrayList2 = new ArrayList<>();
                if (imageView != null) {
                    arrayList2.add(imageView);
                }
                mPendingDownloads.put(str, arrayList2);
                final int i3 = i <= 0 ? Integer.MAX_VALUE : i;
                final int i4 = i2 <= 0 ? Integer.MAX_VALUE : i2;
                final Loader loader = new Loader() { // from class: com.koushikdutta.urlimageviewhelper.UrlImageViewHelper.1
                    static final /* synthetic */ boolean $assertionsDisabled = false;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super();
                    }

                    @Override // com.koushikdutta.urlimageviewhelper.UrlDownloader.UrlDownloaderCallback
                    public void onDownloadComplete(UrlDownloader urlDownloader, InputStream inputStream, String str2) {
                        File file2;
                        boolean allowCache;
                        if (inputStream == null && str2 == null) {
                            if (urlDownloader == null) {
                                return;
                            }
                            if (allowCache) {
                                return;
                            }
                            return;
                        }
                        try {
                            try {
                                String str3 = absolutePath;
                                if (inputStream != null) {
                                    BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 8192);
                                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(absolutePath), 8192);
                                    UrlImageViewHelper.copyStream(bufferedInputStream, bufferedOutputStream);
                                    bufferedOutputStream.close();
                                    str2 = str3;
                                }
                                this.result = UrlImageViewHelper.loadBitmapFromStream(context, str, str2, i3, i4);
                            } catch (Exception unused) {
                                new File(absolutePath).delete();
                                if (urlDownloader == null || urlDownloader.allowCache()) {
                                    return;
                                }
                                file2 = new File(absolutePath);
                            }
                            if (urlDownloader == null || urlDownloader.allowCache()) {
                                return;
                            }
                            file2 = new File(absolutePath);
                            file2.delete();
                        } finally {
                            if (urlDownloader != null && !urlDownloader.allowCache()) {
                                new File(absolutePath).delete();
                            }
                        }
                    }
                };
                final ?? r4 = urlImageViewCallback;
                final ?? r5 = imageView;
                final Runnable runnable = new Runnable() { // from class: com.koushikdutta.urlimageviewhelper.UrlImageViewHelper.2
                    static final /* synthetic */ boolean $assertionsDisabled = false;

                    @Override // java.lang.Runnable
                    public void run() {
                        Bitmap bitmap = loader.result;
                        Drawable zombieDrawable3 = bitmap != null ? new ZombieDrawable(str, UrlImageViewHelper.mResources, bitmap) : null;
                        if (zombieDrawable3 == null) {
                            UrlImageViewHelper.clog("No usable result, defaulting " + str, new Object[0]);
                            zombieDrawable3 = drawable;
                            UrlImageViewHelper.mLiveCache.put(str, zombieDrawable3);
                        }
                        UrlImageViewHelper.mPendingDownloads.remove(str);
                        UrlImageViewCallback urlImageViewCallback2 = r4;
                        if (urlImageViewCallback2 != null && r5 == null) {
                            urlImageViewCallback2.onLoaded(null, loader.result, str, false);
                        }
                        Iterator it2 = arrayList2.iterator();
                        int i5 = 0;
                        while (it2.hasNext()) {
                            ImageView imageView2 = (ImageView) it2.next();
                            String str2 = (String) UrlImageViewHelper.mPendingViews.get(imageView2);
                            if (str.equals(str2)) {
                                i5++;
                                UrlImageViewHelper.mPendingViews.remove(imageView2);
                                if (zombieDrawable3 != null) {
                                    imageView2.setImageDrawable(zombieDrawable3);
                                }
                                UrlImageViewCallback urlImageViewCallback3 = r4;
                                if (urlImageViewCallback3 != null && imageView2 == r5) {
                                    urlImageViewCallback3.onLoaded(imageView2, loader.result, str, false);
                                }
                            } else {
                                UrlImageViewHelper.clog("Ignoring out of date request to update view for " + str + " " + str2 + " " + imageView2, new Object[0]);
                            }
                        }
                        UrlImageViewHelper.clog("Populated: " + i5, new Object[0]);
                    }
                };
                if (file.exists()) {
                    if (checkCacheDuration(file, j)) {
                        clog("File Cache hit on: " + str + ". " + (System.currentTimeMillis() - file.lastModified()) + "ms old.", new Object[0]);
                        executeTask(new AsyncTask<Void, Void, Void>() { // from class: com.koushikdutta.urlimageviewhelper.UrlImageViewHelper.3
                            @Override // android.os.AsyncTask
                            public Void doInBackground(Void... voidArr) {
                                loader.onDownloadComplete(null, null, absolutePath);
                                return null;
                            }

                            @Override // android.os.AsyncTask
                            public void onPostExecute(Void r1) {
                                runnable.run();
                            }
                        });
                        return;
                    }
                    r4 = loader;
                    r5 = runnable;
                    clog("File cache has expired. Refreshing.", new Object[0]);
                    it = mDownloaders.iterator();
                    while (it.hasNext()) {
                        UrlDownloader next = it.next();
                        if (next.canDownloadUrl(str)) {
                            next.download(context, str, absolutePath, r4, r5);
                            return;
                        }
                    }
                    imageView.setImageDrawable(drawable);
                    return;
                }
                r4 = loader;
                r5 = runnable;
                it = mDownloaders.iterator();
                while (it.hasNext()) {
                }
                imageView.setImageDrawable(drawable);
                return;
            }
            clog("Using cached: " + str, new Object[0]);
        }
        zombieDrawable = drawable2;
        if (zombieDrawable == null) {
        }
        if (imageView != null) {
        }
        if (urlImageViewCallback != null) {
        }
    }

    /* loaded from: classes6.dex */
    public static abstract class Loader implements UrlDownloader.UrlDownloaderCallback {
        Bitmap result;

        private Loader() {
        }
    }

    static {
        ArrayList<UrlDownloader> arrayList = new ArrayList<>();
        mDownloaders = arrayList;
        arrayList.add(mHttpDownloader);
        mDownloaders.add(mContactDownloader);
        mDownloaders.add(mContentDownloader);
        mDownloaders.add(mAssetDownloader);
        mDownloaders.add(mFileDownloader);
    }

    public static ArrayList<UrlDownloader> getDownloaders() {
        return mDownloaders;
    }

    public static RequestPropertiesCallback getRequestPropertiesCallback() {
        return mRequestPropertiesCallback;
    }

    public static void setRequestPropertiesCallback(RequestPropertiesCallback requestPropertiesCallback) {
        mRequestPropertiesCallback = requestPropertiesCallback;
    }

    private static int getHeapSize(Context context) {
        return ((ActivityManager) context.getSystemService(TTDownloadField.TT_ACTIVITY)).getMemoryClass() * 1024 * 1024;
    }

    public static Bitmap remove(String str) {
        new File(getFilenameForUrl(str)).delete();
        Drawable remove = mLiveCache.remove(str);
        if (remove instanceof ZombieDrawable) {
            ZombieDrawable zombieDrawable = (ZombieDrawable) remove;
            Bitmap bitmap = zombieDrawable.getBitmap();
            zombieDrawable.headshot();
            return bitmap;
        }
        return null;
    }

    /* loaded from: classes6.dex */
    public static class ZombieDrawable extends BitmapDrawable {
        Brains mBrains;
        String mUrl;

        /* loaded from: classes6.dex */
        public static class Brains {
            boolean mHeadshot;
            int mRefCounter;

            private Brains() {
            }
        }

        public ZombieDrawable(String str, Resources resources, Bitmap bitmap) {
            this(str, resources, bitmap, new Brains());
        }

        private ZombieDrawable(String str, Resources resources, Bitmap bitmap, Brains brains) {
            super(resources, bitmap);
            this.mUrl = str;
            this.mBrains = brains;
            UrlImageViewHelper.mAllCache.add(bitmap);
            UrlImageViewHelper.mDeadCache.remove(str);
            UrlImageViewHelper.mLiveCache.put(str, this);
            this.mBrains.mRefCounter++;
        }

        public ZombieDrawable clone(Resources resources) {
            return new ZombieDrawable(this.mUrl, resources, getBitmap(), this.mBrains);
        }

        protected void finalize() throws Throwable {
            super.finalize();
            Brains brains = this.mBrains;
            brains.mRefCounter--;
            if (this.mBrains.mRefCounter == 0) {
                if (!this.mBrains.mHeadshot) {
                    UrlImageViewHelper.mDeadCache.put(this.mUrl, getBitmap());
                }
                UrlImageViewHelper.mAllCache.remove(getBitmap());
                UrlImageViewHelper.mLiveCache.remove(this.mUrl);
                UrlImageViewHelper.clog("Zombie GC event " + this.mUrl, new Object[0]);
            }
        }

        public void headshot() {
            UrlImageViewHelper.clog("BOOM! Headshot: " + this.mUrl, new Object[0]);
            this.mBrains.mHeadshot = true;
            UrlImageViewHelper.mLiveCache.remove(this.mUrl);
            UrlImageViewHelper.mAllCache.remove(getBitmap());
        }
    }

    public static void executeTask(AsyncTask<Void, Void, Void> asyncTask) {
        if (Build.VERSION.SDK_INT < 11) {
            asyncTask.execute(new Void[0]);
        } else {
            executeTaskHoneycomb(asyncTask);
        }
    }

    private static void executeTaskHoneycomb(AsyncTask<Void, Void, Void> asyncTask) {
        asyncTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    public static int getPendingDownloads() {
        return mPendingDownloads.size();
    }
}
