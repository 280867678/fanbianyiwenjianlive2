package com.amap.api.p213a.p214a;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.open.SocialConstants;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.ga */
/* loaded from: classes.dex */
public class AuthConfigManager {

    /* renamed from: a */
    public static int f9813a = -1;

    /* renamed from: b */
    public static String f9814b = "";

    /* compiled from: AuthConfigManager.java */
    /* renamed from: com.amap.api.a.a.ga$a */
    /* loaded from: classes.dex */
    public static class C2089a {
        @Deprecated

        /* renamed from: A */
        public C2092c f9815A;

        /* renamed from: B */
        public C2092c f9816B;

        /* renamed from: C */
        public C2091b f9817C;

        /* renamed from: D */
        public C2091b f9818D;

        /* renamed from: E */
        public C2091b f9819E;

        /* renamed from: F */
        public C2091b f9820F;

        /* renamed from: G */
        public C2095f f9821G;

        /* renamed from: a */
        public String f9822a;

        /* renamed from: b */
        public int f9823b = -1;
        @Deprecated

        /* renamed from: c */
        public JSONObject f9824c;
        @Deprecated

        /* renamed from: d */
        public JSONObject f9825d;
        @Deprecated

        /* renamed from: e */
        public JSONObject f9826e;
        @Deprecated

        /* renamed from: f */
        public JSONObject f9827f;
        @Deprecated

        /* renamed from: g */
        public JSONObject f9828g;
        @Deprecated

        /* renamed from: h */
        public JSONObject f9829h;
        @Deprecated

        /* renamed from: i */
        public JSONObject f9830i;
        @Deprecated

        /* renamed from: j */
        public JSONObject f9831j;
        @Deprecated

        /* renamed from: k */
        public JSONObject f9832k;
        @Deprecated

        /* renamed from: l */
        public JSONObject f9833l;
        @Deprecated

        /* renamed from: m */
        public JSONObject f9834m;
        @Deprecated

        /* renamed from: n */
        public JSONObject f9835n;
        @Deprecated

        /* renamed from: o */
        public JSONObject f9836o;
        @Deprecated

        /* renamed from: p */
        public JSONObject f9837p;
        @Deprecated

        /* renamed from: q */
        public JSONObject f9838q;
        @Deprecated

        /* renamed from: r */
        public JSONObject f9839r;
        @Deprecated

        /* renamed from: s */
        public JSONObject f9840s;
        @Deprecated

        /* renamed from: t */
        public JSONObject f9841t;
        @Deprecated

        /* renamed from: u */
        public JSONObject f9842u;
        @Deprecated

        /* renamed from: v */
        public JSONObject f9843v;

        /* renamed from: w */
        public JSONObject f9844w;

        /* renamed from: x */
        public C2090a f9845x;

        /* renamed from: y */
        public C2093d f9846y;

        /* renamed from: z */
        public C2094e f9847z;

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.amap.api.a.a.ga$a$a */
        /* loaded from: classes.dex */
        public static class C2090a {

            /* renamed from: a */
            public boolean f9848a;

            /* renamed from: b */
            public boolean f9849b;

            /* renamed from: c */
            public JSONObject f9850c;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.amap.api.a.a.ga$a$b */
        /* loaded from: classes.dex */
        public static class C2091b {

            /* renamed from: a */
            public boolean f9851a;

            /* renamed from: b */
            public String f9852b;

            /* renamed from: c */
            public String f9853c;

            /* renamed from: d */
            public String f9854d;

            /* renamed from: e */
            public boolean f9855e;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.amap.api.a.a.ga$a$c */
        /* loaded from: classes.dex */
        public static class C2092c {

            /* renamed from: a */
            public String f9856a;

            /* renamed from: b */
            public String f9857b;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.amap.api.a.a.ga$a$d */
        /* loaded from: classes.dex */
        public static class C2093d {

            /* renamed from: a */
            public String f9858a;

            /* renamed from: b */
            public String f9859b;

            /* renamed from: c */
            public String f9860c;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.amap.api.a.a.ga$a$e */
        /* loaded from: classes.dex */
        public static class C2094e {

            /* renamed from: a */
            public boolean f9861a;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.amap.api.a.a.ga$a$f */
        /* loaded from: classes.dex */
        public static class C2095f {

            /* renamed from: a */
            public boolean f9862a;

            /* renamed from: b */
            public boolean f9863b;

            /* renamed from: c */
            public boolean f9864c;

            /* renamed from: d */
            public String f9865d;

            /* renamed from: e */
            public String f9866e;

            /* renamed from: f */
            public String f9867f;
        }
    }

    /* renamed from: a */
    public static void m15043a(Context context, String str) {
        AppInfo.m15060a(context, str);
    }

    /* renamed from: a */
    public static boolean m15040a(String str, boolean z) {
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
    public static C2089a m15045a(Context context, SDKInfo glVar, String str, Map<String, String> map) {
        return m15044a(context, glVar, str, map, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.amap.api.p213a.p214a.AuthConfigManager.C2089a m15044a(android.content.Context r9, com.amap.api.p213a.p214a.SDKInfo r10, java.lang.String r11, java.util.Map<java.lang.String, java.lang.String> r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.AuthConfigManager.m15044a(android.content.Context, com.amap.api.a.a.gl, java.lang.String, java.util.Map, boolean):com.amap.api.a.a.ga$a");
    }

    /* renamed from: a */
    private static void m15042a(Context context, JSONObject jSONObject) {
        try {
            HttpsDecisionUtil.m14963a().m14961a(context, m15040a(jSONObject.getJSONObject("15K").optString("isTargetAble"), false));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m15034a(JSONObject jSONObject, String str) throws JSONException {
        return (jSONObject != null && jSONObject.has(str) && !jSONObject.getString(str).equals("[]")) ? jSONObject.optString(str) : "";
    }

    /* renamed from: a */
    private static void m15039a(JSONObject jSONObject, C2089a.C2091b bVar) {
        if (bVar != null) {
            try {
                String a = m15034a(jSONObject, "m");
                String a2 = m15034a(jSONObject, "u");
                String a3 = m15034a(jSONObject, "v");
                String a4 = m15034a(jSONObject, "able");
                String a5 = m15034a(jSONObject, "on");
                bVar.f9853c = a;
                bVar.f9852b = a2;
                bVar.f9854d = a3;
                bVar.f9851a = m15040a(a4, false);
                bVar.f9855e = m15040a(a5, true);
            } catch (Throwable th) {
                BasicLogHandler.m14831a(th, "at", "pe");
            }
        }
    }

    /* renamed from: a */
    private static void m15035a(JSONObject jSONObject, C2089a.C2095f fVar) {
        if (fVar != null) {
            try {
                String a = m15034a(jSONObject, "md5");
                String a2 = m15034a(jSONObject, "md5info");
                String a3 = m15034a(jSONObject, SocialConstants.PARAM_URL);
                String a4 = m15034a(jSONObject, "able");
                String a5 = m15034a(jSONObject, "on");
                String a6 = m15034a(jSONObject, "mobileable");
                fVar.f9866e = a;
                fVar.f9867f = a2;
                fVar.f9865d = a3;
                fVar.f9862a = m15040a(a4, false);
                fVar.f9863b = m15040a(a5, false);
                fVar.f9864c = m15040a(a6, false);
            } catch (Throwable th) {
                BasicLogHandler.m14831a(th, "at", "pes");
            }
        }
    }

    /* renamed from: a */
    private static void m15038a(JSONObject jSONObject, C2089a.C2092c cVar) {
        if (jSONObject != null) {
            try {
                String a = m15034a(jSONObject, "md5");
                String a2 = m15034a(jSONObject, SocialConstants.PARAM_URL);
                cVar.f9857b = a;
                cVar.f9856a = a2;
            } catch (Throwable th) {
                BasicLogHandler.m14831a(th, "at", "psc");
            }
        }
    }

    /* renamed from: a */
    private static void m15037a(JSONObject jSONObject, C2089a.C2093d dVar) {
        if (jSONObject != null) {
            try {
                String a = m15034a(jSONObject, "md5");
                String a2 = m15034a(jSONObject, SocialConstants.PARAM_URL);
                String a3 = m15034a(jSONObject, "sdkversion");
                if (!TextUtils.isEmpty(a) && !TextUtils.isEmpty(a2) && !TextUtils.isEmpty(a3)) {
                    dVar.f9858a = a2;
                    dVar.f9859b = a;
                    dVar.f9860c = a3;
                }
            } catch (Throwable th) {
                BasicLogHandler.m14831a(th, "at", "psu");
            }
        }
    }

    /* renamed from: a */
    private static void m15036a(JSONObject jSONObject, C2089a.C2094e eVar) {
        if (eVar != null && jSONObject != null) {
            eVar.f9861a = m15040a(jSONObject.optString("able"), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AuthConfigManager.java */
    /* renamed from: com.amap.api.a.a.ga$b */
    /* loaded from: classes.dex */
    public static class C2096b extends BinaryRequest {

        /* renamed from: f */
        private String f9868f;

        /* renamed from: g */
        private Map<String, String> f9869g;

        /* renamed from: h */
        private boolean f9870h;

        @Override // com.amap.api.p213a.p214a.BinaryRequest
        /* renamed from: d */
        public byte[] mo14146d() {
            return null;
        }

        @Override // com.amap.api.p213a.p214a.BinaryRequest
        /* renamed from: f */
        protected String mo14421f() {
            return "3.0";
        }

        @Override // com.amap.api.p213a.p214a.AbstractC2158ja
        public Map<String, String> getRequestHead() {
            return null;
        }

        C2096b(Context context, SDKInfo glVar, String str, Map<String, String> map) {
            super(context, glVar);
            this.f9868f = str;
            this.f9869g = map;
            this.f9870h = Build.VERSION.SDK_INT != 19;
        }

        /* renamed from: a */
        public boolean m15033a() {
            return this.f9870h;
        }

        @Override // com.amap.api.p213a.p214a.AbstractC2158ja
        public String getURL() {
            return this.f9870h ? "https://restapi.amap.com/v3/iasdkauth" : "http://restapi.amap.com/v3/iasdkauth";
        }

        @Override // com.amap.api.p213a.p214a.BinaryRequest
        /* renamed from: e */
        public byte[] mo14145e() {
            return C2109gm.m14882a(C2109gm.m14874b(m15032k()));
        }

        /* renamed from: k */
        private Map<String, String> m15032k() {
            String v = DeviceInfo.m14981v(this.f10286d);
            if (TextUtils.isEmpty(v)) {
                v = DeviceInfo.m14994i(this.f10286d);
            }
            if (!TextUtils.isEmpty(v)) {
                v = MD5.m14931b(new StringBuilder(v).reverse().toString());
            }
            HashMap hashMap = new HashMap();
            hashMap.put("authkey", this.f9868f);
            hashMap.put("plattype", "android");
            hashMap.put("product", this.f10287e.m14913a());
            hashMap.put("version", this.f10287e.m14909b());
            hashMap.put("output", "json");
            hashMap.put("androidversion", Build.VERSION.SDK_INT + "");
            hashMap.put("deviceId", v);
            hashMap.put("manufacture", Build.MANUFACTURER);
            Map<String, String> map = this.f9869g;
            if (map != null && !map.isEmpty()) {
                hashMap.putAll(this.f9869g);
            }
            hashMap.put("abitype", C2109gm.m14888a(this.f10286d));
            hashMap.put("ext", this.f10287e.m14905e());
            return hashMap;
        }
    }

    /* renamed from: a */
    private static void m15041a(C2089a aVar, JSONObject jSONObject) {
        try {
            if (C2109gm.m14879a(jSONObject, "11B")) {
                aVar.f9829h = jSONObject.getJSONObject("11B");
            }
            if (C2109gm.m14879a(jSONObject, "11C")) {
                aVar.f9832k = jSONObject.getJSONObject("11C");
            }
            if (C2109gm.m14879a(jSONObject, "11I")) {
                aVar.f9833l = jSONObject.getJSONObject("11I");
            }
            if (C2109gm.m14879a(jSONObject, "11H")) {
                aVar.f9834m = jSONObject.getJSONObject("11H");
            }
            if (C2109gm.m14879a(jSONObject, "11E")) {
                aVar.f9835n = jSONObject.getJSONObject("11E");
            }
            if (C2109gm.m14879a(jSONObject, "11F")) {
                aVar.f9836o = jSONObject.getJSONObject("11F");
            }
            if (C2109gm.m14879a(jSONObject, "13A")) {
                aVar.f9838q = jSONObject.getJSONObject("13A");
            }
            if (C2109gm.m14879a(jSONObject, "13J")) {
                aVar.f9830i = jSONObject.getJSONObject("13J");
            }
            if (C2109gm.m14879a(jSONObject, "11G")) {
                aVar.f9837p = jSONObject.getJSONObject("11G");
            }
            if (C2109gm.m14879a(jSONObject, "006")) {
                aVar.f9839r = jSONObject.getJSONObject("006");
            }
            if (C2109gm.m14879a(jSONObject, "010")) {
                aVar.f9840s = jSONObject.getJSONObject("010");
            }
            if (C2109gm.m14879a(jSONObject, "11Z")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("11Z");
                C2089a.C2091b bVar = new C2089a.C2091b();
                m15039a(jSONObject2, bVar);
                aVar.f9817C = bVar;
            }
            if (C2109gm.m14879a(jSONObject, "135")) {
                aVar.f9831j = jSONObject.getJSONObject("135");
            }
            if (C2109gm.m14879a(jSONObject, "13S")) {
                aVar.f9828g = jSONObject.getJSONObject("13S");
            }
            if (C2109gm.m14879a(jSONObject, "121")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("121");
                C2089a.C2091b bVar2 = new C2089a.C2091b();
                m15039a(jSONObject3, bVar2);
                aVar.f9818D = bVar2;
            }
            if (C2109gm.m14879a(jSONObject, "122")) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("122");
                C2089a.C2091b bVar3 = new C2089a.C2091b();
                m15039a(jSONObject4, bVar3);
                aVar.f9819E = bVar3;
            }
            if (C2109gm.m14879a(jSONObject, "123")) {
                JSONObject jSONObject5 = jSONObject.getJSONObject("123");
                C2089a.C2091b bVar4 = new C2089a.C2091b();
                m15039a(jSONObject5, bVar4);
                aVar.f9820F = bVar4;
            }
            if (C2109gm.m14879a(jSONObject, "011")) {
                aVar.f9824c = jSONObject.getJSONObject("011");
            }
            if (C2109gm.m14879a(jSONObject, "012")) {
                aVar.f9825d = jSONObject.getJSONObject("012");
            }
            if (C2109gm.m14879a(jSONObject, "013")) {
                aVar.f9826e = jSONObject.getJSONObject("013");
            }
            if (C2109gm.m14879a(jSONObject, "014")) {
                aVar.f9827f = jSONObject.getJSONObject("014");
            }
            if (C2109gm.m14879a(jSONObject, "145")) {
                aVar.f9841t = jSONObject.getJSONObject("145");
            }
            if (C2109gm.m14879a(jSONObject, "14B")) {
                aVar.f9842u = jSONObject.getJSONObject("14B");
            }
            if (C2109gm.m14879a(jSONObject, "14D")) {
                aVar.f9843v = jSONObject.getJSONObject("14D");
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "at", "pe");
        }
    }
}
