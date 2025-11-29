package com.seven.movie.commonres.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.common.use.util.ImageUtils;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.util.Hashtable;
import java.util.Map;

public class QRCode {
    private static int QRCODE_BLANK_WIDTH = 20;
    private static int QRCODE_IMAGE_WIDTH = 4;
    public static int QRCODE_WIDTH = 1024;

    public static Bitmap createQRCode(String str, int i) {
        try {
            Map hashtable = new Hashtable();
            hashtable.put(EncodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
            hashtable.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            str = deleteWhite(new QRCodeWriter().encode(str, BarcodeFormat.QR_CODE, i, i, hashtable));
            int width = str.getWidth();
            int[] iArr = new int[(width * width)];
            for (int i2 = 0; i2 < width; i2++) {
                for (int i3 = 0; i3 < width; i3++) {
                    if (str.get(i3, i2)) {
                        iArr[(i2 * width) + i3] = -16777216;
                    }
                }
            }
            str = Bitmap.createBitmap(width, width, Config.ARGB_8888);
            str.setPixels(iArr, 0, width, 0, 0, width, width);
            return str;
        } catch (String str2) {
            str2.printStackTrace();
            return null;
        }
    }

    public static Bitmap createQRWhiteBgCode(String str, int i) {
        try {
            Map hashtable = new Hashtable();
            hashtable.put(EncodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
            hashtable.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            str = deleteWhite(new QRCodeWriter().encode(str, BarcodeFormat.QR_CODE, i, i, hashtable));
            int width = str.getWidth();
            int[] iArr = new int[(width * width)];
            for (int i2 = 0; i2 < width; i2++) {
                for (int i3 = 0; i3 < width; i3++) {
                    if (str.get(i3, i2)) {
                        iArr[(i2 * width) + i3] = -16777216;
                    } else {
                        iArr[(i2 * width) + i3] = -1;
                    }
                }
            }
            str = Bitmap.createBitmap(width, width, Config.ARGB_8888);
            str.setPixels(iArr, 0, width, 0, 0, width, width);
            return ImageUtils.scale(str, i, i, true);
        } catch (String str2) {
            str2.printStackTrace();
            return null;
        }
    }

    private static BitMatrix updateBit(BitMatrix bitMatrix, int i) {
        int i2 = i * 2;
        int[] enclosingRectangle = bitMatrix.getEnclosingRectangle();
        int i3 = enclosingRectangle[2] + i2;
        int i4 = enclosingRectangle[3] + i2;
        BitMatrix bitMatrix2 = new BitMatrix(i3, i4);
        bitMatrix2.clear();
        for (int i5 = i; i5 < i3 - i; i5++) {
            for (int i6 = i; i6 < i4 - i; i6++) {
                if (bitMatrix.get((i5 - i) + enclosingRectangle[0], (i6 - i) + enclosingRectangle[1])) {
                    bitMatrix2.set(i5, i6);
                }
            }
        }
        return bitMatrix2;
    }

    public static Bitmap createQRCodeWithLogo(String str, int i, Bitmap bitmap) {
        try {
            Map hashtable = new Hashtable();
            hashtable.put(EncodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
            hashtable.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            BitMatrix deleteWhite = deleteWhite(new QRCodeWriter().encode(str, BarcodeFormat.QR_CODE, i, i, hashtable));
            int width = deleteWhite.getWidth();
            int i2 = width / (QRCODE_IMAGE_WIDTH * 2);
            int i3 = width / 2;
            int height = deleteWhite.getHeight() / 2;
            Matrix matrix = new Matrix();
            float f = ((float) i2) * 2.0f;
            matrix.setScale(f / ((float) bitmap.getWidth()), f / ((float) bitmap.getHeight()));
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
            int[] iArr = new int[(width * width)];
            int i4 = 0;
            while (i4 < width) {
                int i5 = 0;
                while (i5 < width) {
                    if (i5 > i3 - i2 && i5 < i3 + i2 && i4 > height - i2 && i4 < height + i2) {
                        iArr[(i4 * width) + i5] = createBitmap.getPixel((i5 - i3) + i2, (i4 - height) + i2);
                    } else if (deleteWhite.get(i5, i4)) {
                        iArr[(i4 * width) + i5] = -16777216;
                    } else {
                        iArr[(i4 * width) + i5] = -1;
                    }
                    i5++;
                }
                i4++;
            }
            Bitmap createBitmap2 = Bitmap.createBitmap(width, width, Config.ARGB_8888);
            createBitmap2.setPixels(iArr, 0, width, 0, 0, width, width);
            return createBitmap2;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static BitMatrix deleteWhite(BitMatrix bitMatrix) {
        int[] enclosingRectangle = bitMatrix.getEnclosingRectangle();
        int width = bitMatrix.getWidth() / QRCODE_BLANK_WIDTH;
        int height = bitMatrix.getHeight() / QRCODE_BLANK_WIDTH;
        int i = enclosingRectangle[2];
        int i2 = enclosingRectangle[3];
        BitMatrix bitMatrix2 = new BitMatrix((width * 2) + i, (height * 2) + i2);
        bitMatrix2.clear();
        for (int i3 = 0; i3 < i; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                if (bitMatrix.get(enclosingRectangle[0] + i3, enclosingRectangle[1] + i4)) {
                    bitMatrix2.set(width + i3, i4 + height);
                }
            }
        }
        return bitMatrix2;
    }

    public static Bitmap getBitmapFromResources(Context context, int i) {
        return BitmapFactory.decodeResource(context.getResources(), i);
    }

    public static Bitmap drawable2Bitmaop(Drawable drawable) {
        return ((BitmapDrawable) drawable).getBitmap();
    }
}
