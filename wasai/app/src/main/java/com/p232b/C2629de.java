package com.p232b;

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
/* renamed from: com.b.de */
/* loaded from: classes.dex */
public final class C2629de {

    /* renamed from: a */
    public static int f13116a = -1;

    /* renamed from: b */
    public static String f13117b = "";

    /* compiled from: AuthConfigManager.java */
    /* renamed from: com.b.de$a */
    /* loaded from: classes.dex */
    public static class C2630a {
        @Deprecated

        /* renamed from: A */
        public C2633c f13118A;

        /* renamed from: B */
        public C2633c f13119B;

        /* renamed from: C */
        public C2632b f13120C;

        /* renamed from: D */
        public C2632b f13121D;

        /* renamed from: E */
        public C2632b f13122E;

        /* renamed from: F */
        public C2632b f13123F;

        /* renamed from: G */
        public C2635e f13124G;

        /* renamed from: a */
        public String f13125a;

        /* renamed from: b */
        public int f13126b = -1;
        @Deprecated

        /* renamed from: c */
        public JSONObject f13127c;
        @Deprecated

        /* renamed from: d */
        public JSONObject f13128d;
        @Deprecated

        /* renamed from: e */
        public JSONObject f13129e;
        @Deprecated

        /* renamed from: f */
        public JSONObject f13130f;
        @Deprecated

        /* renamed from: g */
        public JSONObject f13131g;
        @Deprecated

        /* renamed from: h */
        public JSONObject f13132h;
        @Deprecated

        /* renamed from: i */
        public JSONObject f13133i;
        @Deprecated

        /* renamed from: j */
        public JSONObject f13134j;
        @Deprecated

        /* renamed from: k */
        public JSONObject f13135k;
        @Deprecated

        /* renamed from: l */
        public JSONObject f13136l;
        @Deprecated

        /* renamed from: m */
        public JSONObject f13137m;
        @Deprecated

        /* renamed from: n */
        public JSONObject f13138n;
        @Deprecated

        /* renamed from: o */
        public JSONObject f13139o;
        @Deprecated

        /* renamed from: p */
        public JSONObject f13140p;
        @Deprecated

        /* renamed from: q */
        public JSONObject f13141q;
        @Deprecated

        /* renamed from: r */
        public JSONObject f13142r;
        @Deprecated

        /* renamed from: s */
        public JSONObject f13143s;
        @Deprecated

        /* renamed from: t */
        public JSONObject f13144t;
        @Deprecated

        /* renamed from: u */
        public JSONObject f13145u;
        @Deprecated

        /* renamed from: v */
        public JSONObject f13146v;

        /* renamed from: w */
        public JSONObject f13147w;

        /* renamed from: x */
        public C2631a f13148x;

        /* renamed from: y */
        public C2634d f13149y;

        /* renamed from: z */
        public C2636f f13150z;

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.b.de$a$a */
        /* loaded from: classes.dex */
        public static class C2631a {

            /* renamed from: a */
            public boolean f13151a;

            /* renamed from: b */
            public boolean f13152b;

            /* renamed from: c */
            public JSONObject f13153c;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.b.de$a$b */
        /* loaded from: classes.dex */
        public static class C2632b {

            /* renamed from: a */
            public boolean f13154a;

            /* renamed from: b */
            public String f13155b;

            /* renamed from: c */
            public String f13156c;

            /* renamed from: d */
            public String f13157d;

            /* renamed from: e */
            public boolean f13158e;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.b.de$a$c */
        /* loaded from: classes.dex */
        public static class C2633c {

            /* renamed from: a */
            public String f13159a;

            /* renamed from: b */
            public String f13160b;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.b.de$a$d */
        /* loaded from: classes.dex */
        public static class C2634d {

            /* renamed from: a */
            public String f13161a;

            /* renamed from: b */
            public String f13162b;

            /* renamed from: c */
            public String f13163c;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.b.de$a$e */
        /* loaded from: classes.dex */
        public static class C2635e {

            /* renamed from: a */
            public boolean f13164a;

            /* renamed from: b */
            public boolean f13165b;

            /* renamed from: c */
            public boolean f13166c;

            /* renamed from: d */
            public String f13167d;

            /* renamed from: e */
            public String f13168e;

            /* renamed from: f */
            public String f13169f;
        }

        /* compiled from: AuthConfigManager.java */
        /* renamed from: com.b.de$a$f */
        /* loaded from: classes.dex */
        public static class C2636f {

            /* renamed from: a */
            public boolean f13170a;
        }
    }

    /* compiled from: AuthConfigManager.java */
    /* renamed from: com.b.de$b */
    /* loaded from: classes.dex */
    static class C2637b extends AbstractC2541ap {

        /* renamed from: f */
        private String f13171f;

        /* renamed from: g */
        private Map<String, String> f13172g = null;

        /* renamed from: h */
        private boolean f13173h;

        C2637b(Context context, C2651dn dnVar, String str) {
            super(context, dnVar);
            this.f13171f = str;
            this.f13173h = Build.VERSION.SDK_INT != 19;
        }

        @Override // com.p232b.AbstractC2547as
        /* renamed from: a */
        public final Map<String, String> mo11581a() {
            return null;
        }

        @Override // com.p232b.AbstractC2547as
        /* renamed from: c */
        public final String mo11579c() {
            return this.f13173h ? "https://restapi.amap.com/v3/iasdkauth" : "http://restapi.amap.com/v3/iasdkauth";
        }

        @Override // com.p232b.AbstractC2541ap
        /* renamed from: g */
        protected final String mo11842g() {
            return "3.0";
        }

        @Override // com.p232b.AbstractC2541ap
        /* renamed from: h */
        public final byte[] mo11841h() {
            return null;
        }

        @Override // com.p232b.AbstractC2541ap
        /* renamed from: i */
        public final byte[] mo11840i() {
            String v = C2641dh.m11799v(this.f12492a);
            if (TextUtils.isEmpty(v)) {
                v = C2641dh.m11812i(this.f12492a);
            }
            if (!TextUtils.isEmpty(v)) {
                v = C2647dk.m11768b(new StringBuilder(v).reverse().toString());
            }
            HashMap hashMap = new HashMap();
            hashMap.put("authkey", this.f13171f);
            hashMap.put("plattype", "android");
            hashMap.put("product", this.f12493b.m11754a());
            hashMap.put("version", this.f12493b.m11750b());
            hashMap.put("output", "json");
            StringBuilder sb = new StringBuilder();
            sb.append(Build.VERSION.SDK_INT);
            hashMap.put("androidversion", sb.toString());
            hashMap.put("deviceId", v);
            hashMap.put("manufacture", Build.MANUFACTURER);
            Map<String, String> map = this.f13172g;
            if (map != null && !map.isEmpty()) {
                hashMap.putAll(this.f13172g);
            }
            Context context = this.f12492a;
            hashMap.put("abitype", C2653do.m11733a());
            hashMap.put("ext", this.f12493b.m11747d());
            return C2653do.m11724a(C2653do.m11722a(hashMap));
        }

        /* renamed from: m */
        public final boolean m11839m() {
            return this.f13173h;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.p232b.C2629de.C2630a m11849a(android.content.Context r10, com.p232b.C2651dn r11, java.lang.String r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 806
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2629de.m11849a(android.content.Context, com.b.dn, java.lang.String, boolean):com.b.de$a");
    }

    /* renamed from: a */
    private static String m11843a(JSONObject jSONObject, String str) throws JSONException {
        return (jSONObject != null && jSONObject.has(str) && !jSONObject.getString(str).equals("[]")) ? jSONObject.optString(str) : "";
    }

    /* renamed from: a */
    public static void m11848a(Context context, String str) {
        C2627dd.m11859a(context, str);
    }

    /* renamed from: a */
    private static void m11847a(C2630a aVar, JSONObject jSONObject) {
        try {
            if (C2653do.m11721a(jSONObject, "11B")) {
                aVar.f13132h = jSONObject.getJSONObject("11B");
            }
            if (C2653do.m11721a(jSONObject, "11C")) {
                aVar.f13135k = jSONObject.getJSONObject("11C");
            }
            if (C2653do.m11721a(jSONObject, "11I")) {
                aVar.f13136l = jSONObject.getJSONObject("11I");
            }
            if (C2653do.m11721a(jSONObject, "11H")) {
                aVar.f13137m = jSONObject.getJSONObject("11H");
            }
            if (C2653do.m11721a(jSONObject, "11E")) {
                aVar.f13138n = jSONObject.getJSONObject("11E");
            }
            if (C2653do.m11721a(jSONObject, "11F")) {
                aVar.f13139o = jSONObject.getJSONObject("11F");
            }
            if (C2653do.m11721a(jSONObject, "13A")) {
                aVar.f13141q = jSONObject.getJSONObject("13A");
            }
            if (C2653do.m11721a(jSONObject, "13J")) {
                aVar.f13133i = jSONObject.getJSONObject("13J");
            }
            if (C2653do.m11721a(jSONObject, "11G")) {
                aVar.f13140p = jSONObject.getJSONObject("11G");
            }
            if (C2653do.m11721a(jSONObject, "006")) {
                aVar.f13142r = jSONObject.getJSONObject("006");
            }
            if (C2653do.m11721a(jSONObject, "010")) {
                aVar.f13143s = jSONObject.getJSONObject("010");
            }
            if (C2653do.m11721a(jSONObject, "11Z")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("11Z");
                C2630a.C2632b bVar = new C2630a.C2632b();
                m11845a(jSONObject2, bVar);
                aVar.f13120C = bVar;
            }
            if (C2653do.m11721a(jSONObject, "135")) {
                aVar.f13134j = jSONObject.getJSONObject("135");
            }
            if (C2653do.m11721a(jSONObject, "13S")) {
                aVar.f13131g = jSONObject.getJSONObject("13S");
            }
            if (C2653do.m11721a(jSONObject, "121")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("121");
                C2630a.C2632b bVar2 = new C2630a.C2632b();
                m11845a(jSONObject3, bVar2);
                aVar.f13121D = bVar2;
            }
            if (C2653do.m11721a(jSONObject, "122")) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("122");
                C2630a.C2632b bVar3 = new C2630a.C2632b();
                m11845a(jSONObject4, bVar3);
                aVar.f13122E = bVar3;
            }
            if (C2653do.m11721a(jSONObject, "123")) {
                JSONObject jSONObject5 = jSONObject.getJSONObject("123");
                C2630a.C2632b bVar4 = new C2630a.C2632b();
                m11845a(jSONObject5, bVar4);
                aVar.f13123F = bVar4;
            }
            if (C2653do.m11721a(jSONObject, "011")) {
                aVar.f13127c = jSONObject.getJSONObject("011");
            }
            if (C2653do.m11721a(jSONObject, "012")) {
                aVar.f13128d = jSONObject.getJSONObject("012");
            }
            if (C2653do.m11721a(jSONObject, "013")) {
                aVar.f13129e = jSONObject.getJSONObject("013");
            }
            if (C2653do.m11721a(jSONObject, "014")) {
                aVar.f13130f = jSONObject.getJSONObject("014");
            }
            if (C2653do.m11721a(jSONObject, "145")) {
                aVar.f13144t = jSONObject.getJSONObject("145");
            }
            if (C2653do.m11721a(jSONObject, "14B")) {
                aVar.f13145u = jSONObject.getJSONObject("14B");
            }
            if (C2653do.m11721a(jSONObject, "14D")) {
                aVar.f13146v = jSONObject.getJSONObject("14D");
            }
        } catch (Throwable th) {
            C2664k.m11672b(th, "at", "pe");
        }
    }

    /* renamed from: a */
    private static void m11845a(JSONObject jSONObject, C2630a.C2632b bVar) {
        if (bVar != null) {
            try {
                String a = m11843a(jSONObject, "m");
                String a2 = m11843a(jSONObject, "u");
                String a3 = m11843a(jSONObject, "v");
                String a4 = m11843a(jSONObject, "able");
                String a5 = m11843a(jSONObject, "on");
                bVar.f13156c = a;
                bVar.f13155b = a2;
                bVar.f13157d = a3;
                bVar.f13154a = m11846a(a4, false);
                bVar.f13158e = m11846a(a5, true);
            } catch (Throwable th) {
                C2660h.m11693a(th, "at", "pe");
            }
        }
    }

    /* renamed from: a */
    private static void m11844a(JSONObject jSONObject, C2630a.C2633c cVar) {
        if (jSONObject != null) {
            try {
                String a = m11843a(jSONObject, "md5");
                String a2 = m11843a(jSONObject, SocialConstants.PARAM_URL);
                cVar.f13160b = a;
                cVar.f13159a = a2;
            } catch (Throwable th) {
                C2660h.m11693a(th, "at", "psc");
            }
        }
    }

    /* renamed from: a */
    public static boolean m11846a(String str, boolean z) {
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
}
