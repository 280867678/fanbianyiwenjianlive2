package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import android.view.View;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: IMediaCallback.java */
/* loaded from: classes.dex */
public interface a {
    /* renamed from: ًًًٌٍََُُُِِِّّْْٜٟٕٜٕٕٔ٘ٓ٘ٛٗٞٙٔٝ٘ٗ٘ٗٚٗٞ  reason: not valid java name and contains not printable characters */
    private static String m1613(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 62495));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54238));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38314));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍٍٍٍََََُِِّْٖٟٖٕٜٟٖٜٖٖٕٚٚٛٙٔٙ٘ٞٓ٘  reason: not valid java name and contains not printable characters */
    private static int m1614(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2135518371);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void a(b bVar, int i2);

    void a(b bVar, int i2, boolean z);

    void a(b bVar, SurfaceTexture surfaceTexture);

    void a(b bVar, SurfaceHolder surfaceHolder);

    void a(b bVar, SurfaceHolder surfaceHolder, int i2, int i3, int i4);

    void a(b bVar, View view);

    void a(b bVar, View view, boolean z, boolean z2);

    void b(b bVar, int i2);

    void b(b bVar, SurfaceTexture surfaceTexture);

    void b(b bVar, SurfaceHolder surfaceHolder);

    void b(b bVar, View view);

    void c(b bVar, View view);

    void d(b bVar, View view);

    void e(b bVar, View view);

    void f(b bVar, View view);

    void g();
}
