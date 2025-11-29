package com.yanzhenjie.permission.i;

import android.content.Context;
import android.location.LocationManager;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* compiled from: LocationCoarseTest.java */
/* loaded from: classes.dex */
class j implements m {

    /* renamed from: a  reason: collision with root package name */
    private Context f6146a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(Context context) {
        this.f6146a = context;
    }

    /* renamed from: ًًٌٍَِِِِِِّّّْْٟٕٜٜٟٟٟٟٕٔٞٓٞٗٓٗ٘ٝٓٝ٘ٗٚٙ  reason: not valid java name and contains not printable characters */
    private static String m5442(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 13040));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29087));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20514));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًََُُِِّّّْْْٜٖٟٖٖٟٝٚٙٛٞٙٗٞٗٞٔٝٝٙٙٙٚٔٓ٘  reason: not valid java name and contains not printable characters */
    private static int m5443(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-93602677);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.i.m
    public boolean test() throws Throwable {
        LocationManager locationManager = (LocationManager) this.f6146a.getSystemService(m5442("㊜燰偁ﾞ㊄燶偍ﾑ").intern());
        List<String> providers = locationManager.getProviders(true);
        String intern = m5442("㊞燺偖ﾈ㊟燭偉").intern();
        if (!providers.contains(intern) && this.f6146a.getPackageManager().hasSystemFeature(m5442("㊑燱偆ﾍ㊟燶偆\uffd1㊘燾偐ﾛ㊇燾偐ﾚ㋞燳偍ﾜ㊑燫偋ﾐ㊞熱偌ﾚ㊄燨偍ﾍ㊛").intern())) {
            return !locationManager.isProviderEnabled(intern);
        }
        return true;
    }
}
