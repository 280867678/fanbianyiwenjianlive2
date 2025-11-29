package com.tencent.qcloud.tim.uikit.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.text.TextUtils;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.tencent.imsdk.TIMGroupMemberRoleType;
import com.tencent.openqq.protocol.imsdk.im_common;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes2.dex */
public class ImageUtil {
    /* JADX WARN: Multi-variable type inference failed */
    public static File storeBitmap(File file, Bitmap bitmap) {
        FileOutputStream fileOutputStream;
        if (!file.exists() || file.isDirectory()) {
            file.getParentFile().mkdirs();
        }
        FileOutputStream fileOutputStream2 = null;
        fileOutputStream2 = null;
        fileOutputStream2 = null;
        try {
            try {
                try {
                    file.deleteOnExit();
                    file.createNewFile();
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException unused) {
            }
        } catch (IOException e) {
            e.printStackTrace();
            file.deleteOnExit();
        }
        try {
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            bitmap.compress(compressFormat, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            fileOutputStream2 = compressFormat;
        } catch (IOException unused2) {
            fileOutputStream2 = fileOutputStream;
            file.deleteOnExit();
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
                fileOutputStream2 = fileOutputStream2;
            }
            return file;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                    file.deleteOnExit();
                }
            }
            throw th;
        }
        return file;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap getBitmapFormPath(android.net.Uri r9) {
        /*
            r0 = 0
            android.content.Context r1 = com.tencent.qcloud.tim.uikit.TUIKit.getAppContext()     // Catch: Exception -> 0x0080
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: Exception -> 0x0080
            java.io.InputStream r1 = r1.openInputStream(r9)     // Catch: Exception -> 0x0080
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options     // Catch: Exception -> 0x0080
            r2.<init>()     // Catch: Exception -> 0x0080
            r3 = 1
            r2.inJustDecodeBounds = r3     // Catch: Exception -> 0x0080
            r2.inDither = r3     // Catch: Exception -> 0x0080
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: Exception -> 0x0080
            r2.inPreferredConfig = r4     // Catch: Exception -> 0x0080
            android.graphics.BitmapFactory.decodeStream(r1, r0, r2)     // Catch: Exception -> 0x0080
            r1.close()     // Catch: Exception -> 0x0080
            int r1 = r2.outWidth     // Catch: Exception -> 0x0080
            int r2 = r2.outHeight     // Catch: Exception -> 0x0080
            r4 = -1
            if (r1 == r4) goto L_0x007f
            if (r2 != r4) goto L_0x002b
            goto L_0x007f
        L_0x002b:
            int r4 = getBitmapDegree(r9)     // Catch: Exception -> 0x0080
            r5 = 90
            r6 = 1139802112(0x43f00000, float:480.0)
            r7 = 1145569280(0x44480000, float:800.0)
            if (r4 == r5) goto L_0x003b
            r5 = 270(0x10e, float:3.78E-43)
            if (r4 != r5) goto L_0x003f
        L_0x003b:
            r6 = 1145569280(0x44480000, float:800.0)
            r7 = 1139802112(0x43f00000, float:480.0)
        L_0x003f:
            if (r1 <= r2) goto L_0x0049
            float r5 = (float) r1     // Catch: Exception -> 0x0080
            int r8 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r8 <= 0) goto L_0x0049
            float r5 = r5 / r6
            int r1 = (int) r5     // Catch: Exception -> 0x0080
            goto L_0x0054
        L_0x0049:
            if (r1 >= r2) goto L_0x0053
            float r1 = (float) r2     // Catch: Exception -> 0x0080
            int r2 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r2 <= 0) goto L_0x0053
            float r1 = r1 / r7
            int r1 = (int) r1     // Catch: Exception -> 0x0080
            goto L_0x0054
        L_0x0053:
            r1 = 1
        L_0x0054:
            if (r1 > 0) goto L_0x0057
            r1 = 1
        L_0x0057:
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options     // Catch: Exception -> 0x0080
            r2.<init>()     // Catch: Exception -> 0x0080
            r2.inSampleSize = r1     // Catch: Exception -> 0x0080
            r2.inDither = r3     // Catch: Exception -> 0x0080
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: Exception -> 0x0080
            r2.inPreferredConfig = r1     // Catch: Exception -> 0x0080
            android.content.Context r1 = com.tencent.qcloud.tim.uikit.TUIKit.getAppContext()     // Catch: Exception -> 0x0080
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: Exception -> 0x0080
            java.io.InputStream r9 = r1.openInputStream(r9)     // Catch: Exception -> 0x0080
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeStream(r9, r0, r2)     // Catch: Exception -> 0x0080
            r9.close()     // Catch: Exception -> 0x0080
            compressImage(r0)     // Catch: Exception -> 0x0080
            android.graphics.Bitmap r9 = rotateBitmapByDegree(r0, r4)     // Catch: Exception -> 0x0080
            goto L_0x0085
        L_0x007f:
            return r0
        L_0x0080:
            r9 = move-exception
            r9.printStackTrace()
            r9 = r0
        L_0x0085:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qcloud.tim.uikit.utils.ImageUtil.getBitmapFormPath(android.net.Uri):android.graphics.Bitmap");
    }

    public static Bitmap getBitmapFormPath(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return getBitmapFormPath(Uri.fromFile(new File(str)));
    }

    public static Bitmap compressImage(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        int i = 100;
        while (byteArrayOutputStream.toByteArray().length / 1024 > 100) {
            byteArrayOutputStream.reset();
            bitmap.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            i -= 10;
        }
        return BitmapFactory.decodeStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), null, null);
    }

    public static int getBitmapDegree(Uri uri) {
        try {
            int attributeInt = new ExifInterface(FileUtil.getPathFromUri(uri)).getAttributeInt("Orientation", 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt == 6) {
                return 90;
            }
            if (attributeInt != 8) {
                return 0;
            }
            return im_common.WPA_QZONE;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int getBitmapDegree(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt == 6) {
                return 90;
            }
            if (attributeInt != 8) {
                return 0;
            }
            return im_common.WPA_QZONE;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static Bitmap rotateBitmapByDegree(Bitmap bitmap, int i) {
        Bitmap bitmap2;
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        try {
            bitmap2 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (OutOfMemoryError unused) {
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

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int[] getImageSize(java.lang.String r10) {
        /*
            r0 = 2
            int[] r0 = new int[r0]
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options     // Catch: Exception -> 0x0068
            r1.<init>()     // Catch: Exception -> 0x0068
            r2 = 1
            r1.inJustDecodeBounds = r2     // Catch: Exception -> 0x0068
            android.graphics.BitmapFactory.decodeFile(r10, r1)     // Catch: Exception -> 0x0068
            int r3 = r1.outWidth     // Catch: Exception -> 0x0068
            int r1 = r1.outHeight     // Catch: Exception -> 0x0068
            int r4 = getBitmapDegree(r10)     // Catch: Exception -> 0x0068
            r5 = 0
            if (r4 != 0) goto L_0x001e
            r0[r5] = r3     // Catch: Exception -> 0x0068
            r0[r2] = r1     // Catch: Exception -> 0x0068
            goto L_0x006c
        L_0x001e:
            r6 = 90
            r7 = 1139802112(0x43f00000, float:480.0)
            r8 = 1145569280(0x44480000, float:800.0)
            if (r4 == r6) goto L_0x002a
            r6 = 270(0x10e, float:3.78E-43)
            if (r4 != r6) goto L_0x002e
        L_0x002a:
            r7 = 1145569280(0x44480000, float:800.0)
            r8 = 1139802112(0x43f00000, float:480.0)
        L_0x002e:
            if (r3 <= r1) goto L_0x0038
            float r6 = (float) r3     // Catch: Exception -> 0x0068
            int r9 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r9 <= 0) goto L_0x0038
            float r6 = r6 / r7
            int r1 = (int) r6     // Catch: Exception -> 0x0068
            goto L_0x0043
        L_0x0038:
            if (r3 >= r1) goto L_0x0042
            float r1 = (float) r1     // Catch: Exception -> 0x0068
            int r3 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r3 <= 0) goto L_0x0042
            float r1 = r1 / r8
            int r1 = (int) r1     // Catch: Exception -> 0x0068
            goto L_0x0043
        L_0x0042:
            r1 = 1
        L_0x0043:
            if (r1 > 0) goto L_0x0046
            r1 = 1
        L_0x0046:
            android.graphics.BitmapFactory$Options r3 = new android.graphics.BitmapFactory$Options     // Catch: Exception -> 0x0068
            r3.<init>()     // Catch: Exception -> 0x0068
            r3.inSampleSize = r1     // Catch: Exception -> 0x0068
            r3.inDither = r2     // Catch: Exception -> 0x0068
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: Exception -> 0x0068
            r3.inPreferredConfig = r1     // Catch: Exception -> 0x0068
            android.graphics.Bitmap r10 = android.graphics.BitmapFactory.decodeFile(r10, r3)     // Catch: Exception -> 0x0068
            android.graphics.Bitmap r10 = rotateBitmapByDegree(r10, r4)     // Catch: Exception -> 0x0068
            int r1 = r10.getWidth()     // Catch: Exception -> 0x0068
            r0[r5] = r1     // Catch: Exception -> 0x0068
            int r10 = r10.getHeight()     // Catch: Exception -> 0x0068
            r0[r2] = r10     // Catch: Exception -> 0x0068
            goto L_0x006c
        L_0x0068:
            r10 = move-exception
            r10.printStackTrace()
        L_0x006c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qcloud.tim.uikit.utils.ImageUtil.getImageSize(java.lang.String):int[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int[] getImageSize(android.net.Uri r11) {
        /*
            r0 = 2
            int[] r0 = new int[r0]
            android.content.Context r1 = com.tencent.qcloud.tim.uikit.TUIKit.getAppContext()     // Catch: Exception -> 0x0081
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: Exception -> 0x0081
            java.io.InputStream r1 = r1.openInputStream(r11)     // Catch: Exception -> 0x0081
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options     // Catch: Exception -> 0x0081
            r2.<init>()     // Catch: Exception -> 0x0081
            r3 = 1
            r2.inJustDecodeBounds = r3     // Catch: Exception -> 0x0081
            r4 = 0
            android.graphics.BitmapFactory.decodeStream(r1, r4, r2)     // Catch: Exception -> 0x0081
            int r1 = r2.outWidth     // Catch: Exception -> 0x0081
            int r2 = r2.outHeight     // Catch: Exception -> 0x0081
            int r5 = getBitmapDegree(r11)     // Catch: Exception -> 0x0081
            r6 = 0
            if (r5 != 0) goto L_0x002b
            r0[r6] = r1     // Catch: Exception -> 0x0081
            r0[r3] = r2     // Catch: Exception -> 0x0081
            goto L_0x0085
        L_0x002b:
            r7 = 90
            r8 = 1139802112(0x43f00000, float:480.0)
            r9 = 1145569280(0x44480000, float:800.0)
            if (r5 == r7) goto L_0x0037
            r7 = 270(0x10e, float:3.78E-43)
            if (r5 != r7) goto L_0x003b
        L_0x0037:
            r8 = 1145569280(0x44480000, float:800.0)
            r9 = 1139802112(0x43f00000, float:480.0)
        L_0x003b:
            if (r1 <= r2) goto L_0x0045
            float r7 = (float) r1     // Catch: Exception -> 0x0081
            int r10 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r10 <= 0) goto L_0x0045
            float r7 = r7 / r8
            int r1 = (int) r7     // Catch: Exception -> 0x0081
            goto L_0x0050
        L_0x0045:
            if (r1 >= r2) goto L_0x004f
            float r1 = (float) r2     // Catch: Exception -> 0x0081
            int r2 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r2 <= 0) goto L_0x004f
            float r1 = r1 / r9
            int r1 = (int) r1     // Catch: Exception -> 0x0081
            goto L_0x0050
        L_0x004f:
            r1 = 1
        L_0x0050:
            if (r1 > 0) goto L_0x0053
            r1 = 1
        L_0x0053:
            android.graphics.BitmapFactory$Options r2 = new android.graphics.BitmapFactory$Options     // Catch: Exception -> 0x0081
            r2.<init>()     // Catch: Exception -> 0x0081
            r2.inSampleSize = r1     // Catch: Exception -> 0x0081
            r2.inDither = r3     // Catch: Exception -> 0x0081
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: Exception -> 0x0081
            r2.inPreferredConfig = r1     // Catch: Exception -> 0x0081
            android.content.Context r1 = com.tencent.qcloud.tim.uikit.TUIKit.getAppContext()     // Catch: Exception -> 0x0081
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: Exception -> 0x0081
            java.io.InputStream r11 = r1.openInputStream(r11)     // Catch: Exception -> 0x0081
            android.graphics.Bitmap r11 = android.graphics.BitmapFactory.decodeStream(r11, r4, r2)     // Catch: Exception -> 0x0081
            android.graphics.Bitmap r11 = rotateBitmapByDegree(r11, r5)     // Catch: Exception -> 0x0081
            int r1 = r11.getWidth()     // Catch: Exception -> 0x0081
            r0[r6] = r1     // Catch: Exception -> 0x0081
            int r11 = r11.getHeight()     // Catch: Exception -> 0x0081
            r0[r3] = r11     // Catch: Exception -> 0x0081
            goto L_0x0085
        L_0x0081:
            r11 = move-exception
            r11.printStackTrace()
        L_0x0085:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.qcloud.tim.uikit.utils.ImageUtil.getImageSize(android.net.Uri):int[]");
    }

    public static CopyImageInfo copyImage(String str, String str2) {
        int i;
        CopyImageInfo copyImageInfo = new CopyImageInfo();
        if (str == null) {
            return null;
        }
        try {
            int lastIndexOf = str.lastIndexOf(".");
            String str3 = "";
            if (lastIndexOf >= 0) {
                str3 = str.substring(lastIndexOf + 1);
            }
            String str4 = str2 + File.separator + System.currentTimeMillis() + "." + str3;
            FileInputStream fileInputStream = new FileInputStream(new File(str));
            int bitmapDegree = getBitmapDegree(str);
            File file = new File(str4);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(fileInputStream, null, options);
            copyImageInfo.setWidth(options.outWidth);
            copyImageInfo.setHeight(options.outHeight);
            if (bitmapDegree == 0) {
                FileInputStream fileInputStream2 = new FileInputStream(new File(str));
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                byte[] bArr = new byte[10240];
                while (true) {
                    int read = fileInputStream2.read(bArr);
                    if (read <= 0) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
                fileInputStream2.close();
                fileOutputStream.close();
            } else {
                int i2 = GLMapStaticValue.ANIMATION_MOVE_TIME;
                int i3 = TIMGroupMemberRoleType.ROLE_TYPE_OWNER;
                if (!(bitmapDegree == 90 || bitmapDegree == 270)) {
                    i2 = TIMGroupMemberRoleType.ROLE_TYPE_OWNER;
                    i3 = GLMapStaticValue.ANIMATION_MOVE_TIME;
                }
                if (copyImageInfo.width <= copyImageInfo.height || copyImageInfo.width <= i2) {
                    i = (copyImageInfo.width >= copyImageInfo.height || copyImageInfo.height <= i3) ? 1 : copyImageInfo.height / i3;
                } else {
                    i = copyImageInfo.width / i2;
                }
                if (i <= 0) {
                    i = 1;
                }
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                options2.inSampleSize = i;
                options2.inDither = true;
                options2.inPreferredConfig = Bitmap.Config.ARGB_8888;
                Bitmap rotateBitmapByDegree = rotateBitmapByDegree(BitmapFactory.decodeStream(new FileInputStream(new File(str)), null, options2), bitmapDegree);
                copyImageInfo.setWidth(rotateBitmapByDegree.getWidth());
                copyImageInfo.setHeight(rotateBitmapByDegree.getHeight());
                storeBitmap(file, rotateBitmapByDegree);
            }
            copyImageInfo.setPath(str4);
            return copyImageInfo;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Bitmap toRoundBitmap(Bitmap bitmap) {
        float f;
        float f2;
        float f3;
        float f4;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= height) {
            f4 = width / 2;
            f3 = width;
            f = f3;
            f2 = 0.0f;
        } else {
            f4 = height / 2;
            f2 = (width - height) / 2;
            f3 = width - f2;
            f = height;
            width = height;
        }
        Bitmap createBitmap = Bitmap.createBitmap(width, width, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect((int) f2, (int) 0.0f, (int) f3, (int) f);
        Rect rect2 = new Rect((int) 0.0f, (int) 0.0f, (int) f, (int) f);
        new RectF(rect2);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawCircle(f4, f4, f4, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect2, paint);
        return createBitmap;
    }

    /* loaded from: classes2.dex */
    public static class CopyImageInfo {
        int height;
        String path;
        int width;

        public String getPath() {
            return this.path;
        }

        public void setPath(String str) {
            this.path = str;
        }

        public int getWidth() {
            return this.width;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public int getHeight() {
            return this.height;
        }

        public void setHeight(int i) {
            this.height = i;
        }
    }
}
