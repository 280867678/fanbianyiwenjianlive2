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

/* renamed from: com.bilibili.boxing.utils.f */
/* loaded from: classes.dex */
public class ImageCompressor {

    /* renamed from: a */
    public static final long f12082a = 1048576;

    /* renamed from: b */
    private static final char[] f12083b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: c */
    private static final int f12084c = 3024;

    /* renamed from: d */
    private static final int f12085d = 4032;

    /* renamed from: e */
    private static final long f12086e = 307200;

    /* renamed from: f */
    private static final String f12087f = "compress-";

    /* renamed from: g */
    private File f12088g;

    public ImageCompressor(@NonNull File file) {
        if (file != null) {
            this.f12088g = new File(file.getAbsolutePath() + File.separator + ".compress" + File.separator);
        }
    }

    public ImageCompressor(@NonNull Context context) {
        if (context != null) {
            String a = BoxingFileHelper.m31726a(context);
            if (!TextUtils.isEmpty(a)) {
                this.f12088g = new File(a + File.separator + ".compress" + File.separator);
                return;
            }
            throw new IllegalStateException("the cache dir is null");
        }
    }

    /* renamed from: a */
    public File m31714a(@NonNull File file) throws IOException, NullPointerException, IllegalArgumentException {
        return m31713a(file, f12086e);
    }

    /* renamed from: a */
    public File m31713a(@NonNull File file, long j) throws IOException, NullPointerException, IllegalArgumentException {
        if (!file.exists()) {
            throw new IllegalArgumentException("file not found : " + file.getAbsolutePath());
        } else if (!m31701e(file)) {
            throw new IllegalArgumentException("file is not a legal file : " + file.getAbsolutePath());
        } else if (this.f12088g != null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            String absolutePath = file.getAbsolutePath();
            int b = BoxingExifHelper.m31728b(absolutePath);
            BitmapFactory.decodeFile(absolutePath, options);
            if (options.outWidth <= 0 || options.outHeight <= 0) {
                throw new IllegalArgumentException("file is not a legal bitmap with 0 with or 0 height : " + file.getAbsolutePath());
            }
            int i = options.outWidth;
            int i2 = options.outHeight;
            File d = m31702d(file);
            if (d != null) {
                if (!m31706b(i, i2)) {
                    int[] a = m31717a(i, i2);
                    Bitmap a2 = m31709a(absolutePath, a[0], a[1]);
                    Bitmap a3 = m31716a(b, a2);
                    if (a2 != a3) {
                        a2.recycle();
                    }
                    m31715a(a3, d);
                    a3.recycle();
                    m31712a(d, j, 20);
                } else {
                    if (options.outHeight >= f12085d && options.outWidth >= f12084c) {
                        options.inSampleSize = 2;
                    }
                    options.inJustDecodeBounds = false;
                    Bitmap decodeFile = BitmapFactory.decodeFile(absolutePath, options);
                    Bitmap a4 = m31716a(b, decodeFile);
                    if (decodeFile != a4) {
                        decodeFile.recycle();
                    }
                    m31715a(decodeFile, d);
                    a4.recycle();
                    m31712a(d, 1048576L, 50);
                }
                BoxingLog.m31721a("compress suc: " + d.getAbsolutePath());
                return d;
            }
            throw new NullPointerException("the compressed file create fail, the compressed path is null.");
        } else {
            throw new NullPointerException("the external cache dir is null");
        }
    }

    /* renamed from: a */
    private Bitmap m31716a(int i, Bitmap bitmap) {
        if (i == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* renamed from: a */
    private void m31715a(Bitmap bitmap, File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        try {
            fileOutputStream.flush();
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
                BoxingLog.m31721a("IOException when saving a bitmap");
            }
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (IOException unused2) {
                BoxingLog.m31721a("IOException when saving a bitmap");
            }
            throw th;
        }
    }

    /* renamed from: a */
    private int[] m31717a(int i, int i2) {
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
        float f = i3 / i;
        if (f > 1.0f || f < 0.5625d) {
            double d = f;
            if (d > 0.5625d || d <= 0.5d) {
                int ceil = (int) Math.ceil(i / (1280.0d / d));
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

    /* renamed from: a */
    private Bitmap m31709a(String str, int i, int i2) {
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

    /* renamed from: a */
    private void m31712a(File file, long j, int i) throws IOException {
        if (file.length() > j) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            BoxingLog.m31721a("source file size : " + file.length() + ",path : " + file);
            int i2 = 90;
            while (true) {
                m31711a(file, byteArrayOutputStream, i2);
                long size = byteArrayOutputStream.size();
                BoxingLog.m31721a("compressed file size : " + size);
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

    /* renamed from: a */
    private void m31711a(File file, OutputStream outputStream, int i) throws IOException, OutOfMemoryError {
        BoxingLog.m31721a("start compress quality... ");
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

    /* renamed from: d */
    private File m31702d(File file) throws IOException {
        File b = m31705b(file);
        if (!this.f12088g.exists()) {
            this.f12088g.mkdirs();
        }
        BoxingLog.m31721a("compress out file : " + b);
        b.createNewFile();
        return b;
    }

    @Nullable
    /* renamed from: b */
    public File m31705b(File file) {
        String c = m31703c(file);
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        return new File(c);
    }

    @Nullable
    /* renamed from: a */
    public File m31710a(String str) {
        String b = m31704b(str);
        if (TextUtils.isEmpty(b)) {
            return null;
        }
        return new File(b);
    }

    @Nullable
    /* renamed from: c */
    public String m31703c(File file) {
        return m31704b(file.getAbsolutePath());
    }

    @Nullable
    /* renamed from: b */
    public String m31704b(String str) {
        try {
            return this.f12088g + File.separator + f12087f + m31708a(str.getBytes("UTF-8")) + ".jpg";
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public String m31708a(byte[] bArr) {
        try {
            return m31707a(bArr, MessageDigest.getInstance("MD5"));
        } catch (NoSuchAlgorithmException unused) {
            BoxingLog.m31721a("have no md5");
            return null;
        }
    }

    /* renamed from: a */
    private String m31707a(byte[] bArr, MessageDigest messageDigest) {
        messageDigest.update(bArr);
        byte[] digest = messageDigest.digest();
        char[] cArr = new char[digest.length * 2];
        int i = 0;
        for (byte b : digest) {
            int i2 = i + 1;
            char[] cArr2 = f12083b;
            cArr[i] = cArr2[(b >>> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr).toLowerCase(Locale.getDefault());
    }

    /* renamed from: b */
    private boolean m31706b(int i, int i2) {
        return i / i2 >= 3 || i2 / i >= 3;
    }

    /* renamed from: e */
    private boolean m31701e(File file) {
        return file != null && file.exists() && file.isFile() && file.length() > 0;
    }
}
