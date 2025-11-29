package com.bytedance.sdk.openadsdk.f.a;

import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* compiled from: LoadAdNoRspLog.java */
/* loaded from: classes.dex */
public class c extends d<c> {

    /* renamed from: a  reason: collision with root package name */
    private long f3050a;

    /* renamed from: b  reason: collision with root package name */
    private long f3051b;

    /* renamed from: ًٌٌٍٍَُُُُّّْٜٖٟٖٖٖٖٕٕٕٔٚٗٙٛٛٚٙٞٓٗٛ٘ٓٗٔٓ  reason: not valid java name and contains not printable characters */
    private static int m2059(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-575670980);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌَََََُُِِّٖٟٖٕٛٚٔٛٔٓٞٗٙٞٔٗٛٞٗٞٛٗ٘ٔٚ  reason: not valid java name and contains not printable characters */
    private static String m2060(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59192));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51940));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 19274));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public c a(long j2) {
        this.f3050a = j2;
        return this;
    }

    public c b(long j2) {
        this.f3051b = j2;
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.f.a.d, com.bytedance.sdk.openadsdk.f.a.b
    public JSONObject a() {
        JSONObject a2 = super.a();
        try {
            a2.put(m2060("\ue75b쪻䬺ﾍ\ue757쪇䬯ﾌ\ue74b쪻䬾ﾖ\ue755쪁").intern(), this.f3050a);
            a2.put(m2060("\ue74b쪻䬺ﾍ\ue757쪇䬯ﾌ\ue74b쪻䬾ﾖ\ue755쪁").intern(), this.f3051b);
        } catch (Exception unused) {
        }
        return a2;
    }
}
