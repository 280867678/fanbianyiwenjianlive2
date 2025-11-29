package com.avbobo.qrcode;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.annotation.ColorInt;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.TypedValue;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Hashtable;

public class QRCodeUtil {
    @Nullable
    public static Bitmap createQRCodeBitmap(@Nullable String str, int i) {
        return createQRCodeBitmap(str, i, "UTF-8", "H", "0", -16777216, -1, null, null, 0.0f);
    }

    public static int dip2px(float f) {
        return (int) TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    @Nullable
    public static Bitmap createQRCodeBitmap(@Nullable String str, int i, @ColorInt int i2, @ColorInt int i3) {
        return createQRCodeBitmap(str, i, "UTF-8", "H", "0", i2, i3, null, null, 0.0f);
    }

    @Nullable
    public static Bitmap createQRCodeBitmap(String str, int i, String str2, @Nullable Bitmap bitmap, float f) {
        return createQRCodeBitmap(str, i, "UTF-8", str2, "0", -16777216, -1, null, bitmap, f);
    }

    public static Bitmap createQRCodeBitmap(String str, String str2, int i, String str3, int i2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "H";
        }
        return createQRCodeBitmap(str, i, str2, getBitmap(str3), ((float) i2) / ((float) i));
    }

    @Nullable
    public static Bitmap createQRCodeBitmap(String str, int i, Bitmap bitmap) {
        return createQRCodeBitmap(str, i, "UTF-8", "H", "4", -16777216, -1, bitmap, null, 0.0f);
    }

    @Nullable
    public static Bitmap createQRCodeBitmap(@Nullable String str, int i, @Nullable String str2, @Nullable String str3, @Nullable String str4, @ColorInt int i2, @ColorInt int i3, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, float f) {
        Bitmap bitmap3 = bitmap;
        if (TextUtils.isEmpty(str) || i <= 0) {
            return null;
        }
        try {
            Hashtable hashtable = new Hashtable();
            if (!TextUtils.isEmpty(str2)) {
                hashtable.put(EncodeHintType.CHARACTER_SET, str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                hashtable.put(EncodeHintType.ERROR_CORRECTION, str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                hashtable.put(EncodeHintType.MARGIN, str4);
            }
            BitMatrix encode = new QRCodeWriter().encode(str, BarcodeFormat.QR_CODE, i, i, hashtable);
            if (bitmap3 != null) {
                bitmap3 = Bitmap.createScaledBitmap(bitmap3, i, i, false);
            }
            int[] iArr = new int[(i * i)];
            for (int i4 = 0; i4 < i; i4++) {
                for (int i5 = 0; i5 < i; i5++) {
                    if (!encode.get(i5, i4)) {
                        iArr[(i4 * i) + i5] = i3;
                    } else if (bitmap3 != null) {
                        iArr[(i4 * i) + i5] = bitmap3.getPixel(i5, i4);
                    } else {
                        iArr[(i4 * i) + i5] = i2;
                    }
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            createBitmap.setPixels(iArr, 0, i, 0, 0, i, i);
            return bitmap2 != null ? addLogo(createBitmap, bitmap2, f) : createBitmap;
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Nullable
    private static Bitmap addLogo(@Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, float f) {
        if (bitmap == null) {
            return null;
        }
        if (bitmap2 == null) {
            return bitmap;
        }
        if (f < 0.0f || f > 1.0f) {
            f = 0.2f;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int width2 = bitmap2.getWidth();
        int height2 = bitmap2.getHeight();
        float f2 = (((float) width) * f) / ((float) width2);
        float f3 = (((float) height) * f) / ((float) height2);
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        int i = width / 2;
        int i2 = height / 2;
        canvas.scale(f2, f3, (float) i, (float) i2);
        canvas.drawBitmap(bitmap2, (float) (i - (width2 / 2)), (float) (i2 - (height2 / 2)), (Paint) null);
        return createBitmap;
    }

    public static Bitmap getBitmap(String str) {
        try {
            URLConnection openConnection = new URL(str).openConnection();
            openConnection.connect();
            return BitmapFactory.decodeStream(openConnection.getInputStream());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
