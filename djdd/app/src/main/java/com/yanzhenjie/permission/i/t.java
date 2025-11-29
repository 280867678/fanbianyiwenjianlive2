package com.yanzhenjie.permission.i;

import android.os.Environment;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;

/* compiled from: StorageReadTest.java */
/* loaded from: classes.dex */
class t implements m {
    /* renamed from: ٌٌٍََُُُُِِِّّْْْْْٕٖٖٕ٘ٗٙٞٓٗٔٓٔٔٓٛٗٞٛٗٛ  reason: not valid java name and contains not printable characters */
    private static int m5466(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 163317873;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌٍٍَُِّّْْٖٜٟٖٜٟٚٚٛٗٓٛٓٚٙٝٛٓٙٞٓٛ٘ٙٙ  reason: not valid java name and contains not printable characters */
    private static String m5467(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29421));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1987));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 46531));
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
        if (!TextUtils.equals(m5467("犀ެ떶ﾑ犙ަ떧").intern(), Environment.getExternalStorageState())) {
            return true;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (!externalStorageDirectory.exists()) {
            return true;
        }
        return externalStorageDirectory.lastModified() > 0 && externalStorageDirectory.list() != null;
    }
}
