package com.bytedance.sdk.openadsdk.c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.u;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Iterator;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: AdEvent.java */
/* loaded from: classes.dex */
public class a implements i {

    /* renamed from: a  reason: collision with root package name */
    public final String f1697a;

    /* renamed from: b  reason: collision with root package name */
    public final JSONObject f1698b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, JSONObject jSONObject) {
        this.f1697a = str;
        this.f1698b = jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(Context context, String str, String str2, String str3, JSONObject jSONObject) {
        return new a(UUID.randomUUID().toString(), b(context, str, str2, str3, jSONObject));
    }

    private static JSONObject b(Context context, String str, String str2, String str3, JSONObject jSONObject) {
        String intern = m1087("䏧\ud9cb\u2d7dﾊ䏴").intern();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(m1087("䏴\ud9dc\u2d74ﾑ䏥\ud9f5ⵥﾌ").intern(), System.currentTimeMillis());
            jSONObject2.putOpt(m1087("䏥\ud9cb\u2d76").intern(), str);
            jSONObject2.putOpt(m1087("䏽\ud9cb\u2d73ﾚ䏽").intern(), str2);
            jSONObject2.putOpt(m1087("䏲\ud9cbⵥﾚ䏶\ud9c5ⵣﾆ").intern(), m1087("䏰\ud9daⵡﾠ䏤\ud9c4\u2d78ﾐ䏿").intern());
            try {
                jSONObject2.putOpt(intern, Long.valueOf(Long.parseLong(str3)));
            } catch (NumberFormatException unused) {
                jSONObject2.putOpt(intern, 0L);
            }
            jSONObject2.putOpt(m1087("䏸\ud9d9ⵎﾞ䏵\ud9f5\u2d74ﾉ䏴\ud9c4ⵥ").intern(), m1087("䎠").intern());
            jSONObject2.putOpt(m1087("䏿\ud9de").intern(), Integer.valueOf(u.c(context)));
            if (jSONObject != null) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject2.putOpt(next, jSONObject.opt(next));
                }
            }
        } catch (Exception unused2) {
        }
        return jSONObject2;
    }

    /* renamed from: ًًًًٌٍٍٍََِّّّٜٖٜٟٟٕٖٖٚ٘ٔٗٗٛٝ٘٘٘ٛٙٛٔ٘ٝٗٙ  reason: not valid java name and contains not printable characters */
    private static String m1087(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17297));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55722));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11537));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍَََُِّّّْْْٕٜٕٟٟٕٕٖٝٚٙٗ٘ٝٚٗٓٙٞٓٞٝٓٛٔ  reason: not valid java name and contains not printable characters */
    private static int m1088(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1997758343;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a a(String str, String str2, String str3, long j2, long j3, JSONObject jSONObject) {
        return new a(UUID.randomUUID().toString(), b(str, str2, str3, j2, j3, jSONObject));
    }

    public static a a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString(m1087("䏽\ud9c5\u2d72ﾞ䏽\ud9e3\u2d75").intern(), null);
            JSONObject optJSONObject = jSONObject.optJSONObject(m1087("䏴\ud9dc\u2d74ﾑ䏥").intern());
            if (!TextUtils.isEmpty(optString) && optJSONObject != null) {
                return new a(optString, optJSONObject);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public String a() {
        if (TextUtils.isEmpty(this.f1697a) || this.f1698b == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1087("䏽\ud9c5\u2d72ﾞ䏽\ud9e3\u2d75").intern(), this.f1697a);
            jSONObject.put(m1087("䏴\ud9dc\u2d74ﾑ䏥").intern(), this.f1698b);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    private static JSONObject b(String str, String str2, String str3, long j2, long j3, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(m1087("䏴\ud9dc\u2d74ﾑ䏥\ud9f5ⵥﾌ").intern(), System.currentTimeMillis());
            jSONObject2.putOpt(m1087("䏥\ud9cb\u2d76").intern(), str2);
            jSONObject2.putOpt(m1087("䏽\ud9cb\u2d73ﾚ䏽").intern(), str3);
            jSONObject2.putOpt(m1087("䏲\ud9cbⵥﾚ䏶\ud9c5ⵣﾆ").intern(), str);
            jSONObject2.putOpt(m1087("䏧\ud9cb\u2d7dﾊ䏴").intern(), Long.valueOf(j2));
            jSONObject2.putOpt(m1087("䏸\ud9d9ⵎﾞ䏵\ud9f5\u2d74ﾉ䏴\ud9c4ⵥ").intern(), m1087("䎠").intern());
            jSONObject2.putOpt(m1087("䏴\ud9d2ⵥﾠ䏧\ud9cb\u2d7dﾊ䏴").intern(), Long.valueOf(j3));
            if (jSONObject != null) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    jSONObject2.putOpt(next, jSONObject.opt(next));
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject2;
    }

    @Override // com.bytedance.sdk.openadsdk.c.i
    public String b() {
        return this.f1697a;
    }
}
