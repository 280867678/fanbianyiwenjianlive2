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
import android.support.p014f.C0460a;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.xutils.C21620x;
import org.xutils.cache.DiskCacheFile;
import org.xutils.cache.LruDiskCache;
import org.xutils.common.Callback;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;

/* loaded from: classes.dex */
public final class ImageDecoder {

    /* renamed from: a */
    private static final int f67015a;

    /* renamed from: b */
    private static final AtomicInteger f67016b = new AtomicInteger(0);

    /* renamed from: c */
    private static final Object f67017c = new Object();

    /* renamed from: d */
    private static final Object f67018d = new Object();

    /* renamed from: e */
    private static final byte[] f67019e = {71, 73, 70};

    /* renamed from: f */
    private static final Executor f67020f = new PriorityExecutor(1, true);

    /* renamed from: g */
    private static final LruDiskCache f67021g = LruDiskCache.getDiskCache("xUtils_img_thumb");

    /* renamed from: h */
    private static final boolean f67022h;

    static {
        boolean z = false;
        int i = 1;
        if (Build.VERSION.SDK_INT > 16) {
            z = true;
        }
        f67022h = z;
        if (Runtime.getRuntime().availableProcessors() > 4) {
            i = 2;
        }
        f67015a = i;
    }

    private ImageDecoder() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m897a() {
        f67021g.clearCacheFiles();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Drawable m894a(final File file, final ImageOptions imageOptions, Callback.Cancelable cancelable) throws IOException {
        final Bitmap bitmap;
        Movie decodeGif;
        if (file == null || !file.exists() || file.length() < 1) {
            return null;
        }
        if (cancelable != null && cancelable.isCancelled()) {
            throw new Callback.CancelledException("cancelled during decode image");
        } else if (imageOptions.isIgnoreGif() || !isGif(file)) {
            try {
                synchronized (f67017c) {
                    while (f67016b.get() >= f67015a && (cancelable == null || !cancelable.isCancelled())) {
                        try {
                            f67017c.wait();
                        } catch (InterruptedException unused) {
                            throw new Callback.CancelledException("cancelled during decode image");
                        } catch (Throwable unused2) {
                        }
                    }
                }
                if (cancelable != null && cancelable.isCancelled()) {
                    throw new Callback.CancelledException("cancelled during decode image");
                }
                f67016b.incrementAndGet();
                if (imageOptions.isCompress()) {
                    bitmap = m896a(file, imageOptions);
                } else {
                    bitmap = null;
                }
                if (bitmap == null && (bitmap = decodeBitmap(file, imageOptions, cancelable)) != null && imageOptions.isCompress()) {
                    f67020f.execute(new Runnable() { // from class: org.xutils.image.ImageDecoder.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ImageDecoder.m893b(file, imageOptions, bitmap);
                        }
                    });
                }
                f67016b.decrementAndGet();
                synchronized (f67017c) {
                    f67017c.notifyAll();
                }
                if (bitmap != null) {
                    return new C21616b(C21620x.app().getResources(), bitmap);
                }
                return null;
            } catch (Throwable th) {
                f67016b.decrementAndGet();
                synchronized (f67017c) {
                    f67017c.notifyAll();
                    throw th;
                }
            }
        } else {
            synchronized (f67018d) {
                decodeGif = decodeGif(file, imageOptions, cancelable);
            }
            if (decodeGif != null) {
                return new GifDrawable(decodeGif, (int) file.length());
            }
            return null;
        }
    }

    public static boolean isGif(File file) {
        Throwable th;
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                return Arrays.equals(f67019e, IOUtil.readBytes(fileInputStream, 0L, 3));
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream;
                try {
                    LogUtil.m973e(th.getMessage(), th);
                    IOUtil.closeQuietly(fileInputStream);
                    return false;
                } finally {
                    IOUtil.closeQuietly(fileInputStream);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cc, code lost:
        r11 = rotate(r11, r4, true);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap decodeBitmap(java.io.File r11, org.xutils.image.ImageOptions r12, org.xutils.common.Callback.Cancelable r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xutils.image.ImageDecoder.decodeBitmap(java.io.File, org.xutils.image.ImageOptions, org.xutils.common.Callback$Cancelable):android.graphics.Bitmap");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [long] */
    public static Movie decodeGif(File file, ImageOptions imageOptions, Callback.Cancelable cancelable) throws IOException {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        Closeable closeable = null;
        if (file != null && file.exists()) {
            ?? length = file.length();
            if (length >= 1) {
                try {
                    try {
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
                                LogUtil.m973e(th.getMessage(), th);
                                IOUtil.closeQuietly(bufferedInputStream);
                                return null;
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
                            LogUtil.m973e(th.getMessage(), th);
                            IOUtil.closeQuietly(bufferedInputStream);
                            return null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        closeable = length;
                        IOUtil.closeQuietly(closeable);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    IOUtil.closeQuietly(closeable);
                    throw th;
                }
            }
        }
        return null;
    }

    public static int calculateSampleSize(int i, int i2, int i3, int i4) {
        int i5;
        int i6 = 1;
        if (i > i3 || i2 > i4) {
            if (i > i2) {
                i5 = Math.round(i2 / i4);
            } else {
                i5 = Math.round(i / i3);
            }
            if (i5 >= 1) {
                i6 = i5;
            }
            while ((i * i2) / (i6 * i6) > i3 * i4 * 2) {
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
        int width;
        int height;
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        if (createBitmap == null) {
            return bitmap;
        }
        Canvas canvas = new Canvas(createBitmap);
        float f = min / 2;
        canvas.drawCircle(f, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (min - width) / 2, (min - height) / 2, paint);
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
        float f = i;
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, i2, i3), f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (i2 - width) / 2, (i3 - height) / 2, paint);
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
        float f = i;
        float f2 = width;
        float f3 = f / f2;
        float f4 = i2;
        float f5 = height;
        float f6 = f4 / f5;
        if (f3 > f6) {
            float f7 = f4 / f3;
            i4 = (int) ((f5 - f7) / 2.0f);
            height = (int) ((f5 + f7) / 2.0f);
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

    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap rotate(android.graphics.Bitmap r7, int r8, boolean r9) {
        /*
            if (r8 == 0) goto L24
            android.graphics.Matrix r5 = new android.graphics.Matrix
            r5.<init>()
            float r8 = (float) r8
            r5.setRotate(r8)
            r1 = 0
            r2 = 0
            int r3 = r7.getWidth()     // Catch: java.lang.Throwable -> L1c
            int r4 = r7.getHeight()     // Catch: java.lang.Throwable -> L1c
            r6 = 1
            r0 = r7
            android.graphics.Bitmap r8 = android.graphics.Bitmap.createBitmap(r0, r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L1c
            goto L25
        L1c:
            r8 = move-exception
            java.lang.String r0 = r8.getMessage()
            org.xutils.common.util.LogUtil.m973e(r0, r8)
        L24:
            r8 = 0
        L25:
            if (r8 == 0) goto L2f
            if (r9 == 0) goto L2e
            if (r8 == r7) goto L2e
            r7.recycle()
        L2e:
            r7 = r8
        L2f:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xutils.image.ImageDecoder.rotate(android.graphics.Bitmap, int, boolean):android.graphics.Bitmap");
    }

    public static int getRotateAngle(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(C0460a.f1921f, 0);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
            return 0;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:13:0x0052
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m893b(java.io.File r4, org.xutils.image.ImageOptions r5, android.graphics.Bitmap r6) {
        /*
            org.xutils.cache.DiskCacheEntity r0 = new org.xutils.cache.DiskCacheEntity
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r4.getAbsolutePath()
            r1.append(r2)
            java.lang.String r2 = "@"
            r1.append(r2)
            long r2 = r4.lastModified()
            r1.append(r2)
            java.lang.String r4 = r5.toString()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.setKey(r4)
            r4 = 0
            org.xutils.cache.LruDiskCache r5 = org.xutils.image.ImageDecoder.f67021g     // Catch: java.lang.Throwable -> L66
            org.xutils.cache.DiskCacheFile r5 = r5.createDiskCacheFile(r0)     // Catch: java.lang.Throwable -> L66
            if (r5 == 0) goto L5a
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L56
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L56
            boolean r4 = org.xutils.image.ImageDecoder.f67022h     // Catch: java.lang.Throwable -> L50
            if (r4 == 0) goto L40
            android.graphics.Bitmap$CompressFormat r4 = android.graphics.Bitmap.CompressFormat.WEBP     // Catch: java.lang.Throwable -> L50
            goto L42
        L40:
            android.graphics.Bitmap$CompressFormat r4 = android.graphics.Bitmap.CompressFormat.PNG     // Catch: java.lang.Throwable -> L50
        L42:
            r1 = 80
            r6.compress(r4, r1, r0)     // Catch: java.lang.Throwable -> L50
            r0.flush()     // Catch: java.lang.Throwable -> L50
            org.xutils.cache.DiskCacheFile r5 = r5.commit()     // Catch: java.lang.Throwable -> L50
            r4 = r0
            goto L5a
        L50:
            r4 = move-exception
            goto L6a
        L52:
            r6 = move-exception
            r0 = r4
            r4 = r6
            goto L7c
        L56:
            r6 = move-exception
            r0 = r4
            r4 = r6
            goto L6a
        L5a:
            org.xutils.common.util.IOUtil.closeQuietly(r5)
            org.xutils.common.util.IOUtil.closeQuietly(r4)
            goto L7a
        L61:
            r5 = move-exception
            r0 = r4
            r4 = r5
            r5 = r0
            goto L7c
        L66:
            r5 = move-exception
            r0 = r4
            r4 = r5
            r5 = r0
        L6a:
            org.xutils.common.util.IOUtil.deleteFileOrDir(r5)     // Catch: java.lang.Throwable -> L7b
            java.lang.String r6 = r4.getMessage()     // Catch: java.lang.Throwable -> L7b
            org.xutils.common.util.LogUtil.m967w(r6, r4)     // Catch: java.lang.Throwable -> L7b
            org.xutils.common.util.IOUtil.closeQuietly(r5)
            org.xutils.common.util.IOUtil.closeQuietly(r0)
        L7a:
            return
        L7b:
            r4 = move-exception
        L7c:
            org.xutils.common.util.IOUtil.closeQuietly(r5)
            org.xutils.common.util.IOUtil.closeQuietly(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xutils.image.ImageDecoder.m893b(java.io.File, org.xutils.image.ImageOptions, android.graphics.Bitmap):void");
    }

    /* renamed from: a */
    private static Bitmap m896a(File file, ImageOptions imageOptions) {
        Throwable th;
        DiskCacheFile diskCacheFile;
        try {
            diskCacheFile = f67021g.getDiskCacheFile(file.getAbsolutePath() + "@" + file.lastModified() + imageOptions.toString());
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
                        LogUtil.m967w(th.getMessage(), th);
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
        }
        IOUtil.closeQuietly(diskCacheFile);
        return null;
    }
}
