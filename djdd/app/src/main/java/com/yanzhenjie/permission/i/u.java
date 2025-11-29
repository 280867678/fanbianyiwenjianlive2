package com.yanzhenjie.permission.i;

import android.os.Environment;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;

/* compiled from: StorageWriteTest.java */
/* loaded from: classes.dex */
class u implements m {
    /* renamed from: ًٌٍٍٍَُِِِّّّّٖٖٕٟٜٖٕٟٖ٘٘ٓٛٔٚٛٗٓٛٙ٘ٝٙٞٚ٘  reason: not valid java name and contains not printable characters */
    private static String m5468(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 60050));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14457));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 39373));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٍٍٍََََِِّْْٖٟٟٜٕٕٚٔٝٙ٘ٚٝٗٙٔٙٗ٘ٗٔٗٔٔٛ  reason: not valid java name and contains not printable characters */
    private static int m5469(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1763668495);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.i.m
    public boolean test() throws Throwable {
        if (!TextUtils.equals(m5468("\ueaff㠖馸ﾑ\ueae6㠜馩").intern(), Environment.getExternalStorageState())) {
            return true;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (!externalStorageDirectory.exists()) {
            return true;
        }
        File file = new File(externalStorageDirectory, m5468("\uead3㠗馩ﾍ\ueafd㠐馩").intern());
        if (file.exists() && file.isFile() && !file.delete()) {
            return false;
        }
        if (!file.exists() && !file.mkdirs()) {
            return false;
        }
        File file2 = new File(file, m5468("\uead3㠷馉ﾭ\ueadd㠰馉\uffd1\ueac2㠼馟ﾲ\ueadb㠪馞ﾶ\ueadd㠷駣ﾫ\uead7㠪香").intern());
        if (file2.exists()) {
            return file2.delete();
        }
        return file2.createNewFile();
    }
}
