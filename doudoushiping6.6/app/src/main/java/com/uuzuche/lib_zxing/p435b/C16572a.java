package com.uuzuche.lib_zxing.p435b;

import android.graphics.Bitmap;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7102g;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.C7061b;
import java.util.Hashtable;

/* renamed from: com.uuzuche.lib_zxing.b.a */
/* loaded from: classes5.dex */
public final class C16572a {

    /* renamed from: a */
    private static final int f52060a = -16777216;

    /* renamed from: a */
    public static Bitmap m22330a(String str, int i) throws WriterException {
        new Hashtable().put(EncodeHintType.CHARACTER_SET, "utf-8");
        C7061b a = new C7102g().mo46071a(str, BarcodeFormat.QR_CODE, i, i);
        int f = a.m46776f();
        int g = a.m46775g();
        int[] iArr = new int[f * g];
        for (int i2 = 0; i2 < g; i2++) {
            for (int i3 = 0; i3 < f; i3++) {
                if (a.m46793a(i3, i2)) {
                    iArr[(i2 * f) + i3] = -16777216;
                }
            }
        }
        Bitmap createBitmap = Bitmap.createBitmap(f, g, Bitmap.Config.ARGB_8888);
        createBitmap.setPixels(iArr, 0, f, 0, 0, f, g);
        return createBitmap;
    }
}
