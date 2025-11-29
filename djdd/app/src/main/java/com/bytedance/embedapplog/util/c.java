package com.bytedance.embedapplog.util;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.embedapplog.c.h;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static volatile String f1483a;

    public static String a(Context context, h hVar) {
        if (TextUtils.isEmpty(f1483a)) {
            synchronized (c.class) {
                if (!TextUtils.isEmpty(f1483a)) {
                    return f1483a;
                }
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                String id = advertisingIdInfo != null ? advertisingIdInfo.getId() : null;
                if (TextUtils.isEmpty(id)) {
                    id = hVar.x().getString(m702("ṏ띐䕆ﾘṄ띚䕶ﾞṁ띛").intern(), null);
                } else if (!TextUtils.equals(hVar.x().getString(m702("ṏ띐䕆ﾘṄ띚䕶ﾞṁ띛").intern(), null), id)) {
                    a(context, id, hVar);
                }
                f1483a = id;
            }
        }
        return f1483a;
    }

    /* renamed from: ًًًًًٌٍٍَُُِِِّْْْٟٖٟٖٖٙٚٞٔٛٞٞٙ٘ٝٙ٘ٛٝٝٙٗ  reason: not valid java name and contains not printable characters */
    private static int m701(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1020594685);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٍٍٍَُُُِِّّّْْْٜٖٜٜٜٕٕٙ٘ٛٓٚٓٔ٘ٗٞٝ٘ٔٚٔ  reason: not valid java name and contains not printable characters */
    private static String m702(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7720));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46911));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17705));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private static void a(Context context, String str, h hVar) {
        if (!TextUtils.isEmpty(str) && context != null) {
            hVar.x().edit().putString(m702("ṏ띐䕆ﾘṄ띚䕶ﾞṁ띛").intern(), str).apply();
        }
    }
}
