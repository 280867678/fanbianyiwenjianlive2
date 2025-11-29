package com.bilibili.boxing.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* compiled from: ImageCompressor.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: b  reason: collision with root package name */
    public static final long f3399b = 1048576;

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f3400c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: d  reason: collision with root package name */
    private static final int f3401d = 3024;
    private static final int e = 4032;
    private static final long f = 307200;
    private static final String g = "compress-";

    /* renamed from: a  reason: collision with root package name */
    private File f3402a;

    public f(@NonNull File file) {
        if (file != null) {
            this.f3402a = new File(file.getAbsolutePath() + File.separator + ".compress" + File.separator);
        }
    }

    private File d(File file) throws IOException {
        File b2 = b(file);
        if (!this.f3402a.exists()) {
            this.f3402a.mkdirs();
        }
        d.a("compress out file : " + b2);
        b2.createNewFile();
        return b2;
    }

    private boolean e(File file) {
        return file != null && file.exists() && file.isFile() && file.length() > 0;
    }

    public File a(@NonNull File file) throws IOException, NullPointerException, IllegalArgumentException {
        return a(file, f);
    }

    @Nullable
    public File b(File file) {
        String c2 = c(file);
        if (TextUtils.isEmpty(c2)) {
            return null;
        }
        return new File(c2);
    }

    @Nullable
    public String c(File file) {
        return b(file.getAbsolutePath());
    }

    public File a(@NonNull File file, long j) throws IOException, NullPointerException, IllegalArgumentException {
        int i;
        if (!file.exists()) {
            throw new IllegalArgumentException("file not found : " + file.getAbsolutePath());
        } else if (!e(file)) {
            throw new IllegalArgumentException("file is not a legal file : " + file.getAbsolutePath());
        } else if (this.f3402a != null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            String absolutePath = file.getAbsolutePath();
            int a2 = b.a(absolutePath);
            BitmapFactory.decodeFile(absolutePath, options);
            int i2 = options.outWidth;
            if (i2 <= 0 || (i = options.outHeight) <= 0) {
                throw new IllegalArgumentException("file is not a legal bitmap with 0 with or 0 height : " + file.getAbsolutePath());
            }
            File d2 = d(file);
            if (d2 != null) {
                if (!b(i2, i)) {
                    int[] a3 = a(i2, i);
                    Bitmap a4 = a(absolutePath, a3[0], a3[1]);
                    Bitmap a5 = a(a2, a4);
                    if (a4 != a5) {
                        a4.recycle();
                    }
                    a(a5, d2);
                    a5.recycle();
                    a(d2, j, 20);
                } else {
                    if (options.outHeight >= e && options.outWidth >= f3401d) {
                        options.inSampleSize = 2;
                    }
                    options.inJustDecodeBounds = false;
                    Bitmap decodeFile = BitmapFactory.decodeFile(absolutePath, options);
                    Bitmap a6 = a(a2, decodeFile);
                    if (decodeFile != a6) {
                        decodeFile.recycle();
                    }
                    a(decodeFile, d2);
                    a6.recycle();
                    a(d2, 1048576L, 50);
                }
                d.a("compress suc: " + d2.getAbsolutePath());
                return d2;
            }
            throw new NullPointerException("the compressed file create fail, the compressed path is null.");
        } else {
            throw new NullPointerException("the external cache dir is null");
        }
    }

    public f(@NonNull Context context) {
        if (context != null) {
            String a2 = c.a(context);
            if (!TextUtils.isEmpty(a2)) {
                this.f3402a = new File(a2 + File.separator + ".compress" + File.separator);
                return;
            }
            throw new IllegalStateException("the cache dir is null");
        }
    }

    @Nullable
    public String b(String str) {
        try {
            return this.f3402a + File.separator + g + a(str.getBytes("UTF-8")) + ".jpg";
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    private boolean b(int i, int i2) {
        return i / i2 >= 3 || i2 / i >= 3;
    }

    private Bitmap a(int i, Bitmap bitmap) {
        if (i == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    private void a(Bitmap bitmap, File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        try {
            fileOutputStream.flush();
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
                d.a("IOException when saving a bitmap");
            }
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (IOException unused2) {
                d.a("IOException when saving a bitmap");
            }
            throw th;
        }
    }

    private int[] a(int i, int i2) {
        if (i % 2 == 1) {
            i++;
        }
        if (i2 % 2 == 1) {
            i2++;
        }
        int[] iArr = {i, i2};
        int i3 = i > i2 ? i2 : i;
        if (i <= i2) {
            i = i2;
        }
        float f2 = i3 / i;
        if (f2 > 1.0f || f2 < 0.5625d) {
            double d2 = f2;
            if (d2 > 0.5625d || d2 <= 0.5d) {
                int ceil = (int) Math.ceil(i / (1280.0d / d2));
                i3 /= ceil;
                i /= ceil;
            } else if (i >= 1280) {
                int i4 = i / 1280;
                if (i4 == 0) {
                    i4 = 1;
                }
                i3 /= i4;
                i /= i4;
            }
        } else if (i >= 1664) {
            if (i >= 1664 && i < 4990) {
                i3 /= 2;
                i /= 2;
            } else if (i < 4990 || i >= 10240) {
                int i5 = i / 1280;
                if (i5 == 0) {
                    i5 = 1;
                }
                i3 /= i5;
                i /= i5;
            } else {
                i3 /= 4;
                i /= 4;
            }
        }
        iArr[0] = i3;
        iArr[1] = i;
        return iArr;
    }

    private Bitmap a(String str, int i, int i2) {
        int i3;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i4 = options.outHeight;
        int i5 = options.outWidth;
        if (i4 > i2 || i5 > i) {
            int i6 = i4 / 2;
            int i7 = i5 / 2;
            i3 = 1;
            while (i6 / i3 > i2 && i7 / i3 > i) {
                i3 *= 2;
            }
        } else {
            i3 = 1;
        }
        options.inSampleSize = i3;
        options.inJustDecodeBounds = false;
        int ceil = (int) Math.ceil(options.outHeight / i2);
        int ceil2 = (int) Math.ceil(options.outWidth / i);
        if (ceil > 1 || ceil2 > 1) {
            if (ceil > ceil2) {
                options.inSampleSize = ceil;
            } else {
                options.inSampleSize = ceil2;
            }
        }
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    private void a(File file, long j, int i) throws IOException {
        if (file.length() > j) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            d.a("source file size : " + file.length() + ",path : " + file);
            int i2 = 90;
            while (true) {
                a(file, byteArrayOutputStream, i2);
                long size = byteArrayOutputStream.size();
                d.a("compressed file size : " + size);
                if (i2 > i && size >= j) {
                    i2 -= 10;
                    byteArrayOutputStream.reset();
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byteArrayOutputStream.writeTo(fileOutputStream);
            byteArrayOutputStream.flush();
            fileOutputStream.close();
            byteArrayOutputStream.close();
        }
    }

    private void a(File file, OutputStream outputStream, int i) throws IOException, OutOfMemoryError {
        d.a("start compress quality... ");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        if (decodeFile != null) {
            decodeFile.compress(Bitmap.CompressFormat.JPEG, i, outputStream);
            decodeFile.recycle();
            return;
        }
        throw new NullPointerException("bitmap is null when compress by quality");
    }

    @Nullable
    public File a(String str) {
        String b2 = b(str);
        if (TextUtils.isEmpty(b2)) {
            return null;
        }
        return new File(b2);
    }

    public String a(byte[] bArr) {
        try {
            return a(bArr, MessageDigest.getInstance("MD5"));
        } catch (NoSuchAlgorithmException unused) {
            d.a("have no md5");
            return null;
        }
    }

    private String a(byte[] bArr, MessageDigest messageDigest) {
        messageDigest.update(bArr);
        byte[] digest = messageDigest.digest();
        char[] cArr = new char[digest.length * 2];
        int i = 0;
        for (byte b2 : digest) {
            int i2 = i + 1;
            char[] cArr2 = f3400c;
            cArr[i] = cArr2[(b2 >>> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b2 & 15];
        }
        return new String(cArr).toLowerCase(Locale.getDefault());
    }
}
