package org.xutils.image;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.os.Build;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.xutils.C5236x;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.cache.DiskCacheFile;
import org.xutils.cache.LruDiskCache;
import org.xutils.common.Callback;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;

public final class ImageDecoder {
    private static final int BITMAP_DECODE_MAX_WORKER;
    private static final byte[] GIF_HEADER = {71, 73, 70};
    private static final LruDiskCache THUMB_CACHE = LruDiskCache.getDiskCache("xUtils_img_thumb");
    private static final Executor THUMB_CACHE_EXECUTOR = new PriorityExecutor(1, true);
    private static final Object bitmapDecodeLock = new Object();
    private static final AtomicInteger bitmapDecodeWorker = new AtomicInteger(0);
    private static final Object gifDecodeLock = new Object();
    private static final boolean supportWebP;

    static {
        boolean z = false;
        int i = 1;
        if (Build.VERSION.SDK_INT > 16) {
            z = true;
        }
        supportWebP = z;
        if (Runtime.getRuntime().availableProcessors() > 4) {
            i = 2;
        }
        BITMAP_DECODE_MAX_WORKER = i;
    }

    private ImageDecoder() {
    }

    static void clearCacheFiles() {
        THUMB_CACHE.clearCacheFiles();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:34|35|82|79|29|28) */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x006d, code lost:
        throw new org.xutils.common.Callback.CancelledException("cancelled during decode image");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0093, code lost:
        r1 = decodeBitmap(r6, r7, r8);
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:28:0x004e */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x004e A[LOOP:0: B:28:0x004e->B:79:0x004e, LOOP_START, SYNTHETIC] */
    static Drawable decodeFileWithLock(final File file, final ImageOptions imageOptions, Callback.Cancelable cancelable) throws IOException {
        Movie decodeGif;
        if (file == null || !file.exists() || file.length() < 1) {
            return null;
        }
        if (cancelable != null && cancelable.isCancelled()) {
            throw new Callback.CancelledException("cancelled during decode image");
        } else if (imageOptions.isIgnoreGif() || !isGif(file)) {
            try {
                synchronized (bitmapDecodeLock) {
                    while (bitmapDecodeWorker.get() >= BITMAP_DECODE_MAX_WORKER && (cancelable == null || !cancelable.isCancelled())) {
                        bitmapDecodeLock.wait();
                    }
                }
                if (cancelable == null || !cancelable.isCancelled()) {
                    bitmapDecodeWorker.incrementAndGet();
                    final Bitmap thumbCache = imageOptions.isCompress() ? getThumbCache(file, imageOptions) : null;
                    if (thumbCache == null && thumbCache != null && imageOptions.isCompress()) {
                        THUMB_CACHE_EXECUTOR.execute(new Runnable() {
                            /* class org.xutils.image.ImageDecoder.RunnableC52281 */

                            public void run() {
                                ImageDecoder.saveThumbCache(file, imageOptions, thumbCache);
                            }
                        });
                    }
                    bitmapDecodeWorker.decrementAndGet();
                    synchronized (bitmapDecodeLock) {
                        bitmapDecodeLock.notifyAll();
                    }
                    if (thumbCache != null) {
                        return new ReusableBitmapDrawable(C5236x.app().getResources(), thumbCache);
                    }
                    return null;
                }
                throw new Callback.CancelledException("cancelled during decode image");
            } catch (Throwable th) {
                bitmapDecodeWorker.decrementAndGet();
                synchronized (bitmapDecodeLock) {
                    bitmapDecodeLock.notifyAll();
                    throw th;
                }
            }
        } else {
            synchronized (gifDecodeLock) {
                decodeGif = decodeGif(file, imageOptions, cancelable);
            }
            if (decodeGif != null) {
                return new GifDrawable(decodeGif, (int) file.length());
            }
            return null;
        }
    }

    /* JADX INFO: finally extract failed */
    public static boolean isGif(File file) {
        Throwable th;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                boolean equals = Arrays.equals(GIF_HEADER, IOUtil.readBytes(fileInputStream, 0, 3));
                IOUtil.closeQuietly(fileInputStream);
                return equals;
            } catch (Throwable th2) {
                th = th2;
                try {
                    LogUtil.m3353e(th.getMessage(), th);
                    IOUtil.closeQuietly(fileInputStream);
                    return false;
                } catch (Throwable th3) {
                    IOUtil.closeQuietly(fileInputStream);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
            LogUtil.m3353e(th.getMessage(), th);
            IOUtil.closeQuietly(fileInputStream);
            return false;
        }
    }

    public static Bitmap decodeBitmap(File file, ImageOptions imageOptions, Callback.Cancelable cancelable) throws IOException {
        if (file == null || !file.exists() || file.length() < 1) {
            return null;
        }
        if (imageOptions == null) {
            imageOptions = ImageOptions.DEFAULT;
        }
        if (imageOptions.getMaxWidth() <= 0 || imageOptions.getMaxHeight() <= 0) {
            imageOptions.optimizeMaxSize(null);
        }
        if (cancelable != null) {
            try {
                if (cancelable.isCancelled()) {
                    throw new Callback.CancelledException("cancelled during decode image");
                }
            } catch (IOException e) {
                throw e;
            } catch (Throwable th) {
                LogUtil.m3353e(th.getMessage(), th);
                return null;
            }
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inPurgeable = true;
        options.inInputShareable = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int i = 0;
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = imageOptions.getConfig();
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        int width = imageOptions.getWidth();
        int height = imageOptions.getHeight();
        if (imageOptions.isAutoRotate()) {
            i = getRotateAngle(file.getAbsolutePath());
            if ((i / 90) % 2 == 1) {
                i2 = options.outHeight;
                i3 = options.outWidth;
            }
        }
        if (!imageOptions.isCrop() && width > 0 && height > 0) {
            if ((i / 90) % 2 == 1) {
                options.outWidth = height;
                options.outHeight = width;
            } else {
                options.outWidth = width;
                options.outHeight = height;
            }
        }
        options.inSampleSize = calculateSampleSize(i2, i3, imageOptions.getMaxWidth(), imageOptions.getMaxHeight());
        if (cancelable != null) {
            if (cancelable.isCancelled()) {
                throw new Callback.CancelledException("cancelled during decode image");
            }
        }
        Bitmap decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        if (decodeFile == null) {
            throw new IOException("decode image error");
        } else if (cancelable == null || !cancelable.isCancelled()) {
            if (i != 0) {
                decodeFile = rotate(decodeFile, i, true);
            }
            if (cancelable == null || !cancelable.isCancelled()) {
                if (imageOptions.isCrop() && width > 0 && height > 0) {
                    decodeFile = cut2ScaleSize(decodeFile, width, height, true);
                }
                if (decodeFile == null) {
                    throw new IOException("decode image error");
                } else if (cancelable == null || !cancelable.isCancelled()) {
                    if (imageOptions.isCircular()) {
                        decodeFile = cut2Circular(decodeFile, true);
                    } else if (imageOptions.getRadius() > 0) {
                        decodeFile = cut2RoundCorner(decodeFile, imageOptions.getRadius(), imageOptions.isSquare(), true);
                    } else if (imageOptions.isSquare()) {
                        decodeFile = cut2Square(decodeFile, true);
                    }
                    if (decodeFile != null) {
                        return decodeFile;
                    }
                    throw new IOException("decode image error");
                } else {
                    throw new Callback.CancelledException("cancelled during decode image");
                }
            } else {
                throw new Callback.CancelledException("cancelled during decode image");
            }
        } else {
            throw new Callback.CancelledException("cancelled during decode image");
        }
    }

    public static Movie decodeGif(File file, ImageOptions imageOptions, Callback.Cancelable cancelable) throws IOException {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        if (file == null || !file.exists() || file.length() < 1) {
            return null;
        }
        if (cancelable != null) {
            try {
                if (cancelable.isCancelled()) {
                    throw new Callback.CancelledException("cancelled during decode image");
                }
            } catch (IOException e) {
                throw e;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = null;
                try {
                    LogUtil.m3353e(th.getMessage(), th);
                    return null;
                } finally {
                    IOUtil.closeQuietly(bufferedInputStream);
                }
            }
        }
        bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 16384);
        try {
            bufferedInputStream.mark(16384);
            Movie decodeStream = Movie.decodeStream(bufferedInputStream);
            if (decodeStream != null) {
                IOUtil.closeQuietly(bufferedInputStream);
                return decodeStream;
            }
            throw new IOException("decode image error");
        } catch (IOException e2) {
            throw e2;
        } catch (Throwable th3) {
            th = th3;
            LogUtil.m3353e(th.getMessage(), th);
            return null;
        }
    }

    public static int calculateSampleSize(int i, int i2, int i3, int i4) {
        int i5;
        int i6 = 1;
        if (i > i3 || i2 > i4) {
            if (i > i2) {
                i5 = Math.round(((float) i2) / ((float) i4));
            } else {
                i5 = Math.round(((float) i) / ((float) i3));
            }
            if (i5 >= 1) {
                i6 = i5;
            }
            float f = (float) (i * i2);
            while (f / ((float) (i6 * i6)) > ((float) (i3 * i4 * 2))) {
                i6++;
            }
        }
        return i6;
    }

    public static Bitmap cut2Square(Bitmap bitmap, boolean z) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == height) {
            return bitmap;
        }
        int min = Math.min(width, height);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, (width - min) / 2, (height - min) / 2, min, min);
        if (createBitmap == null) {
            return bitmap;
        }
        if (z && createBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static Bitmap cut2Circular(Bitmap bitmap, boolean z) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int min = Math.min(width, height);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        if (createBitmap == null) {
            return bitmap;
        }
        Canvas canvas = new Canvas(createBitmap);
        float f = (float) (min / 2);
        canvas.drawCircle(f, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (float) ((min - width) / 2), (float) ((min - height) / 2), paint);
        if (z) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static Bitmap cut2RoundCorner(Bitmap bitmap, int i, boolean z, boolean z2) {
        int i2;
        int i3;
        if (i <= 0) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (z) {
            i2 = Math.min(width, height);
            i3 = i2;
        } else {
            i2 = width;
            i3 = height;
        }
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        if (createBitmap == null) {
            return bitmap;
        }
        Canvas canvas = new Canvas(createBitmap);
        float f = (float) i;
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, (float) i2, (float) i3), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (float) ((i2 - width) / 2), (float) ((i3 - height) / 2), paint);
        if (z2) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static Bitmap cut2ScaleSize(Bitmap bitmap, int i, int i2, boolean z) {
        int i3;
        int i4;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == i && height == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float f = (float) i;
        float f2 = (float) width;
        float f3 = f / f2;
        float f4 = (float) i2;
        float f5 = (float) height;
        float f6 = f4 / f5;
        if (f3 > f6) {
            float f7 = f4 / f3;
            height = (int) ((f5 + f7) / 2.0f);
            i4 = (int) ((f5 - f7) / 2.0f);
            i3 = 0;
        } else {
            float f8 = f / f6;
            i3 = (int) ((f2 - f8) / 2.0f);
            width = (int) ((f2 + f8) / 2.0f);
            f3 = f6;
            i4 = 0;
        }
        matrix.setScale(f3, f3);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, i3, i4, width - i3, height - i4, matrix, true);
        if (createBitmap == null) {
            return bitmap;
        }
        if (z && createBitmap != bitmap) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027 A[ADDED_TO_REGION] */
    public static Bitmap rotate(Bitmap bitmap, int i, boolean z) {
        Bitmap bitmap2;
        if (i != 0) {
            Matrix matrix = new Matrix();
            matrix.setRotate((float) i);
            try {
                bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            } catch (Throwable th) {
                LogUtil.m3353e(th.getMessage(), th);
            }
            if (bitmap2 != null) {
                return bitmap;
            }
            if (z && bitmap2 != bitmap) {
                bitmap.recycle();
            }
            return bitmap2;
        }
        bitmap2 = null;
        if (bitmap2 != null) {
        }
    }

    public static int getRotateAngle(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(android.support.media.ExifInterface.TAG_ORIENTATION, 0);
            if (attributeInt == 3) {
                return SubsamplingScaleImageView.ORIENTATION_180;
            }
            if (attributeInt == 6) {
                return 90;
            }
            if (attributeInt != 8) {
                return 0;
            }
            return 270;
        } catch (Throwable th) {
            LogUtil.m3353e(th.getMessage(), th);
            return 0;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: org.xutils.cache.DiskCacheFile */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: org.xutils.cache.DiskCacheFile */
    /* JADX WARN: Multi-variable type inference failed */
    /* access modifiers changed from: private */
    public static void saveThumbCache(File file, ImageOptions imageOptions, Bitmap bitmap) {
        DiskCacheFile diskCacheFile;
        Throwable th;
        FileOutputStream fileOutputStream;
        DiskCacheEntity diskCacheEntity = new DiskCacheEntity();
        diskCacheEntity.setKey(file.getAbsolutePath() + "@" + file.lastModified() + imageOptions.toString());
        FileOutputStream fileOutputStream2 = null;
        try {
            DiskCacheFile createDiskCacheFile = THUMB_CACHE.createDiskCacheFile(diskCacheEntity);
            if (createDiskCacheFile != null) {
                try {
                    fileOutputStream = new FileOutputStream(createDiskCacheFile);
                } catch (Throwable th2) {
                    fileOutputStream = null;
                    th = th2;
                    diskCacheFile = createDiskCacheFile;
                    try {
                        IOUtil.deleteFileOrDir(diskCacheFile);
                        LogUtil.m3359w(th.getMessage(), th);
                    } finally {
                        IOUtil.closeQuietly(diskCacheFile);
                        IOUtil.closeQuietly(fileOutputStream);
                    }
                }
                try {
                    bitmap.compress(supportWebP ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.PNG, 80, fileOutputStream);
                    fileOutputStream.flush();
                    createDiskCacheFile = createDiskCacheFile.commit();
                    fileOutputStream2 = fileOutputStream;
                } catch (Throwable th3) {
                    th = th3;
                    diskCacheFile = createDiskCacheFile;
                    IOUtil.deleteFileOrDir(diskCacheFile);
                    LogUtil.m3359w(th.getMessage(), th);
                }
            }
            IOUtil.closeQuietly(createDiskCacheFile);
            IOUtil.closeQuietly(fileOutputStream2);
        } catch (Throwable th4) {
            fileOutputStream = null;
            th = th4;
            diskCacheFile = fileOutputStream;
            IOUtil.deleteFileOrDir(diskCacheFile);
            LogUtil.m3359w(th.getMessage(), th);
        }
    }

    private static Bitmap getThumbCache(File file, ImageOptions imageOptions) {
        DiskCacheFile diskCacheFile;
        Throwable th;
        try {
            diskCacheFile = THUMB_CACHE.getDiskCacheFile(file.getAbsolutePath() + "@" + file.lastModified() + imageOptions.toString());
            if (diskCacheFile != null) {
                try {
                    if (diskCacheFile.exists()) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = false;
                        options.inPurgeable = true;
                        options.inInputShareable = true;
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        Bitmap decodeFile = BitmapFactory.decodeFile(diskCacheFile.getAbsolutePath(), options);
                        IOUtil.closeQuietly(diskCacheFile);
                        return decodeFile;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        LogUtil.m3359w(th.getMessage(), th);
                        IOUtil.closeQuietly(diskCacheFile);
                        return null;
                    } catch (Throwable th3) {
                        IOUtil.closeQuietly(diskCacheFile);
                        throw th3;
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            diskCacheFile = null;
            LogUtil.m3359w(th.getMessage(), th);
            IOUtil.closeQuietly(diskCacheFile);
            return null;
        }
        IOUtil.closeQuietly(diskCacheFile);
        return null;
    }
}
