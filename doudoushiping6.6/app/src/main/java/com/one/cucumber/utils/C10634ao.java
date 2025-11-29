package com.one.cucumber.utils;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.C7061b;
import com.google.zxing.qrcode.C7206b;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.util.Hashtable;

/* renamed from: com.one.cucumber.utils.ao */
/* loaded from: classes4.dex */
public class C10634ao {

    /* renamed from: a */
    private static int f36145a = 50;

    /* renamed from: a */
    public static Bitmap m36549a(String str) {
        return m36548a(str, 500);
    }

    /* renamed from: a */
    public static Bitmap m36548a(String str, int i) {
        try {
            Hashtable hashtable = new Hashtable();
            hashtable.put(EncodeHintType.CHARACTER_SET, "utf-8");
            C7061b a = new C7206b().mo46070a(str, BarcodeFormat.QR_CODE, i, i, hashtable);
            int[] iArr = new int[i * i];
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < i; i3++) {
                    if (a.m46793a(i3, i2)) {
                        iArr[(i2 * i) + i3] = -16777216;
                    } else {
                        iArr[(i2 * i) + i3] = -1;
                    }
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            createBitmap.setPixels(iArr, 0, i, 0, 0, i, i);
            return createBitmap;
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static Bitmap m36546a(String str, Bitmap bitmap) {
        return m36547a(str, 500, bitmap);
    }

    /* renamed from: a */
    public static Bitmap m36547a(String str, int i, Bitmap bitmap) {
        try {
            f36145a = i / 10;
            Hashtable hashtable = new Hashtable();
            hashtable.put(EncodeHintType.CHARACTER_SET, "utf-8");
            hashtable.put(EncodeHintType.MARGIN, 0);
            hashtable.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.H);
            C7061b a = new C7206b().mo46070a(str, BarcodeFormat.QR_CODE, i, i, hashtable);
            int f = a.m46776f();
            int i2 = f / 2;
            int g = a.m46775g() / 2;
            Matrix matrix = new Matrix();
            matrix.setScale((f36145a * 2.0f) / bitmap.getWidth(), (f36145a * 2.0f) / bitmap.getHeight());
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
            int[] iArr = new int[i * i];
            for (int i3 = 0; i3 < i; i3++) {
                for (int i4 = 0; i4 < i; i4++) {
                    if (i4 > i2 - f36145a && i4 < f36145a + i2 && i3 > g - f36145a && i3 < f36145a + g) {
                        iArr[(i3 * f) + i4] = createBitmap.getPixel((i4 - i2) + f36145a, (i3 - g) + f36145a);
                    } else if (a.m46793a(i4, i3)) {
                        iArr[(i3 * i) + i4] = -16777216;
                    } else {
                        iArr[(i3 * i) + i4] = -1;
                    }
                }
            }
            Bitmap createBitmap2 = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            createBitmap2.setPixels(iArr, 0, i, 0, 0, i, i);
            return createBitmap2;
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        }
    }
}
