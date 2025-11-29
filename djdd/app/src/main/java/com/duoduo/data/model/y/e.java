package com.duoduo.data.model.y;

import android.view.View;
import com.duoduo.mobads.gdt.nativ.IGdtNativeExpressADView;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: DDGDTTemplateAd.java */
/* loaded from: classes.dex */
public class e extends h {
    public e(IGdtNativeExpressADView iGdtNativeExpressADView) {
        this.f3796a = iGdtNativeExpressADView;
    }

    /* renamed from: ًًٌٌٌٍٍََََُُْْْٕٟٟٕٜٔٞٞ٘ٞٗ٘ٝٔٔٗٞٓٓٓٙ٘ٛٗ  reason: not valid java name and contains not printable characters */
    private static String m2647(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20959));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40158));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 15907));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍََََُِِِْْٕٜٜٖٖٜٟٜٗٔ٘ٝٝٗٚٝ٘ٞٛٗٓٙٛٙ  reason: not valid java name and contains not printable characters */
    private static int m2648(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 129552020;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.data.model.y.h
    public void a() {
        ((IGdtNativeExpressADView) this.f3796a).destroy();
    }

    @Override // com.duoduo.data.model.y.h
    public View b() {
        return ((IGdtNativeExpressADView) this.f3796a).getAdView();
    }

    @Override // com.duoduo.data.model.y.h
    public void d() {
        ((IGdtNativeExpressADView) this.f3796a).render();
    }

    @Override // com.duoduo.data.model.y.h
    public IGdtNativeExpressADView c() {
        return (IGdtNativeExpressADView) this.f3796a;
    }
}
