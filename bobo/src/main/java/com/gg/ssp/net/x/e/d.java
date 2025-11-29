package com.gg.ssp.net.x.e;

import android.annotation.SuppressLint;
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
import com.gg.ssp.net.x.a;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.a.c;
import com.gg.ssp.net.x.n.cache.DiskCacheEntity;
import com.gg.ssp.net.x.n.cache.DiskCacheFile;
import com.gg.ssp.net.x.n.cache.LruDiskCache;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ImageDecoder */
public final class d {
    private static final int a;
    private static final AtomicInteger b = new AtomicInteger(0);
    private static final Object c = new Object();
    private static final Object d = new Object();
    private static final byte[] e = {71, 73, 70};
    private static final Executor f = new com.gg.ssp.net.x.a.a.d(1, true);
    private static final LruDiskCache g = LruDiskCache.getDiskCache("ssp_img_thumb");

    static {
        int i = 1;
        if (Runtime.getRuntime().availableProcessors() > 4) {
            i = 2;
        }
        a = i;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:35|36|85|82|30|29) */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x006e, code lost:
        throw new com.gg.ssp.net.x.a.d("cancelled during decode image");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x004f */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x004f A[LOOP:0: B:29:0x004f->B:82:0x004f, LOOP_START, SYNTHETIC] */
    static Drawable a(File file, m mVar, c cVar) {
        Movie c2;
        if (file == null || !file.exists() || file.length() < 1) {
            return null;
        }
        if (cVar != null && cVar.isCancelled()) {
            throw new com.gg.ssp.net.x.a.d("cancelled during decode image");
        } else if (mVar.i() || !a(file)) {
            try {
                synchronized (c) {
                    while (b.get() >= a && (cVar == null || !cVar.isCancelled())) {
                        c.wait();
                    }
                }
                if (cVar == null || !cVar.isCancelled()) {
                    b.incrementAndGet();
                    Bitmap a2 = mVar.k() ? a(file, mVar) : null;
                    if (a2 == null && (a2 = b(file, mVar, cVar)) != null && mVar.k()) {
                        f.execute(new e(file, mVar, a2));
                    }
                    b.decrementAndGet();
                    synchronized (c) {
                        c.notifyAll();
                    }
                    if (a2 != null) {
                        return new q(a.b().getResources(), a2);
                    }
                    return null;
                }
                throw new com.gg.ssp.net.x.a.d("cancelled during decode image");
            } catch (Throwable th) {
                if (0 != 0) {
                    b.decrementAndGet();
                }
                synchronized (c) {
                    c.notifyAll();
                    throw th;
                }
            }
        } else {
            synchronized (d) {
                c2 = c(file, mVar, cVar);
            }
            if (c2 != null) {
                return new b(c2, (int) file.length());
            }
            return null;
        }
    }

    public static boolean a(File file) {
        Throwable th;
        Throwable th2;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                boolean equals = Arrays.equals(e, com.gg.ssp.net.x.a.b.d.a(fileInputStream2, 0, 3));
                com.gg.ssp.net.x.a.b.d.a((Closeable) fileInputStream2);
                return equals;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = fileInputStream2;
                com.gg.ssp.net.x.a.b.d.a((Closeable) fileInputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th2 = th4;
            f.b(th2.getMessage(), th2);
            com.gg.ssp.net.x.a.b.d.a((Closeable) fileInputStream);
            return false;
        }
    }

    public static Bitmap b(File file, m mVar, c cVar) {
        if (file == null || !file.exists() || file.length() < 1) {
            return null;
        }
        if (mVar == null) {
            mVar = m.a;
        }
        if (mVar.a() <= 0 || mVar.b() <= 0) {
            mVar.a(null);
        }
        if (cVar != null) {
            try {
                if (cVar.isCancelled()) {
                    throw new com.gg.ssp.net.x.a.d("cancelled during decode image");
                }
            } catch (com.gg.ssp.net.x.a.d e2) {
                throw e2;
            } catch (IOException e3) {
                throw e3;
            } catch (Throwable th) {
                f.b(th.getMessage(), th);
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
        options.inPreferredConfig = mVar.l();
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        int c2 = mVar.c();
        int d2 = mVar.d();
        if (mVar.j()) {
            i = a(file.getAbsolutePath());
            if ((i / 90) % 2 == 1) {
                i2 = options.outHeight;
                i3 = options.outWidth;
            }
        }
        if (!mVar.e() && c2 > 0 && d2 > 0) {
            if ((i / 90) % 2 == 1) {
                options.outWidth = d2;
                options.outHeight = c2;
            } else {
                options.outWidth = c2;
                options.outHeight = d2;
            }
        }
        options.inSampleSize = a(i2, i3, mVar.a(), mVar.b());
        if (cVar != null) {
            if (cVar.isCancelled()) {
                throw new com.gg.ssp.net.x.a.d("cancelled during decode image");
            }
        }
        Bitmap decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        if (decodeFile == null) {
            throw new IOException("decode image error");
        } else if (cVar == null || !cVar.isCancelled()) {
            if (i != 0) {
                decodeFile = a(decodeFile, i, true);
            }
            if (cVar == null || !cVar.isCancelled()) {
                if (mVar.e() && c2 > 0 && d2 > 0) {
                    decodeFile = a(decodeFile, c2, d2, true);
                }
                if (decodeFile == null) {
                    throw new IOException("decode image error");
                } else if (cVar == null || !cVar.isCancelled()) {
                    if (mVar.h()) {
                        decodeFile = b(decodeFile, true);
                    } else if (mVar.f() > 0) {
                        decodeFile = a(decodeFile, mVar.f(), mVar.g(), true);
                    } else if (mVar.g()) {
                        decodeFile = a(decodeFile, true);
                    }
                    if (decodeFile != null) {
                        return decodeFile;
                    }
                    throw new IOException("decode image error");
                } else {
                    throw new com.gg.ssp.net.x.a.d("cancelled during decode image");
                }
            } else {
                throw new com.gg.ssp.net.x.a.d("cancelled during decode image");
            }
        } else {
            throw new com.gg.ssp.net.x.a.d("cancelled during decode image");
        }
    }

    public static Movie c(File file, m mVar, c cVar) {
        if (file == null || !file.exists() || file.length() < 1) {
            return null;
        }
        if (cVar != null) {
            try {
                if (cVar.isCancelled()) {
                    throw new com.gg.ssp.net.x.a.d("cancelled during decode image");
                }
            } catch (com.gg.ssp.net.x.a.d e2) {
                throw e2;
            } catch (IOException e3) {
                throw e3;
            } catch (Throwable th) {
                f.b(th.getMessage(), th);
                return null;
            }
        }
        Movie decodeFile = Movie.decodeFile(file.getAbsolutePath());
        if (decodeFile != null) {
            return decodeFile;
        }
        throw new IOException("decode image error");
    }

    public static int a(int i, int i2, int i3, int i4) {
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
            float f2 = (float) (i * i2);
            while (f2 / ((float) (i6 * i6)) > ((float) (i3 * i4 * 2))) {
                i6++;
            }
        }
        return i6;
    }

    public static Bitmap a(Bitmap bitmap, boolean z) {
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

    public static Bitmap b(Bitmap bitmap, boolean z) {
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
        float f2 = (float) (min / 2);
        canvas.drawCircle(f2, f2, f2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (float) ((min - width) / 2), (float) ((min - height) / 2), paint);
        if (z) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static Bitmap a(Bitmap bitmap, int i, boolean z, boolean z2) {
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
        float f2 = (float) i;
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, (float) i2, (float) i3), f2, f2, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, (float) ((i2 - width) / 2), (float) ((i3 - height) / 2), paint);
        if (z2) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    public static Bitmap a(Bitmap bitmap, int i, int i2, boolean z) {
        int i3;
        int i4;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == i && height == i2) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float f2 = (float) i;
        float f3 = (float) width;
        float f4 = f2 / f3;
        float f5 = (float) i2;
        float f6 = (float) height;
        float f7 = f5 / f6;
        if (f4 > f7) {
            float f8 = f5 / f4;
            height = (int) ((f6 + f8) / 2.0f);
            i4 = (int) ((f6 - f8) / 2.0f);
            i3 = 0;
        } else {
            float f9 = f2 / f7;
            i3 = (int) ((f3 - f9) / 2.0f);
            width = (int) ((f3 + f9) / 2.0f);
            f4 = f7;
            i4 = 0;
        }
        matrix.setScale(f4, f4);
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
    public static Bitmap a(Bitmap bitmap, int i, boolean z) {
        Bitmap bitmap2;
        if (i != 0) {
            Matrix matrix = new Matrix();
            matrix.setRotate((float) i);
            try {
                bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            } catch (Throwable th) {
                f.b(th.getMessage(), th);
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

    @SuppressLint({"ExifInterface"})
    public static int a(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(android.support.media.ExifInterface.TAG_ORIENTATION, 0);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt == 6) {
                return 90;
            }
            if (attributeInt != 8) {
                return 0;
            }
            return 270;
        } catch (Throwable th) {
            f.b(th.getMessage(), th);
            return 0;
        }
    }

    /* access modifiers changed from: private */
    public static void b(File file, m mVar, Bitmap bitmap) {
        DiskCacheFile diskCacheFile;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        DiskCacheEntity diskCacheEntity = new DiskCacheEntity();
        diskCacheEntity.setKey(file.getAbsolutePath() + "@" + file.lastModified() + mVar.toString());
        FileOutputStream fileOutputStream2 = null;
        try {
            diskCacheFile = g.createDiskCacheFile(diskCacheEntity);
            if (diskCacheFile != null) {
                try {
                    fileOutputStream = new FileOutputStream(diskCacheFile);
                } catch (Throwable th3) {
                    fileOutputStream = null;
                    th = th3;
                    com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile);
                    com.gg.ssp.net.x.a.b.d.a(fileOutputStream);
                    throw th;
                }
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 80, fileOutputStream);
                    fileOutputStream.flush();
                    diskCacheFile = diskCacheFile.commit();
                    fileOutputStream2 = fileOutputStream;
                } catch (Throwable th4) {
                    th2 = th4;
                    com.gg.ssp.net.x.a.b.d.a((File) diskCacheFile);
                    f.c(th2.getMessage(), th2);
                    com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile);
                    com.gg.ssp.net.x.a.b.d.a(fileOutputStream);
                }
            }
            com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile);
            com.gg.ssp.net.x.a.b.d.a(fileOutputStream2);
        } catch (Throwable th5) {
            fileOutputStream = null;
            th = th5;
            diskCacheFile = null;
            com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile);
            com.gg.ssp.net.x.a.b.d.a(fileOutputStream);
            throw th;
        }
    }

    private static Bitmap a(File file, m mVar) {
        Throwable th;
        DiskCacheFile diskCacheFile;
        Throwable th2;
        DiskCacheFile diskCacheFile2 = null;
        try {
            diskCacheFile = g.getDiskCacheFile(file.getAbsolutePath() + "@" + file.lastModified() + mVar.toString());
            if (diskCacheFile != null) {
                try {
                    if (diskCacheFile.exists()) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = false;
                        options.inPurgeable = true;
                        options.inInputShareable = true;
                        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                        Bitmap decodeFile = BitmapFactory.decodeFile(diskCacheFile.getAbsolutePath(), options);
                        com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile);
                        return decodeFile;
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        f.c(th2.getMessage(), th2);
                        com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile);
                        return null;
                    } catch (Throwable th4) {
                        th = th4;
                        diskCacheFile2 = diskCacheFile;
                        com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile2);
                        throw th;
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile2);
            throw th;
        }
        com.gg.ssp.net.x.a.b.d.a((Closeable) diskCacheFile);
        return null;
    }
}
