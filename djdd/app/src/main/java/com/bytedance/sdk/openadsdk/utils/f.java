package com.bytedance.sdk.openadsdk.utils;

import a.b.a.h0;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.ByteArrayOutputStream;

/* compiled from: BitmapUtils.java */
/* loaded from: classes.dex */
public class f {
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
        if (r1 == null) goto L_0x002a;
     */
    @a.b.a.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(android.graphics.Bitmap r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0026
            r1.<init>()     // Catch: all -> 0x0026
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: all -> 0x0027
            r3 = 100
            r4.compress(r2, r3, r1)     // Catch: all -> 0x0027
            r1.flush()     // Catch: all -> 0x0027
            r1.close()     // Catch: all -> 0x0027
            byte[] r4 = r1.toByteArray()     // Catch: all -> 0x0027
            r2 = 0
            java.lang.String r0 = android.util.Base64.encodeToString(r4, r2)     // Catch: all -> 0x0027
        L_0x001f:
            r1.flush()     // Catch: all -> 0x002a
            r1.close()     // Catch: all -> 0x002a
            goto L_0x002a
        L_0x0026:
            r1 = r0
        L_0x0027:
            if (r1 == 0) goto L_0x002a
            goto L_0x001f
        L_0x002a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.utils.f.a(android.graphics.Bitmap):java.lang.String");
    }

    public static byte[] b(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bitmap.getByteCount());
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: ًًٌٌٌٍٍََُُُُِِّّّّْْٕٖٟٕٜٓ٘ٞ٘ٗٝٓٓٙ٘ٞٓ٘ٗ  reason: not valid java name and contains not printable characters */
    private static String m2457(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 65335));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1901));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62659));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍََُُّْْٖٖٕٕٕٕٖٖٖٗٔ٘ٞٝٚٗٓٙ٘٘ٓٔٞٙٙ٘ٚٓ  reason: not valid java name and contains not printable characters */
    private static int m2458(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1254155012;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @h0
    public static Bitmap a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] decode = Base64.decode(str, 0);
            return BitmapFactory.decodeByteArray(decode, 0, decode.length);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Bitmap a(Bitmap bitmap, int i2, int i3) {
        int i4;
        if (bitmap == null) {
            return null;
        }
        if (bitmap.isRecycled()) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        String intern = m2457("ｵ܄\uf4b7ﾒｖܝ\uf496ﾋ～܁\uf4b0").intern();
        Log.i(intern, width + m2457("７܂\uf4b1ﾖｐ܄\uf4adﾨ～܉\uf4b7ﾗ").intern());
        Log.i(intern, height + m2457("７܂\uf4b1ﾖｐ܄\uf4adﾷｒ܄\uf4a4ﾗｃ").intern());
        if (width < i2 && height < i3) {
            return bitmap;
        }
        if (width > i2) {
            double d2 = width;
            Double.isNaN(d2);
            double d3 = i2;
            Double.isNaN(d3);
            double d4 = height;
            Double.isNaN(d4);
            i4 = (int) Math.floor(d4 / ((d2 * 1.0d) / d3));
            if (i2 > 0 && i4 > 0) {
                bitmap = Bitmap.createScaledBitmap(bitmap, i2, i4, false);
            }
        } else {
            i2 = width;
            i4 = height;
        }
        if (i4 <= i3) {
            i3 = i4;
        } else if (i2 > 0 && i3 > 0) {
            bitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
        }
        Log.i(intern, i2 + m2457("７ܚ\uf4aaﾛｃ܅").intern());
        Log.i(intern, i3 + m2457("７܅\uf4a6ﾖｐ܅\uf4b7").intern());
        return bitmap;
    }
}
