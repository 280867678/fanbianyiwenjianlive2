package net.lucode.hackware.magicindicator.h;

import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ArgbEvaluatorHolder.java */
/* loaded from: classes.dex */
public class a {
    public static int a(float f2, int i2, int i3) {
        int i4 = (i2 >> 24) & ISdkLite.REGION_UNSET;
        int i5 = (i2 >> 16) & ISdkLite.REGION_UNSET;
        int i6 = (i2 >> 8) & ISdkLite.REGION_UNSET;
        int i7 = i2 & ISdkLite.REGION_UNSET;
        int i8 = (i3 >> 24) & ISdkLite.REGION_UNSET;
        int i9 = (i3 >> 16) & ISdkLite.REGION_UNSET;
        int i10 = (i3 >> 8) & ISdkLite.REGION_UNSET;
        return ((i4 + ((int) ((i8 - i4) * f2))) << 24) | ((i5 + ((int) ((i9 - i5) * f2))) << 16) | ((i6 + ((int) ((i10 - i6) * f2))) << 8) | (i7 + ((int) (f2 * ((i3 & ISdkLite.REGION_UNSET) - i7))));
    }
}
