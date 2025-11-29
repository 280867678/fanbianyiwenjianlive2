package com.bytedance.sdk.openadsdk.core.e;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: BackHtmlModel.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private String f2005a;

    /* renamed from: b  reason: collision with root package name */
    private String f2006b;

    /* renamed from: c  reason: collision with root package name */
    private Map<String, String> f2007c;

    /* renamed from: ًٌٌَُُُِِّّٕٜٖٕٖٜٟٟٛٓٔٞ٘ٝٔ٘ٚٙٚٞٙ٘ٙ٘ٗ٘ٙٝٓ  reason: not valid java name and contains not printable characters */
    private static String m1297(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 27334));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61860));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 28501));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٌٍٍٍَُُُِّْٖٖٟٟٖٕٟٕٕٞٙٙٔٓٞٙ٘ٝٝٝٚٞٓٚٞ  reason: not valid java name and contains not printable characters */
    private static int m1298(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1846518392);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void a(String str) {
        this.f2005a = str;
    }

    public void b(String str) {
        this.f2006b = str;
    }

    public void a(Map<String, String> map) {
        this.f2007c = map;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.f2005a) && !TextUtils.isEmpty(this.f2006b)) {
            try {
                jSONObject.put(m1297("檳\uf1d6漹").intern(), this.f2005a);
                jSONObject.put(m1297("檮\uf1d0漸ﾓ").intern(), this.f2006b);
                JSONObject jSONObject2 = new JSONObject();
                if (this.f2007c != null && this.f2007c.size() > 0) {
                    for (Map.Entry<String, String> entry : this.f2007c.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put(m1297("檮\uf1c1漴ﾛ檣\uf1d6漦").intern(), jSONObject2);
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }
}
