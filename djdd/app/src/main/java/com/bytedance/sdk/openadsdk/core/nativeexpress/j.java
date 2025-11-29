package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.multipro.b.a;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: TTNativeExpressVideoAdImpl.java */
/* loaded from: classes.dex */
public class j extends g {
    public j(Context context, k kVar, AdSlot adSlot) {
        super(context, kVar, adSlot);
    }

    /* renamed from: ًٌٌٍٍٍََََُُُِِّّّّّّْْٟٜٜٖٜٕٝٓ٘٘ٓٙٓ٘ٔٔ٘  reason: not valid java name and contains not printable characters */
    private static String m1501(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 57637));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37442));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34265));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍَََُُِِِّٕٖٜٟٕٜ٘ٚٚٔٓٞٗٗٚٚٓٔٞٓٛٔٙٙ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m1502(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1951249360);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.g
    public void a(Context context, k kVar, AdSlot adSlot) {
        this.f2352a = new NativeExpressVideoView(context, kVar, adSlot, m1501("\ue140鈯薻ﾚ\ue141鈧薽ﾠ\ue144鈦").intern());
        a(this.f2352a, this.f2354c);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public a getVideoModel() {
        NativeExpressView nativeExpressView = this.f2352a;
        if (nativeExpressView != null) {
            return ((NativeExpressVideoView) nativeExpressView).getVideoModel();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.h, com.bytedance.sdk.openadsdk.TTNativeExpressAd
    public void setVideoAdListener(TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener) {
        NativeExpressView nativeExpressView = this.f2352a;
        if (nativeExpressView != null) {
            nativeExpressView.setVideoAdListener(expressVideoAdListener);
        }
    }
}
