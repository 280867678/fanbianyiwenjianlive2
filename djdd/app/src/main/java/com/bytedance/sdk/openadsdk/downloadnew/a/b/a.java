package com.bytedance.sdk.openadsdk.downloadnew.a.b;

import a.b.a.g0;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* compiled from: LibEventExtra.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public k f3019a;

    /* renamed from: b  reason: collision with root package name */
    public String f3020b;

    /* renamed from: c  reason: collision with root package name */
    public String f3021c;

    /* renamed from: d  reason: collision with root package name */
    public JSONObject f3022d;

    public static a a() {
        return new a();
    }

    /* renamed from: ًٍٍُِِّْْٜٕٕٜٟٜٖٕٟٕٖٖٔٗٗ٘ٗٗٙٝٝٗ٘ٞٛٝٗٗٚٓٔ  reason: not valid java name and contains not printable characters */
    private static int m2021(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1148978644);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌَِِِّّّّّْْْٟٖٖٖٟٟٟٖ٘ٗٔٔٝٛٞٝٗٝٙٗٛٝ٘  reason: not valid java name and contains not printable characters */
    private static String m2022(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12406));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 52385));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43421));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public a b(String str) {
        this.f3021c = str;
        return this;
    }

    public static a a(JSONObject jSONObject) {
        JSONObject jSONObject2;
        String str;
        String str2;
        k kVar = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            str2 = jSONObject.optString(m2022("。쳀\ua9fa").intern(), null);
        } catch (Exception unused) {
            str2 = null;
            str = null;
        }
        try {
            str = jSONObject.optString(m2022("〚쳀\ua9ffﾚ〚").intern(), null);
            try {
                jSONObject2 = jSONObject.optJSONObject(m2022("〓쳙\ua9e9ﾍ〗").intern());
                try {
                    kVar = c.a(jSONObject.optJSONObject(m2022("〛쳀\ua9e9ﾚ〄쳈\ua9fcﾓ〩쳌\ua9f8ﾋ〗").intern()));
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                jSONObject2 = null;
            }
        } catch (Exception unused4) {
            str = null;
            jSONObject2 = str;
            return a().a(str2).b(str).b(jSONObject2).a(kVar);
        }
        return a().a(str2).b(str).b(jSONObject2).a(kVar);
    }

    public a b(JSONObject jSONObject) {
        this.f3022d = jSONObject;
        return this;
    }

    @g0
    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m2022("。쳀\ua9fa").intern(), this.f3020b);
            jSONObject.put(m2022("〚쳀\ua9ffﾚ〚").intern(), this.f3021c);
            if (this.f3022d != null) {
                jSONObject.put(m2022("〓쳙\ua9e9ﾍ〗").intern(), this.f3022d);
            }
            if (this.f3019a != null) {
                jSONObject.put(m2022("〛쳀\ua9e9ﾚ〄쳈\ua9fcﾓ〩쳌\ua9f8ﾋ〗").intern(), this.f3019a.X());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public a a(k kVar) {
        this.f3019a = kVar;
        return this;
    }

    public a a(String str) {
        this.f3020b = str;
        return this;
    }
}
