package com.duoduo.ui.widgets;

import android.content.Context;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView;
import net.lucode.hackware.magicindicator.h.b;

/* loaded from: classes.dex */
public class ScaleTransitionPagerTitleView extends ColorTransitionPagerTitleView {

    /* renamed from: c  reason: collision with root package name */
    private float f4613c = 0.75f;

    public ScaleTransitionPagerTitleView(Context context, int i2) {
        super(context);
        int a2 = b.a(context, i2);
        setPadding(a2, 0, a2, 0);
    }

    /* renamed from: ًًٌٍُِِِِِّْْٟٖٟٕٜٖٜٟٕٛٞٙٛ٘ٗٓٝ٘ٛ٘ٚٗٚٙ٘ٔٗ  reason: not valid java name and contains not printable characters */
    private static int m3667(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2038150957);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٍٍٍٍََُُُِِّّّّّٕٟٖٟٖٝٞٞٓٚٗ٘٘ٝٔٚٚٛ  reason: not valid java name and contains not printable characters */
    private static String m3668(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 38813));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29499));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34753));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d
    public void a(int i2, int i3, float f2, boolean z) {
        super.a(i2, i3, f2, z);
        if (Build.VERSION.SDK_INT >= 11) {
            float f3 = this.f4613c;
            setScaleX(f3 + ((1.0f - f3) * f2));
            float f4 = this.f4613c;
            setScaleY(f4 + ((1.0f - f4) * f2));
        }
    }

    @Override // net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.ColorTransitionPagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.titles.SimplePagerTitleView, net.lucode.hackware.magicindicator.buildins.commonnavigator.a.d
    public void b(int i2, int i3, float f2, boolean z) {
        super.b(i2, i3, f2, z);
        if (Build.VERSION.SDK_INT >= 11) {
            setScaleX(((this.f4613c - 1.0f) * f2) + 1.0f);
            setScaleY(((this.f4613c - 1.0f) * f2) + 1.0f);
        }
    }

    public float getMinScale() {
        return this.f4613c;
    }

    public void setMinScale(float f2) {
        this.f4613c = f2;
    }
}
