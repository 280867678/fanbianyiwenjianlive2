package com.yanzhenjie.permission.i;

import android.content.Context;
import android.location.LocationManager;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* compiled from: LocationFineTest.java */
/* loaded from: classes.dex */
class k implements m {

    /* renamed from: a  reason: collision with root package name */
    private Context f6147a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(Context context) {
        this.f6147a = context;
    }

    /* renamed from: ًًًًٍٍَََُِْْْٕٕٖٖٕٜٟ٘٘ٛٞٚٚٚٛٛٞٓٔٛٛٔٝ٘٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m5444(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 997103413;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍَِّّّْْْْْٖٜٖٕٕٕٜ٘ٛ٘٘ٞٓٝٛٗٗٔٙٓ٘ٔٓٝٚ  reason: not valid java name and contains not printable characters */
    private static String m5445(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24255));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 37125));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42438));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.i.m
    public boolean test() throws Throwable {
        LocationManager locationManager = (LocationManager) this.f6147a.getSystemService(m5445("廓酪ꖥﾞ廋酬ꖩﾑ").intern());
        List<String> providers = locationManager.getProviders(true);
        String intern = m5445("廘酵ꖵ").intern();
        boolean contains = providers.contains(intern);
        boolean contains2 = providers.contains(m5445("廏酤ꖵﾌ廖酳ꖣ").intern());
        if (contains || contains2 || !this.f6147a.getPackageManager().hasSystemFeature(m5445("廞酫ꖢﾍ廐酬ꖢ\uffd1廗酤ꖴﾛ廈酤ꖴﾚ庑酩ꖩﾜ廞酱ꖯﾐ廑鄫ꖡﾏ廌").intern())) {
            return true;
        }
        return !locationManager.isProviderEnabled(intern);
    }
}
