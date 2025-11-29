package com.bytedance.sdk.openadsdk.core.i;

import com.bytedance.sdk.openadsdk.utils.af;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DnsItem.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    String f2241a;

    /* renamed from: b  reason: collision with root package name */
    int f2242b;

    /* renamed from: c  reason: collision with root package name */
    JSONArray f2243c;

    /* renamed from: d  reason: collision with root package name */
    List<String> f2244d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    long f2245e;

    /* renamed from: f  reason: collision with root package name */
    volatile boolean f2246f;

    private d() {
    }

    public static d a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            d dVar = new d();
            dVar.a(jSONObject.optString(m1408("籕陝損ﾋ").intern()));
            dVar.a(jSONObject.optInt(m1408("籉陆搒").intern(), 60));
            dVar.a(jSONObject.optJSONArray(m1408("籔陂損").intern()));
            dVar.a(jSONObject.optBoolean(m1408("簝陁搊ﾞ籉陁搚ﾑ籎陆搗ﾒ籘").intern(), false));
            long optLong = jSONObject.optLong(m1408("籎陆搟ﾍ籉陆搗ﾒ籘").intern(), 0L);
            if (optLong > 0) {
                dVar.a(optLong);
            } else {
                dVar.a(System.currentTimeMillis());
            }
            return dVar;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ًٌٌٌٌٍٍٍََُُِّْْٕٕٟٖٕٕٖٔٙٝٛٝٞٝ٘ٚٗٗٙ٘ٚٗٛٔ  reason: not valid java name and contains not printable characters */
    private static int m1407(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1625829082;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٌٌٍَََُُّْْٟٕٜٜٟٟٛٗٚٛٞٓٓ٘٘ٓٗ٘ٗٞٞ٘ٙٙ  reason: not valid java name and contains not printable characters */
    private static String m1408(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31805));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38450));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25726));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public int b() {
        return this.f2242b;
    }

    public JSONArray c() {
        return this.f2243c;
    }

    public boolean d() {
        return System.currentTimeMillis() - f() > ((long) (b() * 1000));
    }

    public String e() {
        List<String> list = this.f2244d;
        if (list == null || list.size() == 0) {
            return null;
        }
        int size = this.f2244d.size();
        double random = Math.random();
        double d2 = size;
        Double.isNaN(d2);
        int i2 = ((int) ((random * d2) + 0.5d)) - 1;
        if (i2 < 0) {
            i2 = 0;
        }
        return this.f2244d.get(i2);
    }

    public long f() {
        return this.f2245e;
    }

    public boolean g() {
        return this.f2246f;
    }

    public JSONObject h() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1408("籕陝損ﾋ").intern(), a());
            jSONObject.put(m1408("籉陆搒").intern(), b());
            jSONObject.put(m1408("籔陂損").intern(), c());
            jSONObject.put(m1408("籎陆搟ﾍ籉陆搗ﾒ籘").intern(), f());
            jSONObject.put(m1408("籎陆搟ﾋ籎陖搐ﾌ籉陛搓ﾚ").intern(), g());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String a() {
        return this.f2241a;
    }

    public void a(String str) {
        this.f2241a = str;
    }

    public void a(int i2) {
        this.f2242b = i2;
    }

    public void a(JSONArray jSONArray) {
        if (jSONArray != null) {
            this.f2243c = jSONArray;
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    String obj = jSONArray.get(i2).toString();
                    if (af.k(obj)) {
                        this.f2244d.add(obj);
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    public void a(long j2) {
        this.f2245e = j2;
    }

    public void a(boolean z) {
        this.f2246f = z;
    }
}
