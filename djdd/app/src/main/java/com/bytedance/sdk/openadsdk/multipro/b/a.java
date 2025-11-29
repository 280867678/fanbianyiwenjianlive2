package com.bytedance.sdk.openadsdk.multipro.b;

import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* compiled from: VideoControllerDataModel.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3441a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3442b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3443c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3444d;

    /* renamed from: e  reason: collision with root package name */
    public long f3445e;

    /* renamed from: f  reason: collision with root package name */
    public long f3446f;

    /* renamed from: g  reason: collision with root package name */
    public long f3447g;

    /* renamed from: ًٌٌٌٍٍََََُُِِّّّّّْْٟٟٜٟٚٓٛٝٛٔٓٙٔٔٞٙٞٝٙ  reason: not valid java name and contains not printable characters */
    private static String m2373(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 22356));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58247));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62913));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٍَُُُُِِّْْٟٟٖٟٜٜٕٚٔٚٙٚٛٗٔٛٚٙٗٔٓٙٓ  reason: not valid java name and contains not printable characters */
    private static int m2374(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1572718564);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public a a(boolean z) {
        this.f3444d = z;
        return this;
    }

    public a b(boolean z) {
        this.f3441a = z;
        return this;
    }

    public a c(boolean z) {
        this.f3442b = z;
        return this;
    }

    public a d(boolean z) {
        this.f3443c = z;
        return this;
    }

    public a a(long j2) {
        this.f3445e = j2;
        return this;
    }

    public a b(long j2) {
        this.f3446f = j2;
        return this;
    }

    public a c(long j2) {
        this.f3447g = j2;
        return this;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m2373("圽\ue3f4\uf582ﾐ圹\ue3f7\uf5adﾚ圠\ue3e2\uf5a5").intern(), this.f3441a);
            jSONObject.put(m2373("圽\ue3f4\uf587ﾍ圻\ue3ea\uf597ﾖ地\ue3e2\uf5aeﾻ圱\ue3f3\uf5a0ﾖ圸\ue3d7\uf5a0ﾘ圱").intern(), this.f3442b);
            jSONObject.put(m2373("圽\ue3f4\uf587ﾍ圻\ue3ea\uf585ﾚ圠\ue3e6\uf5a8ﾓ圄\ue3e6\uf5a6ﾚ").intern(), this.f3443c);
            jSONObject.put(m2373("地\ue3f2\uf5b3ﾞ圠\ue3ee\uf5aeﾑ").intern(), this.f3445e);
            jSONObject.put(m2373("圠\ue3e8\uf5b5ﾞ圸\ue3d7\uf5adﾞ圭\ue3c3\uf5b4ﾍ圵\ue3f3\uf5a8ﾐ场").intern(), this.f3446f);
            jSONObject.put(m2373("圷\ue3f2\uf5b3ﾍ圱\ue3e9\uf5b5ﾯ圸\ue3e6\uf5b8ﾯ圻\ue3f4\uf5a8ﾋ圽\ue3e8\uf5af").intern(), this.f3447g);
            jSONObject.put(m2373("圽\ue3f4\uf580ﾊ圠\ue3e8\uf591ﾓ圵\ue3fe").intern(), this.f3444d);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        a aVar = new a();
        aVar.b(jSONObject.optBoolean(m2373("圽\ue3f4\uf582ﾐ圹\ue3f7\uf5adﾚ圠\ue3e2\uf5a5").intern()));
        aVar.c(jSONObject.optBoolean(m2373("圽\ue3f4\uf587ﾍ圻\ue3ea\uf597ﾖ地\ue3e2\uf5aeﾻ圱\ue3f3\uf5a0ﾖ圸\ue3d7\uf5a0ﾘ圱").intern()));
        aVar.d(jSONObject.optBoolean(m2373("圽\ue3f4\uf587ﾍ圻\ue3ea\uf585ﾚ圠\ue3e6\uf5a8ﾓ圄\ue3e6\uf5a6ﾚ").intern()));
        aVar.a(jSONObject.optLong(m2373("地\ue3f2\uf5b3ﾞ圠\ue3ee\uf5aeﾑ").intern()));
        aVar.b(jSONObject.optLong(m2373("圠\ue3e8\uf5b5ﾞ圸\ue3d7\uf5adﾞ圭\ue3c3\uf5b4ﾍ圵\ue3f3\uf5a8ﾐ场").intern()));
        aVar.c(jSONObject.optLong(m2373("圷\ue3f2\uf5b3ﾍ圱\ue3e9\uf5b5ﾯ圸\ue3e6\uf5b8ﾯ圻\ue3f4\uf5a8ﾋ圽\ue3e8\uf5af").intern()));
        aVar.a(jSONObject.optBoolean(m2373("圽\ue3f4\uf580ﾊ圠\ue3e8\uf591ﾓ圵\ue3fe").intern()));
        return aVar;
    }
}
