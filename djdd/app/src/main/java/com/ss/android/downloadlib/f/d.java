package com.ss.android.downloadlib.f;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.b;
import d.k.a.b.b.c.a;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ModelUtil.java */
/* loaded from: classes.dex */
public class d {
    public static a a(long j2) {
        try {
            String string = b.r.a().getSharedPreferences(m4848("췊삇菤ﾞ췝삨菟ﾐ췎삙菗ﾐ췘삓菤ﾚ췏삒菕ﾋ").intern(), 0).getString(String.valueOf(j2), "");
            if (!TextUtils.isEmpty(string)) {
                return a.b(new JSONObject(string));
            }
            return null;
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: ًًٌٌٌٍٍٍَُُِِِْْٖٜٟٗٛٓٓٝٗٞٚٛٚٗٝٗٔٓٙٔٓٝٗٓ  reason: not valid java name and contains not printable characters */
    private static String m4848(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52665));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49399));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33723));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌُِِِِِّّّّّّٟٟٜٟٕٖٖٚٝٚٚٞٙٞٔٓٗٓٗٛٚٓٓٚ٘  reason: not valid java name and contains not printable characters */
    private static int m4849(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-718996252);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
