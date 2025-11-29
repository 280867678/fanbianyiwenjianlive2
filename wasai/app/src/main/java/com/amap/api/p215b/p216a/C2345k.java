package com.amap.api.p215b.p216a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.open.SocialConstants;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AuthConfigManager.java */
/* renamed from: com.amap.api.b.a.k */
/* loaded from: classes.dex */
public class C2345k {

    /* renamed from: a */
    public static int f11308a = -1;

    /* renamed from: b */
    public static String f11309b = "";

    /* compiled from: AuthConfigManager.java */
    /* renamed from: com.amap.api.b.a.k$a */
    /* loaded from: classes.dex */
    public static class C2346a {
        @Deprecated

        /* renamed from: A */
        public C2349c f11310A;

        /* renamed from: B */
        public C2349c f11311B;

        /* renamed from: C */
        public C2348b f11312C;

        /* renamed from: D */
        public C2348b f11313D;

        /* renamed from: E */
        public C2348b f11314E;

        /* renamed from: F */
        public C2348b f11315F;

        /* renamed from: G */
        public C2352f f11316G;

        /* renamed from: a */
        public String f11317a;

        /* renamed from: b */
        public int f11318b = -1;
        @Deprecated

        /* renamed from: c */
        public JSONObject f11319c;
        @Deprecated

        /* renamed from: d */
        public JSONObject f11320d;
        @Deprecated

        /* renamed from: e */
        public JSONObject f11321e;
        @Deprecated

        /* renamed from: f */
        public JSONObject f11322f;
        @Deprecated

        /* renamed from: g */
        public JSONObject f11323g;
        @Deprecated

        /* renamed from: h */
        public JSONObject f11324h;
        @Deprecated

        /* renamed from: i */
        public JSONObject f11325i;
        @Deprecated

        /* renamed from: j */
        public JSONObject f11326j;
        @Deprecated

        /* renamed from: k */
        public JSONObject f11327k;
        @Deprecated

        /* renamed from: l */
        public JSONObject f11328l;
        @Deprecated

        /* renamed from: m */
        public JSONObject f11329m;
        @Deprecated

        /* renamed from: n */
        public JSONObject f11330n;
        @Deprecated

        /* renamed from: o */
        public JSONObject f11331o;
        @Deprecated

        /* renamed from: p */
        public JSONObject f11332p;
        @Deprecated

        /* renamed from: q */
        public JSONObject f11333q;
        @Deprecated

        /* renamed from: r */
        public JSONObject f11334r;
        @Deprecated

        /* renamed from: s */
        public JSONObject f11335s;
        @Deprecated

        /* renamed from: t */
        public JSONObject f11336t;
        @Deprecated

        /* renamed from: u */
        public JSONObject f11337u;
        @Deprecated

        /* renamed from: v */
        public JSONObject f11338v;

        /* renamed from: w */
        public JSONObject f11339w;

        /* renamed from: x */
        public C2347a f11340x;

        /* renamed from: y */
        public C2350d f11341y;

        /* renamed from: z */
        public C2351e f11342z;

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.amap.api.b.a.k$a$a */
        /* loaded from: classes.dex */
        public static class C2347a {

            /* renamed from: a */
            public boolean f11343a;

            /* renamed from: b */
            public boolean f11344b;

            /* renamed from: c */
            public JSONObject f11345c;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.amap.api.b.a.k$a$b */
        /* loaded from: classes.dex */
        public static class C2348b {

            /* renamed from: a */
            public boolean f11346a;

            /* renamed from: b */
            public String f11347b;

            /* renamed from: c */
            public String f11348c;

            /* renamed from: d */
            public String f11349d;

            /* renamed from: e */
            public boolean f11350e;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.amap.api.b.a.k$a$c */
        /* loaded from: classes.dex */
        public static class C2349c {

            /* renamed from: a */
            public String f11351a;

            /* renamed from: b */
            public String f11352b;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.amap.api.b.a.k$a$d */
        /* loaded from: classes.dex */
        public static class C2350d {

            /* renamed from: a */
            public String f11353a;

            /* renamed from: b */
            public String f11354b;

            /* renamed from: c */
            public String f11355c;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.amap.api.b.a.k$a$e */
        /* loaded from: classes.dex */
        public static class C2351e {

            /* renamed from: a */
            public boolean f11356a;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.amap.api.b.a.k$a$f */
        /* loaded from: classes.dex */
        public static class C2352f {

            /* renamed from: a */
            public boolean f11357a;

            /* renamed from: b */
            public boolean f11358b;

            /* renamed from: c */
            public boolean f11359c;

            /* renamed from: d */
            public String f11360d;

            /* renamed from: e */
            public String f11361e;

            /* renamed from: f */
            public String f11362f;
        }
    }

    /* renamed from: a */
    public static boolean m13222a(String str, boolean z) {
        try {
            if (TextUtils.isEmpty(str)) {
                return z;
            }
            String[] split = URLDecoder.decode(str).split("/");
            return split[split.length - 1].charAt(4) % 2 == 1;
        } catch (Throwable unused) {
            return z;
        }
    }

    /* renamed from: a */
    public static C2346a m13226a(Context context, C2366r rVar, String str, Map<String, String> map) {
        return m13225a(context, rVar, str, map, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.amap.api.p215b.p216a.C2345k.C2346a m13225a(android.content.Context r9, com.amap.api.p215b.p216a.C2366r r10, java.lang.String r11, java.util.Map<java.lang.String, java.lang.String> r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p215b.p216a.C2345k.m13225a(android.content.Context, com.amap.api.b.a.r, java.lang.String, java.util.Map, boolean):com.amap.api.b.a.k$a");
    }

    /* renamed from: a */
    private static void m13224a(Context context, JSONObject jSONObject) {
        try {
            C2360o.m13147a().m13145a(context, m13222a(jSONObject.getJSONObject("15K").optString("isTargetAble"), false));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m13216a(JSONObject jSONObject, String str) throws JSONException {
        return (jSONObject != null && jSONObject.has(str) && !jSONObject.getString(str).equals("[]")) ? jSONObject.optString(str) : "";
    }

    /* renamed from: a */
    private static void m13221a(JSONObject jSONObject, C2346a.C2348b bVar) {
        if (bVar != null) {
            try {
                String a = m13216a(jSONObject, "m");
                String a2 = m13216a(jSONObject, "u");
                String a3 = m13216a(jSONObject, "v");
                String a4 = m13216a(jSONObject, "able");
                String a5 = m13216a(jSONObject, "on");
                bVar.f11348c = a;
                bVar.f11347b = a2;
                bVar.f11349d = a3;
                bVar.f11346a = m13222a(a4, false);
                bVar.f11350e = m13222a(a5, true);
            } catch (Throwable th) {
                C2222ab.m13687a(th, "at", "pe");
            }
        }
    }

    /* renamed from: a */
    private static void m13217a(JSONObject jSONObject, C2346a.C2352f fVar) {
        if (fVar != null) {
            try {
                String a = m13216a(jSONObject, "md5");
                String a2 = m13216a(jSONObject, "md5info");
                String a3 = m13216a(jSONObject, SocialConstants.PARAM_URL);
                String a4 = m13216a(jSONObject, "able");
                String a5 = m13216a(jSONObject, "on");
                String a6 = m13216a(jSONObject, "mobileable");
                fVar.f11361e = a;
                fVar.f11362f = a2;
                fVar.f11360d = a3;
                fVar.f11357a = m13222a(a4, false);
                fVar.f11358b = m13222a(a5, false);
                fVar.f11359c = m13222a(a6, false);
            } catch (Throwable th) {
                C2222ab.m13687a(th, "at", "pes");
            }
        }
    }

    /* renamed from: a */
    private static void m13220a(JSONObject jSONObject, C2346a.C2349c cVar) {
        if (jSONObject != null) {
            try {
                String a = m13216a(jSONObject, "md5");
                String a2 = m13216a(jSONObject, SocialConstants.PARAM_URL);
                cVar.f11352b = a;
                cVar.f11351a = a2;
            } catch (Throwable th) {
                C2222ab.m13687a(th, "at", "psc");
            }
        }
    }

    /* renamed from: a */
    private static void m13219a(JSONObject jSONObject, C2346a.C2350d dVar) {
        if (jSONObject != null) {
            try {
                String a = m13216a(jSONObject, "md5");
                String a2 = m13216a(jSONObject, SocialConstants.PARAM_URL);
                String a3 = m13216a(jSONObject, "sdkversion");
                if (!TextUtils.isEmpty(a) && !TextUtils.isEmpty(a2) && !TextUtils.isEmpty(a3)) {
                    dVar.f11353a = a2;
                    dVar.f11354b = a;
                    dVar.f11355c = a3;
                }
            } catch (Throwable th) {
                C2222ab.m13687a(th, "at", "psu");
            }
        }
    }

    /* renamed from: a */
    private static void m13218a(JSONObject jSONObject, C2346a.C2351e eVar) {
        if (eVar != null && jSONObject != null) {
            eVar.f11356a = m13222a(jSONObject.optString("able"), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthConfigManager.java */
    /* renamed from: com.amap.api.b.a.k$b */
    /* loaded from: classes.dex */
    public static class C2353b extends AbstractC2280bi {

        /* renamed from: c */
        private String f11363c;

        /* renamed from: d */
        private Map<String, String> f11364d;

        /* renamed from: e */
        private boolean f11365e;

        @Override // com.amap.api.p215b.p216a.AbstractC2280bi
        /* renamed from: c */
        public byte[] mo13214c() {
            return null;
        }

        @Override // com.amap.api.p215b.p216a.AbstractC2290bm
        /* renamed from: e */
        public Map<String, String> mo13212e() {
            return null;
        }

        @Override // com.amap.api.p215b.p216a.AbstractC2280bi
        /* renamed from: g */
        protected String mo13210g() {
            return "3.0";
        }

        C2353b(Context context, C2366r rVar, String str, Map<String, String> map) {
            super(context, rVar);
            this.f11363c = str;
            this.f11364d = map;
            this.f11365e = Build.VERSION.SDK_INT != 19;
        }

        /* renamed from: a */
        public boolean m13215a() {
            return this.f11365e;
        }

        @Override // com.amap.api.p215b.p216a.AbstractC2290bm
        /* renamed from: d_ */
        public String mo13213d_() {
            return this.f11365e ? "https://restapi.amap.com/v3/iasdkauth" : "http://restapi.amap.com/v3/iasdkauth";
        }

        @Override // com.amap.api.p215b.p216a.AbstractC2280bi
        /* renamed from: f */
        public byte[] mo13211f() {
            return C2369s.m13085a(C2369s.m13083a(m13209r()));
        }

        /* renamed from: r */
        private Map<String, String> m13209r() {
            String v = C2357m.m13165v(this.f11141a);
            if (TextUtils.isEmpty(v)) {
                v = C2357m.m13178i(this.f11141a);
            }
            if (!TextUtils.isEmpty(v)) {
                v = C2364p.m13130b(new StringBuilder(v).reverse().toString());
            }
            HashMap hashMap = new HashMap();
            hashMap.put("authkey", this.f11363c);
            hashMap.put("plattype", "android");
            hashMap.put("product", this.f11142b.m13116a());
            hashMap.put("version", this.f11142b.m13112b());
            hashMap.put("output", "json");
            hashMap.put("androidversion", Build.VERSION.SDK_INT + "");
            hashMap.put("deviceId", v);
            hashMap.put("manufacture", Build.MANUFACTURER);
            Map<String, String> map = this.f11364d;
            if (map != null && !map.isEmpty()) {
                hashMap.putAll(this.f11364d);
            }
            hashMap.put("abitype", C2369s.m13091a(this.f11141a));
            hashMap.put("ext", this.f11142b.m13109d());
            return hashMap;
        }
    }

    /* renamed from: a */
    private static void m13223a(C2346a aVar, JSONObject jSONObject) {
        try {
            if (C2369s.m13082a(jSONObject, "11B")) {
                aVar.f11324h = jSONObject.getJSONObject("11B");
            }
            if (C2369s.m13082a(jSONObject, "11C")) {
                aVar.f11327k = jSONObject.getJSONObject("11C");
            }
            if (C2369s.m13082a(jSONObject, "11I")) {
                aVar.f11328l = jSONObject.getJSONObject("11I");
            }
            if (C2369s.m13082a(jSONObject, "11H")) {
                aVar.f11329m = jSONObject.getJSONObject("11H");
            }
            if (C2369s.m13082a(jSONObject, "11E")) {
                aVar.f11330n = jSONObject.getJSONObject("11E");
            }
            if (C2369s.m13082a(jSONObject, "11F")) {
                aVar.f11331o = jSONObject.getJSONObject("11F");
            }
            if (C2369s.m13082a(jSONObject, "13A")) {
                aVar.f11333q = jSONObject.getJSONObject("13A");
            }
            if (C2369s.m13082a(jSONObject, "13J")) {
                aVar.f11325i = jSONObject.getJSONObject("13J");
            }
            if (C2369s.m13082a(jSONObject, "11G")) {
                aVar.f11332p = jSONObject.getJSONObject("11G");
            }
            if (C2369s.m13082a(jSONObject, "006")) {
                aVar.f11334r = jSONObject.getJSONObject("006");
            }
            if (C2369s.m13082a(jSONObject, "010")) {
                aVar.f11335s = jSONObject.getJSONObject("010");
            }
            if (C2369s.m13082a(jSONObject, "11Z")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("11Z");
                C2346a.C2348b bVar = new C2346a.C2348b();
                m13221a(jSONObject2, bVar);
                aVar.f11312C = bVar;
            }
            if (C2369s.m13082a(jSONObject, "135")) {
                aVar.f11326j = jSONObject.getJSONObject("135");
            }
            if (C2369s.m13082a(jSONObject, "13S")) {
                aVar.f11323g = jSONObject.getJSONObject("13S");
            }
            if (C2369s.m13082a(jSONObject, "121")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("121");
                C2346a.C2348b bVar2 = new C2346a.C2348b();
                m13221a(jSONObject3, bVar2);
                aVar.f11313D = bVar2;
            }
            if (C2369s.m13082a(jSONObject, "122")) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("122");
                C2346a.C2348b bVar3 = new C2346a.C2348b();
                m13221a(jSONObject4, bVar3);
                aVar.f11314E = bVar3;
            }
            if (C2369s.m13082a(jSONObject, "123")) {
                JSONObject jSONObject5 = jSONObject.getJSONObject("123");
                C2346a.C2348b bVar4 = new C2346a.C2348b();
                m13221a(jSONObject5, bVar4);
                aVar.f11315F = bVar4;
            }
            if (C2369s.m13082a(jSONObject, "011")) {
                aVar.f11319c = jSONObject.getJSONObject("011");
            }
            if (C2369s.m13082a(jSONObject, "012")) {
                aVar.f11320d = jSONObject.getJSONObject("012");
            }
            if (C2369s.m13082a(jSONObject, "013")) {
                aVar.f11321e = jSONObject.getJSONObject("013");
            }
            if (C2369s.m13082a(jSONObject, "014")) {
                aVar.f11322f = jSONObject.getJSONObject("014");
            }
            if (C2369s.m13082a(jSONObject, "145")) {
                aVar.f11336t = jSONObject.getJSONObject("145");
            }
            if (C2369s.m13082a(jSONObject, "14B")) {
                aVar.f11337u = jSONObject.getJSONObject("14B");
            }
            if (C2369s.m13082a(jSONObject, "14D")) {
                aVar.f11338v = jSONObject.getJSONObject("14D");
            }
        } catch (Throwable th) {
            C2226ae.m13664c(th, "at", "pe");
        }
    }
}
