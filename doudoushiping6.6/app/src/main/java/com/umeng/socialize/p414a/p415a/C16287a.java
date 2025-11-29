package com.umeng.socialize.p414a.p415a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.umeng.socialize.media.UMImage;
import com.umeng.socialize.net.utils.C16442a;
import com.umeng.socialize.p414a.p416b.C16288a;
import com.umeng.socialize.p414a.p416b.C16291b;
import com.umeng.socialize.p414a.p416b.C16292c;
import com.umeng.socialize.p414a.p416b.C16293d;
import com.umeng.socialize.utils.C16504c;
import com.umeng.socialize.utils.C16506e;
import com.umeng.socialize.utils.C16508g;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: com.umeng.socialize.a.a.a */
/* loaded from: classes5.dex */
public class C16287a {
    static {
        C16288a.m23302a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.graphics.Bitmap] */
    /* renamed from: b */
    private static byte[] m23308b(Bitmap bitmap, Bitmap.CompressFormat compressFormat) {
        Throwable th;
        Exception e;
        ByteArrayOutputStream byteArrayOutputStream;
        if (bitmap != 0) {
            ?? isRecycled = bitmap.isRecycled();
            try {
                if (isRecycled == 0) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            int i = 100;
                            float rowBytes = (bitmap.getRowBytes() * bitmap.getHeight()) / 1024;
                            if (rowBytes > C16292c.f50773g) {
                                i = (int) ((C16292c.f50773g / rowBytes) * 100);
                            }
                            C16504c.m22574c("BitmapUtil", "compress quality:" + i);
                            bitmap.compress(compressFormat, i, byteArrayOutputStream);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e2) {
                                C16504c.m22575c("bitmap2Bytes exception:" + e2.getMessage());
                            }
                            return byteArray;
                        } catch (Exception e3) {
                            e = e3;
                            C16504c.m22575c(e.getMessage());
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (IOException e4) {
                                    C16504c.m22575c("bitmap2Bytes exception:" + e4.getMessage());
                                }
                            }
                            return null;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        isRecycled = 0;
                        if (isRecycled != 0) {
                            try {
                                isRecycled.close();
                            } catch (IOException e6) {
                                C16504c.m22575c("bitmap2Bytes exception:" + e6.getMessage());
                            }
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    /* renamed from: d */
    private static BitmapFactory.Options m23304d(byte[] bArr) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        int ceil = (int) Math.ceil(options.outWidth / UMImage.f51164i);
        int ceil2 = (int) Math.ceil(options.outHeight / UMImage.f51165j);
        if (ceil2 <= 1 || ceil <= 1) {
            if (ceil2 > 2) {
                options.inSampleSize = ceil2;
            } else if (ceil > 2) {
                options.inSampleSize = ceil;
            }
        } else if (ceil2 > ceil) {
            options.inSampleSize = ceil2;
        } else {
            options.inSampleSize = ceil;
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    /* renamed from: a */
    public static byte[] m23316a(UMImage uMImage, int i) {
        if (uMImage == null || uMImage.m23097l() == null || m23317a(uMImage) < i) {
            return uMImage.m23097l();
        }
        if (uMImage.f51172g == UMImage.CompressStyle.QUALITY) {
            return m23311a(uMImage.m23097l(), i, uMImage.f51173h);
        }
        try {
            byte[] l = uMImage.m23097l();
            if (l.length <= 0) {
                return uMImage.m23097l();
            }
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(l, 0, l.length);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(l, 0, l.length);
            while (byteArrayOutputStream.toByteArray().length > i) {
                double length = l.length;
                Double.isNaN(length);
                double d = i;
                Double.isNaN(d);
                double sqrt = Math.sqrt((length * 1.0d) / d);
                double width = decodeByteArray.getWidth();
                Double.isNaN(width);
                int i2 = (int) (width / sqrt);
                double height = decodeByteArray.getHeight();
                Double.isNaN(height);
                decodeByteArray = Bitmap.createScaledBitmap(decodeByteArray, i2, (int) (height / sqrt), true);
                byteArrayOutputStream.reset();
                decodeByteArray.compress(uMImage.f51173h, 100, byteArrayOutputStream);
                l = byteArrayOutputStream.toByteArray();
            }
            if (byteArrayOutputStream.toByteArray().length > i) {
                return null;
            }
            return l;
        } catch (Error e) {
            C16504c.m22575c(C16508g.f51792y + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m23313a(String str) {
        return C16442a.m22814c(str);
    }

    /* renamed from: a */
    public static Bitmap m23312a(byte[] bArr) {
        if (bArr != null) {
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }
        return null;
    }

    /* renamed from: b */
    public static File m23306b(byte[] bArr) {
        try {
            return m23309a(bArr, C16291b.m23297a().m23295b());
        } catch (IOException e) {
            C16504c.m22575c("binary2File:" + e.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    private static File m23309a(byte[] bArr, File file) {
        Throwable th;
        Exception e;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                } catch (IOException unused) {
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            bufferedOutputStream.write(bArr);
            bufferedOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            bufferedOutputStream2 = bufferedOutputStream;
            C16504c.m22575c(C16508g.f51770c + e.getMessage());
            if (bufferedOutputStream2 != null) {
                bufferedOutputStream2.close();
            }
            return file;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream2 = bufferedOutputStream;
            if (bufferedOutputStream2 != null) {
                try {
                    bufferedOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
        return file;
    }

    /* renamed from: a */
    public static byte[] m23321a(Bitmap bitmap, Bitmap.CompressFormat compressFormat) {
        return m23308b(bitmap, compressFormat);
    }

    /* renamed from: a */
    static Bitmap m23320a(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return createBitmap;
    }

    /* renamed from: a */
    public static byte[] m23323a(Context context, int i, boolean z, Bitmap.CompressFormat compressFormat) {
        Drawable drawable;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (!z) {
            Resources resources = context.getResources();
            if (Build.VERSION.SDK_INT >= 21) {
                drawable = resources.getDrawable(i, null);
            } else {
                drawable = resources.getDrawable(i);
            }
            m23320a(drawable).compress(compressFormat, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        }
        byte[] bArr = new byte[0];
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            BitmapFactory.decodeStream(context.getResources().openRawResource(i), null, options).compress(compressFormat, 100, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Error e) {
            C16504c.m22575c("加载图片过大=" + e.getMessage());
            return bArr;
        }
    }

    /* renamed from: a */
    public static byte[] m23314a(File file, Bitmap.CompressFormat compressFormat) {
        return m23307b(file, compressFormat);
    }

    /* renamed from: c */
    public static String m23305c(byte[] bArr) {
        return C16293d.m23292a(bArr);
    }

    /* renamed from: a */
    public static int m23317a(UMImage uMImage) {
        if (uMImage.m23100i() == UMImage.f51166k) {
            return m23315a(uMImage.m23099j());
        }
        return m23303e(uMImage.m23097l());
    }

    /* renamed from: b */
    private static byte[] m23307b(File file, Bitmap.CompressFormat compressFormat) {
        if (file != null && file.getAbsoluteFile().exists()) {
            byte[] a = C16291b.m23297a().m23296a(file);
            if (C16506e.m22535a(a)) {
                return C16293d.f50786m[1].equals(C16293d.m23292a(a)) ? a : m23310a(a, compressFormat);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] m23310a(byte[] r4, android.graphics.Bitmap.CompressFormat r5) {
        /*
            r0 = 0
            android.graphics.BitmapFactory$Options r1 = m23304d(r4)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            r2 = 0
            int r3 = r4.length     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            android.graphics.Bitmap r4 = android.graphics.BitmapFactory.decodeByteArray(r4, r2, r3, r1)     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            r1.<init>()     // Catch: java.lang.Throwable -> L41 java.lang.Exception -> L44
            if (r4 == 0) goto L1d
            r2 = 100
            r4.compress(r5, r2, r1)     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L6c
            r4.recycle()     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L6c
            java.lang.System.gc()     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L6c
        L1d:
            byte[] r0 = r1.toByteArray()     // Catch: java.lang.Exception -> L3f java.lang.Throwable -> L6c
            r1.close()     // Catch: java.io.IOException -> L25
            goto L6b
        L25:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
        L2b:
            java.lang.String r1 = com.umeng.socialize.utils.C16508g.f51769b
            r5.append(r1)
            java.lang.String r4 = r4.getMessage()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            com.umeng.socialize.utils.C16504c.m22575c(r4)
            goto L6b
        L3f:
            r4 = move-exception
            goto L46
        L41:
            r4 = move-exception
            r1 = r0
            goto L6d
        L44:
            r4 = move-exception
            r1 = r0
        L46:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6c
            r5.<init>()     // Catch: java.lang.Throwable -> L6c
            java.lang.String r2 = com.umeng.socialize.utils.C16508g.f51769b     // Catch: java.lang.Throwable -> L6c
            r5.append(r2)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> L6c
            r5.append(r4)     // Catch: java.lang.Throwable -> L6c
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L6c
            com.umeng.socialize.utils.C16504c.m22575c(r4)     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L6b
            r1.close()     // Catch: java.io.IOException -> L64
            goto L6b
        L64:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            goto L2b
        L6b:
            return r0
        L6c:
            r4 = move-exception
        L6d:
            if (r1 == 0) goto L8c
            r1.close()     // Catch: java.io.IOException -> L73
            goto L8c
        L73:
            r5 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = com.umeng.socialize.utils.C16508g.f51769b
            r0.append(r1)
            java.lang.String r5 = r5.getMessage()
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            com.umeng.socialize.utils.C16504c.m22575c(r5)
        L8c:
            goto L8e
        L8d:
            throw r4
        L8e:
            goto L8d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.socialize.p414a.p415a.C16287a.m23310a(byte[], android.graphics.Bitmap$CompressFormat):byte[]");
    }

    /* renamed from: a */
    private static byte[] m23311a(byte[] bArr, int i, Bitmap.CompressFormat compressFormat) {
        if (bArr == null || bArr.length < i) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        boolean z = false;
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        int i2 = 1;
        while (!z && i2 <= 10) {
            decodeByteArray.compress(compressFormat, (int) (Math.pow(0.8d, i2) * 100.0d), byteArrayOutputStream);
            if (byteArrayOutputStream.size() < i) {
                z = true;
            } else {
                byteArrayOutputStream.reset();
                i2++;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (!decodeByteArray.isRecycled()) {
            decodeByteArray.recycle();
        }
        if (byteArray != null && byteArray.length <= 0) {
            C16504c.m22575c(C16508g.f51759a);
        }
        return byteArray;
    }

    /* renamed from: e */
    private static int m23303e(byte[] bArr) {
        if (bArr != null) {
            return bArr.length;
        }
        return 0;
    }

    /* renamed from: a */
    private static int m23315a(File file) {
        if (file == null) {
            return 0;
        }
        try {
            return new FileInputStream(file).available();
        } catch (FileNotFoundException e) {
            C16504c.m22575c(C16508g.f51771d + e.getMessage());
            return 0;
        } catch (IOException e2) {
            C16504c.m22575c(C16508g.f51771d + e2.getMessage());
            return 0;
        }
    }
}
