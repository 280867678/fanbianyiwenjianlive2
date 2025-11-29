package com.bytedance.sdk.openadsdk.c;

import a.b.a.g0;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.c.c;
import com.bytedance.sdk.openadsdk.core.e.e;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.r;
import com.bytedance.sdk.openadsdk.dislike.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.i;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AdEventManager.java */
/* loaded from: classes.dex */
public class d {
    public static void a(Context context, k kVar, String str, Map<String, Object> map) {
        Context a2 = context == null ? n.a() : context;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(m1097("홲ꔇ邂ﾖ홵ꔇ").intern(), i.d(a2).toString());
            jSONObject2.put(m1097("홿ꔑ邫ﾜ홷ꔁ邜ﾚ").intern(), kVar.P() ? 1 : 0);
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
            jSONObject.putOpt(m1097("홺ꔍ邓ﾠ홳ꔚ邀ﾍ홷").intern(), kVar.J());
            double currentTimeMillis = System.currentTimeMillis() / 1000;
            double g2 = af.g(kVar.J());
            Double.isNaN(currentTimeMillis);
            float floatValue = Double.valueOf(currentTimeMillis - g2).floatValue();
            String intern = m1097("홥ꔊ邛ﾈ홉ꔖ邝ﾒ홳").intern();
            if (floatValue <= CropImageView.DEFAULT_ASPECT_RATIO) {
                floatValue = CropImageView.DEFAULT_ASPECT_RATIO;
            }
            jSONObject.putOpt(intern, Float.valueOf(floatValue));
        } catch (JSONException unused) {
        }
        n.c().a(a.a(a2, str, m1097("홥ꔊ邛ﾈ").intern(), kVar.G(), jSONObject));
        String a3 = com.bytedance.sdk.openadsdk.core.i.a(n.a());
        if (!TextUtils.isEmpty(a3)) {
            n.g().a(a3, kVar.B(), true);
        }
        if (s.c()) {
            s.c(m1097("홗ꔆ邱ﾉ홳ꔌ邀").intern(), m1097("홥ꔊ邛ﾈ혶").intern() + kVar.G());
        }
        if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.i.a(context))) {
            r.b(com.bytedance.sdk.openadsdk.core.i.a(context)).c(m1097("홗ꔆ邧ﾗ홹ꔕ").intern());
        }
    }

    public static void a(k kVar) {
    }

    public static void b(Context context, k kVar, String str, Map<String, Object> map) {
        if (context == null) {
            context = n.a();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(m1097("홺ꔍ邓ﾠ홳ꔚ邀ﾍ홷").intern(), kVar.J());
        } catch (Exception unused) {
        }
        n.c().a(a.a(context, str, m1097("홤ꔇ邚ﾛ홳ꔐ邫ﾗ혣ꔽ邐ﾚ홢ꔇ邗ﾋ").intern(), kVar.G(), jSONObject));
    }

    public static void c(Context context, k kVar, String str, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        String intern = m1097("홿ꔌ邇ﾋ홷ꔎ邘ﾠ홡ꔃ邆ﾑ").intern();
        if (map == null || map.size() <= 0) {
            c(context, kVar, intern, str);
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (Exception unused) {
        }
        c(context, kVar, intern, str, jSONObject);
    }

    public static void d(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            c(context, kVar, str, str2);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (Exception unused) {
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void e(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            c(context, kVar, str, str2);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (Exception unused) {
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void f(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            c(context, kVar, str, str2);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (Exception unused) {
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void g(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            c(context, kVar, str, str2);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (Exception unused) {
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void h(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            c(context, kVar, str, str2);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (Exception unused) {
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void i(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(m1097("홤ꔇ邒ﾚ홤").intern(), m1097("홷ꔗ邀ﾐ홉ꔁ邛ﾑ홢ꔐ邛ﾓ").intern());
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void j(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                s.b(th.toString());
            }
        }
        jSONObject2.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject.toString());
        c(context, kVar, str, str2, jSONObject2);
    }

    public static void k(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                s.b(th.toString());
            }
        }
        jSONObject2.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject.toString());
        c(context, kVar, str, str2, jSONObject2);
    }

    public static void l(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        m(context, kVar, str, str2, map);
    }

    public static void m(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                s.b(th.toString());
            }
        }
        jSONObject2.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject.toString());
        c(context, kVar, str, str2, jSONObject2);
    }

    public static void n(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        c(context, kVar, str, str2, jSONObject);
    }

    public static void o(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        c(context, kVar, str, str2, jSONObject);
    }

    public static void p(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (Exception unused) {
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void q(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(m1097("홤ꔇ邒ﾚ홤").intern(), str2);
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (Throwable unused) {
        }
        c(context, kVar, str, m1097("홵ꔎ邝ﾜ홽ꔽ邛ﾏ홳ꔌ").intern(), jSONObject);
    }

    public static void r(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        c(context, kVar, str, str2, jSONObject);
    }

    /* renamed from: ًًٌٌٍُُِِِِّّٖٕٖٕٕٜٟٕٜٔٞٔٛٞٛٝٔ٘ٝٛٞٔ٘ٛٔٞٝ  reason: not valid java name and contains not printable characters */
    private static String m1097(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54806));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42338));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 37108));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍَُُِّْْٟٜٖٕٟٟٜٖٛٔٛٙٙ٘ٝٞٙ٘٘ٞٛٞٚٞٛٙٞ  reason: not valid java name and contains not printable characters */
    private static int m1098(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2101163104);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void b(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        if (map == null || map.size() <= 0) {
            c(context, kVar, str, str2);
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (Exception unused) {
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void c(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        if (map == null || map.size() <= 0) {
            c(context, kVar, str, str2);
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (Exception unused) {
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void b(Context context, k kVar, String str, String str2) {
        c(context, kVar, str, str2);
    }

    public static void b(Context context, k kVar, String str, String str2, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        c(context, kVar, str, str2, jSONObject);
    }

    private static void c(Context context, k kVar, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt(m1097("홺ꔍ邓ﾠ홳ꔚ邀ﾍ홷").intern(), kVar.J());
        } catch (JSONException unused) {
        }
        n.c().a(a.a(context, str, str2, kVar.G(), jSONObject));
        if (s.c()) {
            s.c(m1097("홗ꔆ邱ﾉ홳ꔌ邀").intern(), m1097("홢ꔃ邓ￅ혶").intern() + str + m1097("홺ꔃ邖ﾚ홺ꕘ郔").intern() + str2 + m1097("혶").intern() + kVar.G());
        }
    }

    public static void a(k kVar, String str, String str2, long j2) {
        String intern = m1097("홺ꔍ邕ﾛ홉ꔃ邐ﾠ홲ꔗ邆ﾞ홢ꔋ邛ﾑ").intern();
        String intern2 = m1097("홲ꔍ邃ﾑ홺ꔍ邕ﾛ홉ꔁ邆ﾚ홷ꔖ邝ﾉ홳ꔽ邐ﾊ홤ꔃ邀ﾖ홹ꔌ").intern();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(m1097("홲ꔇ邂ﾖ홵ꔇ").intern(), i.d(n.a()).toString());
            if (str2.equals(intern2)) {
                jSONObject2.put(intern2, j2);
            } else if (str2.equals(intern)) {
                jSONObject2.put(intern, j2);
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
            jSONObject.putOpt(m1097("홺ꔍ邓ﾠ홳ꔚ邀ﾍ홷").intern(), kVar.J());
        } catch (JSONException unused) {
        }
        n.c().a(a.a(n.a(), str, str2, kVar.G(), jSONObject));
    }

    private static void c(Context context, k kVar, String str, String str2, JSONObject jSONObject) {
        if (kVar != null) {
            if (jSONObject != null) {
                try {
                    jSONObject.putOpt(m1097("홺ꔍ邓ﾠ홳ꔚ邀ﾍ홷").intern(), kVar.J());
                } catch (JSONException unused) {
                }
            }
            n.c().a(a.a(context, str, str2, kVar.G(), jSONObject));
            if (s.c()) {
                s.c(m1097("홗ꔆ邱ﾉ홳ꔌ邀").intern(), m1097("홢ꔃ邓ￅ혶").intern() + str + m1097("홺ꔃ邖ﾚ홺ꕘ郔").intern() + str2 + m1097("혶").intern() + kVar.G());
            }
        }
    }

    public static void a(k kVar, String str, Map<String, Object> map) {
        Context a2 = n.a();
        JSONObject jSONObject = new JSONObject();
        String intern = m1097("홺ꔍ邕ﾛ홉ꔃ邐ﾠ홲ꔗ邆ﾞ홢ꔋ邛ﾑ").intern();
        if (map == null || map.size() <= 0) {
            c(a2, kVar, str, intern);
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(m1097("홲ꔇ邂ﾖ홵ꔇ").intern(), i.d(a2).toString());
            Object remove = map.remove(m1097("홢ꔍ邀ﾞ홺ꔽ邀ﾖ홻ꔇ").intern());
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            boolean z = remove instanceof Long;
            String intern2 = m1097("홲ꔗ邆ﾞ홢ꔋ邛ﾑ").intern();
            if (z) {
                jSONObject.put(intern2, remove);
            } else {
                jSONObject.put(intern2, 0);
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (Exception unused) {
        }
        c(a2, kVar, str, intern, jSONObject);
    }

    public static void a(Context context, String str, k kVar, e eVar, String str2, boolean z, Map<String, Object> map) {
        if (context == null) {
            context = n.a();
        }
        JSONObject jSONObject = new JSONObject();
        if (eVar != null) {
            try {
                JSONObject a2 = eVar.a();
                a2.put(m1097("홲ꔇ邂ﾖ홵ꔇ").intern(), i.d(context).toString());
                a2.put(m1097("홿ꔑ邫ﾉ홷ꔎ邝ﾛ").intern(), z);
                if (map != null) {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        a2.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), a2.toString());
            } catch (JSONException unused) {
            }
        }
        jSONObject.putOpt(m1097("홺ꔍ邓ﾠ홳ꔚ邀ﾍ홷").intern(), kVar.J());
        double currentTimeMillis = System.currentTimeMillis() / 1000;
        double g2 = af.g(kVar.J());
        Double.isNaN(currentTimeMillis);
        float floatValue = Double.valueOf(currentTimeMillis - g2).floatValue();
        String intern = m1097("홥ꔊ邛ﾈ홉ꔖ邝ﾒ홳").intern();
        if (floatValue <= CropImageView.DEFAULT_ASPECT_RATIO) {
            floatValue = CropImageView.DEFAULT_ASPECT_RATIO;
        }
        jSONObject.putOpt(intern, Float.valueOf(floatValue));
        n.c().a(a.a(context, str2, str, kVar.G(), jSONObject));
        String a3 = com.bytedance.sdk.openadsdk.core.i.a(n.a());
        if (!TextUtils.isEmpty(a3) && m1097("홵ꔎ邝ﾜ홽").intern().equals(str)) {
            n.g().a(a3, kVar.C(), true);
        }
        if (s.c()) {
            s.c(m1097("홗ꔆ邱ﾉ홳ꔌ邀").intern(), str + m1097("혶").intern() + kVar.G());
        }
    }

    public static void a(Context context, k kVar, String str, String str2, JSONObject jSONObject) {
        if (jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject.toString());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            c(context, kVar, str, str2, jSONObject2);
            return;
        }
        c(context, kVar, str, str2);
    }

    public static void a(Context context, k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        if (map == null || map.size() <= 0) {
            c(context, kVar, str, str2);
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (Exception unused) {
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void a(Context context, k kVar) {
        c(context, kVar, m1097("홿ꔌ邇ﾋ홷ꔎ邘ﾠ홡ꔃ邆ﾑ").intern(), m1097("홿ꔌ邇ﾋ홷ꔎ邘ﾠ홷ꔅ邕ﾖ홸").intern());
    }

    public static void a(Context context, k kVar, String str, String str2, int i2, String str3, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1097("홰ꔃ邝ﾓ홉ꔑ邀ﾞ홢ꔗ邇").intern(), i2);
            jSONObject.put(m1097("홰ꔃ邝ﾓ홉ꔏ邇ﾘ").intern(), str3);
            if (map != null) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void a(Context context, k kVar, String str, String str2, int i2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1097("홳ꔚ邀ﾠ홠ꔃ邘ﾊ홳").intern(), i2);
            JSONObject jSONObject2 = new JSONObject();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void a(@g0 k kVar, List<FilterWord> list) {
        a.a().a(kVar, list);
        if (s.c()) {
            s.c(m1097("홗ꔆ邱ﾉ홳ꔌ邀").intern(), m1097("홢ꔖ邫ﾛ홿ꔑ邘ﾖ홽ꔇ邫ﾖ홵ꔍ邚\uffdf").intern() + kVar.G());
        }
    }

    public static void a(Context context, long j2, k kVar) {
        if (context != null && kVar != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(m1097("홥ꔉ邝ﾏ홉ꔆ邁ﾍ홷ꔖ邝ﾐ홸").intern(), j2);
                jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            c(context, kVar, m1097("홥ꔒ邘ﾞ홥ꔊ邫ﾞ홲").intern(), m1097("홥ꔉ邝ﾏ").intern(), jSONObject);
        }
    }

    public static void a(Context context, k kVar, String str) {
        c(context, kVar, str, m1097("홵ꔎ邝ﾜ홽ꔽ邗ﾓ홹ꔑ邑").intern());
    }

    public static void a(Context context, k kVar, String str, String str2, long j2, int i2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put(m1097("홲ꔗ邆ﾞ홢ꔋ邛ﾑ").intern(), j2);
            jSONObject.put(m1097("홦ꔇ邆ﾜ홳ꔌ邀").intern(), i2);
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put(m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern(), jSONObject2.toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void a(Context context, k kVar, String str, String str2) {
        c(context, kVar, str, str2);
    }

    public static void a(Context context, String str, long j2) {
        c.a(context, str, j2);
    }

    public static void a(String str, String str2, String str3, long j2, long j3, JSONObject jSONObject) {
        String intern = m1097("홷ꔆ邫ﾚ홮ꔖ邆ﾞ홉ꔆ邕ﾋ홷").intern();
        if (jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                String optString = jSONObject.optString(intern, null);
                if (optString != null) {
                    jSONObject2 = new JSONObject(optString);
                }
                jSONObject2.put(m1097("홲ꔇ邂ﾖ홵ꔇ").intern(), i.d(n.a()).toString());
                jSONObject.put(intern, jSONObject2.toString());
                jSONObject.put(m1097("홢ꔃ邓").intern(), str2);
                if (m1097("홵ꔎ邝ﾜ홽").intern().equals(str3)) {
                    String optString2 = jSONObject.optString(m1097("홺ꔍ邓ﾠ홳ꔚ邀ﾍ홷").intern());
                    double currentTimeMillis = System.currentTimeMillis() / 1000;
                    double g2 = af.g(optString2);
                    Double.isNaN(currentTimeMillis);
                    float floatValue = Double.valueOf(currentTimeMillis - g2).floatValue();
                    String intern2 = m1097("홥ꔊ邛ﾈ홉ꔖ邝ﾒ홳").intern();
                    if (floatValue <= CropImageView.DEFAULT_ASPECT_RATIO) {
                        floatValue = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    jSONObject.putOpt(intern2, Float.valueOf(floatValue));
                }
            } catch (JSONException unused) {
            }
        }
        n.c().a(a.a(str, str2, str3, j2, j3, jSONObject));
        if (s.c()) {
            s.c(m1097("홗ꔆ邱ﾉ홳ꔌ邀").intern(), m1097("홥ꔇ邚ﾛ활ꔑ邵ﾛ홓ꔔ邑ﾑ홢").intern());
        }
    }
}
