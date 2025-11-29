package com.duoduo.util.w0;

import com.duoduo.util.s;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* compiled from: ResponseResult.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public int f5079a;

    /* renamed from: b  reason: collision with root package name */
    public String f5080b;

    /* renamed from: c  reason: collision with root package name */
    public int f5081c;

    /* renamed from: d  reason: collision with root package name */
    public int f5082d;

    public static l a(String str) {
        l lVar = new l();
        try {
            JSONObject jSONObject = new JSONObject(str);
            lVar.f5079a = s.a(jSONObject, m4181("़嗚蘝ﾼँ嗛蘌").intern(), 0);
            lVar.f5080b = s.a(jSONObject, m4181("ण嗚蘚ﾌए嗘蘌").intern(), (String) null);
            if (lVar.f5080b == null) {
                lVar.f5080b = s.a(jSONObject, m4181("ण嗌蘎").intern(), (String) null);
            }
            lVar.f5081c = s.a(jSONObject, m4181("ध嗑蘝ﾻए嗋蘈ￎ").intern(), 0);
            lVar.f5082d = s.a(jSONObject, m4181("ध嗑蘝ﾻए嗋蘈ￍ").intern(), 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return lVar;
    }

    /* renamed from: ًٌَََََُُُّّّّٖٜٟٖٜٜٗٝ٘ٚ٘ٞ٘ٗٞٛٝٛٚٛٛ٘٘٘ٙٛ  reason: not valid java name and contains not printable characters */
    private static String m4181(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2414));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 21951));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34409));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍََِّّّّّّْٟٟٜ٘ٔٔٛٞٞٗٛٓٞٛٙ٘ٚٓٚٞٝٗٔٞ  reason: not valid java name and contains not printable characters */
    private static int m4182(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1943398233;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
