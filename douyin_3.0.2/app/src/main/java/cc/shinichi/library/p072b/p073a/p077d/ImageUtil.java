package cc.shinichi.library.p072b.p073a.p077d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.os.Environment;
import android.text.TextUtils;
import cc.shinichi.library.p072b.p073a.p074a.Print;
import cc.shinichi.library.p072b.p073a.p079f.PhoneUtil;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: cc.shinichi.library.b.a.d.b */
/* loaded from: classes.dex */
public class ImageUtil {

    /* renamed from: a */
    private static final String f8617a = "ImageUtil";

    /* JADX WARN: Can't wrap try/catch for region: R(10:2|(2:4|(8:6|12|(1:14)|15|(1:19)|30|20|(2:28|29)(1:32)))|(1:11)(1:10)|12|(0)|15|(2:17|19)|30|20|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
        java.lang.Runtime.getRuntime().gc();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
        if (r2 != null) goto L_0x005b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
        r2.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
        java.lang.Runtime.getRuntime().gc();
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap m30230a(java.lang.String r9, float r10, float r11) {
        /*
            android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options
            r0.<init>()
            r1 = 1
            r0.inJustDecodeBounds = r1
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeFile(r9, r0)
            r3 = 0
            r0.inJustDecodeBounds = r3
            int r4 = r0.outWidth
            int r5 = r0.outHeight
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r4 <= r5) goto L_0x001f
            float r7 = (float) r4
            int r8 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r8 <= 0) goto L_0x001f
            float r10 = r7 / r10
            goto L_0x002d
        L_0x001f:
            if (r4 >= r5) goto L_0x002b
            float r10 = (float) r5
            int r10 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r10 <= 0) goto L_0x002b
            int r10 = r0.outHeight
            float r10 = (float) r10
            float r10 = r10 / r11
            goto L_0x002d
        L_0x002b:
            r10 = 1065353216(0x3f800000, float:1.0)
        L_0x002d:
            r11 = 0
            int r11 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r11 > 0) goto L_0x0034
            r10 = 1065353216(0x3f800000, float:1.0)
        L_0x0034:
            int r10 = (int) r10
            r0.inSampleSize = r10
            android.graphics.Bitmap$Config r10 = android.graphics.Bitmap.Config.ARGB_8888
            r0.inPreferredConfig = r10
            r0.inDither = r3
            r0.inPurgeable = r1
            r0.inInputShareable = r1
            if (r2 == 0) goto L_0x004c
            boolean r10 = r2.isRecycled()
            if (r10 != 0) goto L_0x004c
            r2.recycle()
        L_0x004c:
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeFile(r9, r0)     // Catch: Exception -> 0x0051, OutOfMemoryError -> 0x0059
            goto L_0x006b
        L_0x0051:
            java.lang.Runtime r10 = java.lang.Runtime.getRuntime()
            r10.gc()
            goto L_0x006b
        L_0x0059:
            if (r2 == 0) goto L_0x0064
            boolean r10 = r2.isRecycled()
            if (r10 != 0) goto L_0x0064
            r2.recycle()
        L_0x0064:
            java.lang.Runtime r10 = java.lang.Runtime.getRuntime()
            r10.gc()
        L_0x006b:
            if (r2 == 0) goto L_0x0075
            int r9 = m30231a(r9)
            android.graphics.Bitmap r2 = m30233a(r2, r9)
        L_0x0075:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: cc.shinichi.library.p072b.p073a.p077d.ImageUtil.m30230a(java.lang.String, float, float):android.graphics.Bitmap");
    }

    /* renamed from: a */
    public static int m30231a(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.f4762f, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public static Bitmap m30233a(Bitmap bitmap, int i) {
        Bitmap bitmap2;
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        try {
            bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
            bitmap2 = null;
        }
        if (bitmap2 == null) {
            bitmap2 = bitmap;
        }
        if (bitmap != bitmap2) {
            bitmap.recycle();
        }
        return bitmap2;
    }

    /* renamed from: a */
    public static Bitmap m30232a(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        int height = bitmap.getHeight();
        int width = bitmap.getWidth();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return createBitmap;
    }

    /* renamed from: a */
    public static String m30234a(Bitmap bitmap) throws IOException {
        String str = Environment.getExternalStorageDirectory() + "/ShareLongPicture/.temp/";
        File file = new File(str);
        if (!file.exists()) {
            try {
                file.mkdirs();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        File file2 = new File(str + ("temp_LongPictureShare_" + System.currentTimeMillis() + ".jpeg"));
        if (!file2.exists()) {
            file2.createNewFile();
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file2));
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, bufferedOutputStream);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
        return file2.getAbsolutePath();
    }

    /* renamed from: b */
    public static int m30226b(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt(androidx.exifinterface.media.ExifInterface.f4762f, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* renamed from: c */
    public static int[] m30224c(String str) {
        Bitmap decodeFile;
        if (str.isEmpty()) {
            return new int[]{0, 0};
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeFile(str, options);
        } catch (Exception e) {
            e.printStackTrace();
        }
        int i = options.outWidth;
        int i2 = options.outHeight;
        if (i2 == -1 || i == -1) {
            try {
                ExifInterface exifInterface = new ExifInterface(str);
                i2 = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.f4550b, 1);
                i = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.f4497a, 1);
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        if ((i <= 0 || i2 <= 0) && (decodeFile = BitmapFactory.decodeFile(str)) != null) {
            i = decodeFile.getWidth();
            i2 = decodeFile.getHeight();
            try {
                if (!decodeFile.isRecycled()) {
                    decodeFile.recycle();
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        int b = m30226b(str);
        return (b == 90 || b == 270) ? new int[]{i2, i} : new int[]{i, i2};
    }

    /* renamed from: a */
    public static boolean m30235a(Context context, String str) {
        int[] c = m30224c(str);
        boolean z = false;
        float f = c[0];
        float f2 = c[1];
        float f3 = f2 / f;
        float c2 = PhoneUtil.m30206c(context.getApplicationContext()) + 0.1f;
        if (f > 0.0f && f2 > 0.0f && f2 > f && f3 >= c2) {
            z = true;
        }
        Print.m30371a(f8617a, "isLongImage = " + z);
        return z;
    }

    /* renamed from: b */
    public static boolean m30228b(Context context, String str) {
        int[] c = m30224c(str);
        boolean z = false;
        float f = c[0];
        float f2 = c[1];
        float f3 = f / f2;
        if (f > 0.0f && f2 > 0.0f && f > f2 && f3 >= 2.0f) {
            z = true;
        }
        Print.m30371a(f8617a, "isWideImage = " + z);
        return z;
    }

    /* renamed from: c */
    public static boolean m30225c(Context context, String str) {
        boolean z = false;
        if (m30224c(str)[0] < PhoneUtil.m30210a(context.getApplicationContext())) {
            z = true;
        }
        Print.m30371a(f8617a, "isSmallImage = " + z);
        return z;
    }

    /* renamed from: d */
    public static float m30223d(Context context, String str) {
        return PhoneUtil.m30210a(context.getApplicationContext()) / m30224c(str)[0];
    }

    /* renamed from: e */
    public static float m30221e(Context context, String str) {
        return m30223d(context, str) * 2.0f;
    }

    /* renamed from: f */
    public static float m30219f(Context context, String str) {
        return PhoneUtil.m30208b(context.getApplicationContext()) / m30224c(str)[1];
    }

    /* renamed from: g */
    public static float m30217g(Context context, String str) {
        return PhoneUtil.m30210a(context.getApplicationContext()) / m30224c(str)[0];
    }

    /* renamed from: h */
    public static float m30215h(Context context, String str) {
        return m30217g(context, str) * 2.0f;
    }

    /* renamed from: a */
    public static Bitmap m30229a(String str, int i) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        boolean z = true;
        options.inJustDecodeBounds = true;
        Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
        options.inJustDecodeBounds = false;
        options.inSampleSize = (int) 1.0f;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inDither = false;
        options.inPurgeable = true;
        options.inInputShareable = true;
        if (decodeFile != null && !decodeFile.isRecycled()) {
            decodeFile.recycle();
        }
        try {
            decodeFile = BitmapFactory.decodeFile(str, options);
            z = false;
        } catch (Exception unused) {
            Runtime.getRuntime().gc();
        } catch (OutOfMemoryError unused2) {
            if (decodeFile != null && !decodeFile.isRecycled()) {
                decodeFile.recycle();
            }
            Runtime.getRuntime().gc();
        }
        if (z) {
            try {
                decodeFile = BitmapFactory.decodeFile(str, options);
            } catch (Exception unused3) {
                options.inPreferredConfig = Bitmap.Config.RGB_565;
                decodeFile = BitmapFactory.decodeFile(str, options);
            }
        }
        if (decodeFile == null) {
            return decodeFile;
        }
        if (i == 90) {
            i += 180;
        }
        Bitmap a = m30233a(decodeFile, i);
        return a.getWidth() >= 1080 ? m30227b(a, 1080, (a.getHeight() * 1080) / a.getWidth()) : a;
    }

    /* renamed from: b */
    private static Bitmap m30227b(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    /* renamed from: d */
    public static String m30222d(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        String str2 = options.outMimeType;
        return TextUtils.isEmpty(str2) ? "" : str2.substring(6, str2.length());
    }

    /* renamed from: e */
    public static boolean m30220e(String str) {
        return "gif".equalsIgnoreCase(m30222d(str));
    }

    /* renamed from: f */
    public static boolean m30218f(String str) {
        return "bmp".equalsIgnoreCase(m30222d(str));
    }

    /* renamed from: g */
    public static boolean m30216g(String str) {
        return str.toLowerCase().endsWith("gif");
    }
}
