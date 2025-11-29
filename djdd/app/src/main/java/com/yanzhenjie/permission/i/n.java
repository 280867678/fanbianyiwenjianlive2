package com.yanzhenjie.permission.i;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: PhoneStateReadTest.java */
/* loaded from: classes.dex */
class n implements m {

    /* renamed from: a  reason: collision with root package name */
    private Context f6148a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(Context context) {
        this.f6148a = context;
    }

    /* renamed from: ًٌٌَََََُِِّّْْْْٖٜٜٖٚٝٓٞٗٛٛٚٔٞٞٚٝٞٓ٘ٗٚٞ  reason: not valid java name and contains not printable characters */
    private static String m5452(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 55913));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 935));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30315));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍَُُِّْٟٕٟٕٖٕٟٕٟٖٚٓٙٚٝ٘٘ٓٔٔٗٞٙٞ٘ٝٔ  reason: not valid java name and contains not printable characters */
    private static int m5453(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1855767654;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.i.m
    public boolean test() throws Throwable {
        if (!this.f6148a.getPackageManager().hasSystemFeature(m5452("\uda08ω瘏ﾍ\uda06ώ瘏\uffd1\uda01φ瘙ﾛ\uda1eφ瘙ﾚ\uda47ϓ瘎ﾓ\uda0cϗ瘃ﾐ\uda07Ϟ").intern())) {
            return true;
        }
        TelephonyManager telephonyManager = (TelephonyManager) this.f6148a.getSystemService(m5452("\uda19Ϗ瘄ﾑ\uda0c").intern());
        return telephonyManager.getPhoneType() == 0 || !TextUtils.isEmpty(telephonyManager.getDeviceId()) || !TextUtils.isEmpty(telephonyManager.getSubscriberId());
    }
}
