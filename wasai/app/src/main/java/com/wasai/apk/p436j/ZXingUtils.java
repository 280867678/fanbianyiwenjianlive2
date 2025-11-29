package com.wasai.apk.p436j;

import android.graphics.Bitmap;
import com.google.p277a.BarcodeFormat;
import com.google.p277a.EncodeHintType;
import com.google.p277a.WriterException;
import com.google.p277a.p278a.BitMatrix;
import com.google.p277a.p280b.QRCodeWriter;
import java.util.Hashtable;

/* renamed from: com.wasai.apk.j.y */
/* loaded from: classes2.dex */
public class ZXingUtils {
    /* renamed from: a */
    public static Bitmap m3798a(String str, int i, int i2) {
        if (str != null) {
            try {
                if (!"".equals(str) && str.length() >= 1) {
                    Hashtable hashtable = new Hashtable();
                    hashtable.put(EncodeHintType.CHARACTER_SET, "utf-8");
                    hashtable.put(EncodeHintType.MARGIN, 1);
                    BitMatrix a = new QRCodeWriter().m9793a(str, BarcodeFormat.QR_CODE, i, i2, hashtable);
                    int[] iArr = new int[i * i2];
                    for (int i3 = 0; i3 < i2; i3++) {
                        for (int i4 = 0; i4 < i; i4++) {
                            if (a.m9800a(i4, i3)) {
                                iArr[(i3 * i) + i4] = -16777216;
                            } else {
                                iArr[(i3 * i) + i4] = -1;
                            }
                        }
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    createBitmap.setPixels(iArr, 0, i, 0, 0, i, i2);
                    return createBitmap;
                }
            } catch (WriterException e) {
                e.printStackTrace();
                return null;
            }
        }
        return null;
    }
}
