package com.ss.android.socialbase.appdownloader.b;

import android.os.Build;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: Constants.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f5765a;

    static {
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        boolean z2 = !TextUtils.isEmpty(Build.VERSION.RELEASE);
        boolean z3 = !TextUtils.isEmpty(Build.ID);
        if (!m4897("켤脟陋").intern().equals(Build.VERSION.CODENAME) || TextUtils.isEmpty(Build.MODEL)) {
            z = false;
        }
        sb.append(m4897("켷脪陷ﾻ켙脭险ﾓ켙脻陣ﾚ켄").intern());
        if (z2) {
            sb.append(m4897("콙").intern());
            sb.append(Build.VERSION.RELEASE);
        }
        sb.append(m4897("콖腲陋ﾖ켘脯陿ￄ콖脏阼\uffdf켷脴陣ﾍ켙脳陣").intern());
        String intern = m4897("콖").intern();
        if (z2) {
            sb.append(intern);
            sb.append(Build.VERSION.RELEASE);
        }
        if (z || z3) {
            sb.append(m4897("콍").intern());
            if (z) {
                sb.append(intern);
                sb.append(Build.MODEL);
            }
            if (z3) {
                sb.append(m4897("콖脘陲ﾖ켚脾阨").intern());
                sb.append(Build.ID);
            }
        }
        sb.append(m4897("콟").intern());
        f5765a = sb.toString();
    }

    /* renamed from: ًٌٌٌٍٍٍٍٍٍََُِِّّْْٟٕٟٜٜٖٗٔٗ٘٘ٝ٘٘ٓٛٝٚٔٗٚ  reason: not valid java name and contains not printable characters */
    private static int m4896(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-307913433);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍََََُّّْٖٟٜٕٖٟٜٟٟٛٛ٘ٝٝٛٝٚ٘ٗٞٝٛٛٝ٘٘ٚ  reason: not valid java name and contains not printable characters */
    private static String m4897(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 53110));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 33114));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38407));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
