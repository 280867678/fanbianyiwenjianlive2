package com.bytedance.sdk.openadsdk.core.video.renderview;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: IRenderCallback.java */
/* loaded from: classes.dex */
public interface a {
    /* renamed from: ًًًًٌٌٍَُّّْْْْْٟٖٕٜٖٕٚٝٙٚٚ٘ٗٓٗٚٓٗ٘ٓٔٔٚٚ  reason: not valid java name and contains not printable characters */
    private static int m1683(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 62126833;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٍَََِِْٖٕٕٖٖٟٟٛٝٛٚٞٝٛٙٛٞٝ٘ٔٔٛ٘ٓٞٗٚ  reason: not valid java name and contains not printable characters */
    private static String m1684(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10734));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 32152));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 35723));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void a(SurfaceTexture surfaceTexture, int i2, int i3);

    void a(SurfaceHolder surfaceHolder);

    void a(SurfaceHolder surfaceHolder, int i2, int i3, int i4);

    boolean a(SurfaceTexture surfaceTexture);

    void b(SurfaceTexture surfaceTexture);

    void b(SurfaceTexture surfaceTexture, int i2, int i3);

    void b(SurfaceHolder surfaceHolder);
}
