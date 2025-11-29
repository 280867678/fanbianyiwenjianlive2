package p477jc.imui.commons;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Point;
import android.media.ThumbnailUtils;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Array;
import java.text.NumberFormat;
import java.util.List;

/* renamed from: jc.imui.commons.BitmapLoader */
/* loaded from: classes.dex */
public class BitmapLoader {
    public static Bitmap getBitmapFromFile(String str, float f) {
        int i = (int) (f * 50.0f);
        BitmapFactory.Options options = null;
        if (str == null) {
            return null;
        }
        if (i > 0 && i > 0) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            options.inSampleSize = computeSampleSize(options, Math.min(i, i), i * i);
            options.inJustDecodeBounds = false;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    public static Bitmap getBitmapFromFile(String str, int i, int i2) {
        BitmapFactory.Options options = null;
        if (str == null) {
            return null;
        }
        if (i > 0 && i2 > 0) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            options.inSampleSize = computeSampleSize(options, Math.min(i, i2), i * i2);
            options.inJustDecodeBounds = false;
        }
        return BitmapFactory.decodeFile(str, options);
    }

    public static Bitmap compressBySize(String str, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i3 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i4 = options.outWidth;
        int i5 = options.outHeight;
        int ceil = (int) Math.ceil(i4 / i);
        int ceil2 = (int) Math.ceil(i5 / i2);
        if (ceil >= ceil2) {
            ceil = ceil2;
        }
        if (ceil > 0) {
            i3 = ceil;
        }
        options.inSampleSize = i3;
        options.inJustDecodeBounds = false;
        return ThumbnailUtils.extractThumbnail(BitmapFactory.decodeFile(str, options), i, i2, 2);
    }

    public static Bitmap getCompressBitmap(String str, int i, int i2, float f) {
        Point point = new Point();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        Log.i("BitmapLoader", "Image width: " + i3 + " Image Height: " + i4);
        float f2 = f * 50.0f;
        if (i3 <= f2) {
            point.x = (int) f2;
        } else if (i3 > i) {
            point.x = i;
        } else {
            point.x = i3;
        }
        if (i4 <= f2) {
            point.y = (int) f2;
        } else if (i4 > i2) {
            point.y = i2;
        } else {
            point.y = i4;
        }
        Log.i("BitmapLoader", "x: " + point.x + " y: " + point.y);
        if (str == null) {
            return null;
        }
        options.inSampleSize = computeSampleSize(options, Math.min(point.x, point.y), point.x * point.y);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    public static boolean verifyPictureSize(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        return options.outHeight <= 1280 && options.outWidth <= 720;
    }

    public static int computeSampleSize(BitmapFactory.Options options, int i, int i2) {
        int computeInitialSampleSize = computeInitialSampleSize(options, i, i2);
        if (computeInitialSampleSize > 8) {
            return ((computeInitialSampleSize + 7) / 8) * 8;
        }
        int i3 = 1;
        while (i3 < computeInitialSampleSize) {
            i3 <<= 1;
        }
        return i3;
    }

    private static int computeInitialSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3;
        int i4;
        double d = options.outWidth;
        double d2 = options.outHeight;
        if (i2 == -1) {
            i3 = 1;
        } else {
            Double.isNaN(d);
            Double.isNaN(d2);
            double d3 = i2;
            Double.isNaN(d3);
            i3 = (int) Math.ceil(Math.sqrt((d * d2) / d3));
        }
        if (i == -1) {
            i4 = 128;
        } else {
            double d4 = i;
            Double.isNaN(d);
            Double.isNaN(d4);
            double floor = Math.floor(d / d4);
            Double.isNaN(d2);
            Double.isNaN(d4);
            i4 = (int) Math.min(floor, Math.floor(d2 / d4));
        }
        if (i4 < i3) {
            return i3;
        }
        if (i2 == -1 && i == -1) {
            return 1;
        }
        return i == -1 ? i3 : i4;
    }

    public static String getPictureSize(List<String> list) {
        NumberFormat numberInstance;
        double d;
        long j = 0;
        for (String str : list) {
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                j += file.length();
            }
        }
        NumberFormat.getNumberInstance().setMaximumFractionDigits(2);
        Double.isNaN(j);
        return numberInstance.format(d / 1048576.0d) + "M";
    }

    public static Bitmap doBlur(Bitmap bitmap, boolean z) {
        int[] iArr;
        Bitmap copy = z ? bitmap : bitmap.copy(bitmap.getConfig(), true);
        int width = copy.getWidth();
        int height = copy.getHeight();
        int i = width * height;
        int[] iArr2 = new int[i];
        copy.getPixels(iArr2, 0, width, 0, 0, width, height);
        int i2 = width - 1;
        int i3 = height - 1;
        int[] iArr3 = new int[i];
        int[] iArr4 = new int[i];
        int[] iArr5 = new int[i];
        int[] iArr6 = new int[Math.max(width, height)];
        int[] iArr7 = new int[9216];
        int i4 = 0;
        for (int i5 = 0; i5 < 9216; i5++) {
            iArr7[i5] = i5 / 36;
        }
        int[][] iArr8 = (int[][]) Array.newInstance(int.class, 11, 3);
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i6 >= height) {
                break;
            }
            int i9 = -5;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            for (int i19 = 5; i9 <= i19; i19 = 5) {
                int i20 = iArr2[i7 + Math.min(i2, Math.max(i9, i4))];
                int[] iArr9 = iArr8[i9 + 5];
                iArr9[i4] = (i20 & 16711680) >> 16;
                iArr9[1] = (i20 & 65280) >> 8;
                iArr9[2] = i20 & 255;
                int abs = 6 - Math.abs(i9);
                i10 += iArr9[i4] * abs;
                i11 += iArr9[1] * abs;
                i12 += iArr9[2] * abs;
                if (i9 > 0) {
                    i16 += iArr9[i4];
                    i17 += iArr9[1];
                    i18 += iArr9[2];
                } else {
                    i13 += iArr9[i4];
                    i14 += iArr9[1];
                    i15 += iArr9[2];
                }
                i9++;
            }
            int i21 = 0;
            int i22 = 5;
            while (i21 < width) {
                iArr3[i7] = iArr7[i10];
                iArr4[i7] = iArr7[i11];
                iArr5[i7] = iArr7[i12];
                int i23 = i10 - i13;
                int i24 = i11 - i14;
                int i25 = i12 - i15;
                int[] iArr10 = iArr8[((i22 - 5) + 11) % 11];
                int i26 = i13 - iArr10[i4];
                int i27 = i14 - iArr10[1];
                int i28 = i15 - iArr10[2];
                if (i6 == 0) {
                    iArr6[i21] = Math.min(i21 + 5 + 1, i2);
                }
                int i29 = iArr2[i8 + iArr6[i21]];
                iArr10[0] = (i29 & 16711680) >> 16;
                iArr10[1] = (i29 & 65280) >> 8;
                iArr10[2] = i29 & 255;
                int i30 = i16 + iArr10[0];
                int i31 = i17 + iArr10[1];
                int i32 = i18 + iArr10[2];
                i10 = i23 + i30;
                i11 = i24 + i31;
                i12 = i25 + i32;
                i22 = (i22 + 1) % 11;
                int[] iArr11 = iArr8[i22 % 11];
                i13 = i26 + iArr11[0];
                i14 = i27 + iArr11[1];
                i15 = i28 + iArr11[2];
                i16 = i30 - iArr11[0];
                i17 = i31 - iArr11[1];
                i18 = i32 - iArr11[2];
                i7++;
                i21++;
                i4 = 0;
            }
            i8 += width;
            i6++;
            i4 = 0;
        }
        for (int i33 = 0; i33 < width; i33++) {
            int i34 = (-5) * width;
            copy = copy;
            int i35 = -5;
            int i36 = 0;
            int i37 = 0;
            int i38 = 0;
            int i39 = 0;
            int i40 = 0;
            int i41 = 0;
            int i42 = 0;
            int i43 = 0;
            int i44 = 0;
            for (int i45 = 5; i35 <= i45; i45 = 5) {
                int max = Math.max(0, i34) + i33;
                int[] iArr12 = iArr8[i35 + 5];
                iArr12[0] = iArr3[max];
                iArr12[1] = iArr4[max];
                iArr12[2] = iArr5[max];
                int abs2 = 6 - Math.abs(i35);
                i36 += iArr3[max] * abs2;
                i37 += iArr4[max] * abs2;
                i38 += iArr5[max] * abs2;
                if (i35 > 0) {
                    i42 += iArr12[0];
                    i43 += iArr12[1];
                    i44 += iArr12[2];
                } else {
                    i39 += iArr12[0];
                    i40 += iArr12[1];
                    i41 += iArr12[2];
                }
                if (i35 < i3) {
                    i34 += width;
                }
                i35++;
            }
            int i46 = i33;
            int i47 = 0;
            int i48 = 5;
            while (i47 < height) {
                iArr2[i46] = (iArr2[i46] & (-16777216)) | (iArr7[i36] << 16) | (iArr7[i37] << 8) | iArr7[i38];
                int i49 = i36 - i39;
                int i50 = i37 - i40;
                int i51 = i38 - i41;
                int[] iArr13 = iArr8[((i48 - 5) + 11) % 11];
                int i52 = i39 - iArr13[0];
                int i53 = i40 - iArr13[1];
                int i54 = i41 - iArr13[2];
                if (i33 == 0) {
                    iArr = iArr7;
                    iArr6[i47] = Math.min(i47 + 6, i3) * width;
                } else {
                    iArr = iArr7;
                }
                int i55 = iArr6[i47] + i33;
                iArr13[0] = iArr3[i55];
                iArr13[1] = iArr4[i55];
                iArr13[2] = iArr5[i55];
                int i56 = i42 + iArr13[0];
                int i57 = i43 + iArr13[1];
                int i58 = i44 + iArr13[2];
                i36 = i49 + i56;
                i37 = i50 + i57;
                i38 = i51 + i58;
                i48 = (i48 + 1) % 11;
                int[] iArr14 = iArr8[i48];
                i39 = i52 + iArr14[0];
                i40 = i53 + iArr14[1];
                i41 = i54 + iArr14[2];
                i42 = i56 - iArr14[0];
                i43 = i57 - iArr14[1];
                i44 = i58 - iArr14[2];
                i46 += width;
                i47++;
                iArr7 = iArr;
            }
            iArr7 = iArr7;
        }
        Bitmap bitmap2 = copy;
        bitmap2.setPixels(iArr2, 0, width, 0, 0, width, height);
        return bitmap2;
    }

    public static Bitmap imageCropWithRect(Bitmap bitmap) {
        int i;
        int i2;
        int i3;
        int i4;
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > height) {
            int i5 = height / 2;
            i4 = (width - i5) / 2;
            i = height;
            i2 = i5;
            i3 = 0;
        } else {
            int i6 = width / 2;
            int i7 = width / 4;
            double d = height;
            double d2 = width;
            Double.isNaN(d2);
            Double.isNaN(d);
            i3 = (int) (d - (d2 * 0.95d));
            i2 = i6;
            i = (height - width) / 2;
            i4 = i7;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, i4, i3, i2, i, (Matrix) null, false);
        if (bitmap != null && !bitmap.equals(createBitmap) && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        return createBitmap;
    }
}
