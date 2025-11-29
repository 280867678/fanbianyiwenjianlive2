package com.bytedance.sdk.openadsdk.core.e;

import com.bytedance.sdk.openadsdk.utils.af;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONArray;

/* compiled from: NetExtParams.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public final String f2088a = af.b();

    /* renamed from: b  reason: collision with root package name */
    public int f2089b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f2090c = -1;

    /* renamed from: d  reason: collision with root package name */
    public JSONArray f2091d = null;

    /* renamed from: e  reason: collision with root package name */
    public int f2092e = 1;

    /* renamed from: f  reason: collision with root package name */
    public long f2093f;

    /* renamed from: ٌٍٍٍَََُِّّْٜٕٜٕٜٟٕٜٟٕٕٟٞٞٞٓ٘ٗ٘ٚٚٞ٘ٗٚٙٗٞ  reason: not valid java name and contains not printable characters */
    private static String m1325(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 50998));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 31427));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25927));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍََُِّْْٕٟٟٕٟٖٜٜٜٞٚٔ٘٘ٝٛٝٓٛٞٙٞٞٙٙٔٓ  reason: not valid java name and contains not printable characters */
    private static int m1326(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-343542158);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public l a() {
        l lVar = new l();
        lVar.f2089b = this.f2089b;
        lVar.f2090c = this.f2090c;
        lVar.f2091d = this.f2091d;
        lVar.f2092e = this.f2092e;
        lVar.f2093f = this.f2093f;
        return lVar;
    }
}
