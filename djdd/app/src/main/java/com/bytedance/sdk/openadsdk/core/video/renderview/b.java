package com.bytedance.sdk.openadsdk.core.video.renderview;

import android.view.SurfaceHolder;
import android.view.View;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: IRenderView.java */
/* loaded from: classes.dex */
public interface b {

    /* compiled from: IRenderView.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًٌٌٌٍََِِّّّّٜٜٜٕٜٟٟٕٕٖٖٝٔٔٝ٘ٔ٘ٔٛٓٝٛٙٓٙٔ  reason: not valid java name and contains not printable characters */
        private static int m1687(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1737227141;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍَََُُِِِِْْٖٕٜٖٕٜٟٟٕٞٛٚٙ٘٘ٓٚٓٗٚٚٚٝٝٛ  reason: not valid java name and contains not printable characters */
        private static String m1688(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49348));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13801));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61570));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(int i2);
    }

    /* renamed from: ًًًًٌٍٍَُُُِّْْٖٜٟٟٕٖٔٗٞٚ٘ٝٙٔ٘ٔٔٔٚ٘ٔٙٗٞٝ  reason: not valid java name and contains not printable characters */
    private static String m1685(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59926));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24848));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 65343));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٍَُُِِِّّْْْٟٕٕٕٟٟٜٟ٘٘٘ٛٞٓ٘ٞٚٓٓٛٙٝٙٗٝٛٙٚ  reason: not valid java name and contains not printable characters */
    private static int m1686(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 72443948;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    void a(int i2, int i3);

    void a(com.bytedance.sdk.openadsdk.core.video.renderview.a aVar);

    SurfaceHolder getHolder();

    View getView();

    void setVisibility(int i2);
}
