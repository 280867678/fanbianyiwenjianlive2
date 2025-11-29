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
    public static final long f10564a = 1048576;

    /* renamed from: b */
    private static final char[] f10565b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: c */
    private static final int f10566c = 3024;

    /* renamed from: d */
    private static final int f10567d = 4032;

    /* renamed from: e */
    private static final long f10568e = 307200;

    /* renamed from: f */
    private static final String f10569f = "compress-";

    /* renamed from: g */
    private File f10570g;

    public ImageCompressor(@NonNull File file) {
        if (file != null) {
            this.f10570g = new File(file.getAbsolutePath() + File.separator + ".compress" + File.separator);
        }
    }

    public ImageCompressor(@NonNull Context context) {
        if (context != null) {
            String a = BoxingFileHelper.m27847a(context);
            if (!TextUtils.isEmpty(a)) {
                this.f10570g = new File(a + File.separator + ".compress" + File.separator);
                return;
            }
            throw new IllegalStateException("the cache dir is null");
        }
    }

    /* renamed from: a */
    public File m27835a(@NonNull File file) throws IOException, NullPointerException, IllegalArgumentException {
        return m27834a(file, f10568e);
    }

    /* renamed from: a */
    public File m27834a(@NonNull File file, long j) throws IOException, NullPointerException, IllegalArgumentException {
        if (!file.exists()) {
            throw new IllegalArgumentException("file not found : " + file.getAbsolutePath());
        } else if (!m27822e(file)) {
            throw new IllegalArgumentException("file is not a legal file : " + file.getAbsolutePath());
        } else if (this.f10570g != null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            String absolutePath = file.getAbsolutePath();
            int b = BoxingExifHelper.m27849b(absolutePath);
            BitmapFactory.decodeFile(absolutePath, options);
            if (options.outWidth <= 0 || options.outHeight <= 0) {
                throw new IllegalArgumentException("file is not a legal bitmap with 0 with or 0 height : " + file.getAbsolutePath());
            }
            int i = options.outWidth;
            int i2 = options.outHeight;
            File d = m27823d(file);
            if (d != null) {
                if (!m27827b(i, i2)) {
                    int[] a = m27838a(i, i2);
                    Bitmap a2 = m27830a(absolutePath, a[0], a[1]);
                    Bitmap a3 = m27837a(b, a2);
                    if (a2 != a3) {
                        a2.recycle();
                    }
                    m27836a(a3, d);
                    a3.recycle();
                    m27833a(d, j, 20);
                } else {
                    if (options.outHeight >= f10567d && options.outWidth >= f10566c) {
                        options.inSampleSize = 2;
                    }
                    options.inJustDecodeBounds = false;
                    Bitmap decodeFile = BitmapFactory.decodeFile(absolutePath, options);
                    Bitmap a4 = m27837a(b, decodeFile);
                    if (decodeFile != a4) {
                        decodeFile.recycle();
                    }
                    m27836a(decodeFile, d);
                    a4.recycle();
                    m27833a(d, 1048576L, 50);
                }
                BoxingLog.m27842a("compress suc: " + d.getAbsolutePath());
                return d;
            }
            throw new NullPointerException("the compressed file create fail, the compressed path is null.");
        } else {
            throw new NullPointerException("the external cache dir is null");
        }
    }

    /* renamed from: a */
    private Bitmap m27837a(int i, Bitmap bitmap) {
        if (i == 0) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* renamed from: a */
    private void m27836a(Bitmap bitmap, File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        try {
            fileOutputStream.flush();
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
                BoxingLog.m27842a("IOException when saving a bitmap");
            }
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (IOException unused2) {
                BoxingLog.m27842a("IOException when saving a bitmap");
            }
            throw th;
        }
    }

    /* renamed from: a */
    private int[] m27838a(int i, int i2) {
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
    private Bitmap m27830a(String str, int i, int i2) {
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
    private void m27833a(File file, long j, int i) throws IOException {
        if (file.length() > j) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            BoxingLog.m27842a("source file size : " + file.length() + ",path : " + file);
            int i2 = 90;
            while (true) {
                m27832a(file, byteArrayOutputStream, i2);
                long size = byteArrayOutputStream.size();
                BoxingLog.m27842a("compressed file size : " + size);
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
    private void m27832a(File file, OutputStream outputStream, int i) throws IOException, OutOfMemoryError {
        BoxingLog.m27842a("start compress quality... ");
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
    private File m27823d(File file) throws IOException {
        File b = m27826b(file);
        if (!this.f10570g.exists()) {
            this.f10570g.mkdirs();
        }
        BoxingLog.m27842a("compress out file : " + b);
        b.createNewFile();
        return b;
    }

    @Nullable
    /* renamed from: b */
    public File m27826b(File file) {
        String c = m27824c(file);
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        return new File(c);
    }

    @Nullable
    /* renamed from: a */
    public File m27831a(String str) {
        String b = m27825b(str);
        if (TextUtils.isEmpty(b)) {
            return null;
        }
        return new File(b);
    }

    @Nullable
    /* renamed from: c */
    public String m27824c(File file) {
        return m27825b(file.getAbsolutePath());
    }

    @Nullable
    /* renamed from: b */
    public String m27825b(String str) {
        try {
            return this.f10570g + File.separator + f10569f + m27829a(str.getBytes("UTF-8")) + ".jpg";
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* renamed from: a */
    public String m27829a(byte[] bArr) {
        try {
            return m27828a(bArr, MessageDigest.getInstance("MD5"));
        } catch (NoSuchAlgorithmException unused) {
            BoxingLog.m27842a("have no md5");
            return null;
        }
    }

    /* renamed from: a */
    private String m27828a(byte[] bArr, MessageDigest messageDigest) {
        messageDigest.update(bArr);
        byte[] digest = messageDigest.digest();
        char[] cArr = new char[digest.length * 2];
        int i = 0;
        for (byte b : digest) {
            int i2 = i + 1;
            char[] cArr2 = f10565b;
            cArr[i] = cArr2[(b >>> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr).toLowerCase(Locale.getDefault());
    }

    /* renamed from: b */
    private boolean m27827b(int i, int i2) {
        return i / i2 >= 3 || i2 / i >= 3;
    }

    /* renamed from: e */
    private boolean m27822e(File file) {
        return file != null && file.exists() && file.isFile() && file.length() > 0;
    }
}
