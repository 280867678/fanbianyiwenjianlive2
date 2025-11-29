package com.alipay.sdk.sys;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.util.n;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    public static final String a = "\"&";
    public static final String b = "&";
    public static final String c = "bizcontext=\"";
    public static final String d = "bizcontext=";
    public static final String e = "\"";
    public static final String f = "appkey";
    public static final String g = "ty";
    public static final String h = "sv";
    public static final String i = "an";
    public static final String j = "setting";
    public static final String k = "av";
    public static final String l = "sdk_start_time";
    public static final String m = "extInfo";
    public static final String n = "ap_link_token";
    public static final String o = "UTF-8";
    public final String p;
    public final long q;
    public final String r;
    public final c s;
    private String t;
    private String u;
    private Context v = null;

    public static final class a {
        private static final HashMap<UUID, a> a = new HashMap();
        private static final HashMap<String, a> b = new HashMap();
        private static final String c = "i_uuid_b_c";

        public static void a(a aVar, Intent intent) {
            if (aVar == null) {
                return;
            }
            if (intent != null) {
                Serializable randomUUID = UUID.randomUUID();
                a.put(randomUUID, aVar);
                intent.putExtra(c, randomUUID);
            }
        }

        public static a a(Intent intent) {
            if (intent == null) {
                return null;
            }
            intent = intent.getSerializableExtra(c);
            if (intent instanceof UUID) {
                return (a) a.remove((UUID) intent);
            }
            return null;
        }

        public static void a(a aVar, String str) {
            if (aVar == null) {
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                b.put(str, aVar);
            }
        }

        public static a a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return (a) b.remove(str);
        }
    }

    public static a a() {
        return null;
    }

    public a(Context context, String str, String str2) {
        String str3 = "";
        this.t = str3;
        this.u = str3;
        boolean isEmpty = TextUtils.isEmpty(str2);
        this.s = new c(context, isEmpty);
        this.p = c(str, this.u);
        this.q = SystemClock.elapsedRealtime();
        this.r = str2;
        String str4 = c.b;
        if (!isEmpty) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append("|");
            stringBuilder.append(this.p);
            com.alipay.sdk.app.statistic.a.b(this, str4, "eptyp", stringBuilder.toString());
        }
        try {
            this.v = context.getApplicationContext();
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.t = str2.versionName;
            this.u = str2.packageName;
        } catch (Throwable e) {
            com.alipay.sdk.util.c.a(e);
        }
        if (!isEmpty) {
            str2 = new StringBuilder();
            str2.append(str3);
            str2.append(SystemClock.elapsedRealtime());
            com.alipay.sdk.app.statistic.a.b(this, str4, c.J, str2.toString());
            com.alipay.sdk.app.statistic.a.a(context, this, str, this.p);
        }
    }

    public Context b() {
        return this.v;
    }

    public String a(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("new_external_info==")) {
            return str;
        }
        if (b(str)) {
            return c(str);
        }
        return d(str);
    }

    private boolean b(String str) {
        return str.contains(a) ^ 1;
    }

    private java.lang.String c(java.lang.String r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = "&";
        r1 = "bizcontext=";
        r2 = r6.a(r7, r0, r1);	 Catch:{ all -> 0x0050 }
        r3 = android.text.TextUtils.isEmpty(r2);	 Catch:{ all -> 0x0050 }
        r4 = "";
        if (r3 == 0) goto L_0x0027;
    L_0x0010:
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0050 }
        r2.<init>();	 Catch:{ all -> 0x0050 }
        r2.append(r7);	 Catch:{ all -> 0x0050 }
        r2.append(r0);	 Catch:{ all -> 0x0050 }
        r0 = r6.b(r1, r4);	 Catch:{ all -> 0x0050 }
        r2.append(r0);	 Catch:{ all -> 0x0050 }
        r7 = r2.toString();	 Catch:{ all -> 0x0050 }
        goto L_0x0050;	 Catch:{ all -> 0x0050 }
    L_0x0027:
        r0 = r7.indexOf(r2);	 Catch:{ all -> 0x0050 }
        r3 = 0;	 Catch:{ all -> 0x0050 }
        r3 = r7.substring(r3, r0);	 Catch:{ all -> 0x0050 }
        r5 = r2.length();	 Catch:{ all -> 0x0050 }
        r0 = r0 + r5;	 Catch:{ all -> 0x0050 }
        r0 = r7.substring(r0);	 Catch:{ all -> 0x0050 }
        r5 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0050 }
        r5.<init>();	 Catch:{ all -> 0x0050 }
        r5.append(r3);	 Catch:{ all -> 0x0050 }
        r3 = 1;	 Catch:{ all -> 0x0050 }
        r1 = r6.a(r2, r1, r4, r3);	 Catch:{ all -> 0x0050 }
        r5.append(r1);	 Catch:{ all -> 0x0050 }
        r5.append(r0);	 Catch:{ all -> 0x0050 }
        r7 = r5.toString();	 Catch:{ all -> 0x0050 }
    L_0x0050:
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.sys.a.c(java.lang.String):java.lang.String");
    }

    private java.lang.String d(java.lang.String r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = "bizcontext=\"";
        r1 = "\"&";	 Catch:{ all -> 0x0066 }
        r1 = r7.a(r8, r1, r0);	 Catch:{ all -> 0x0066 }
        r2 = android.text.TextUtils.isEmpty(r1);	 Catch:{ all -> 0x0066 }
        r3 = "\"";
        if (r2 == 0) goto L_0x0029;
    L_0x0010:
        r1 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0066 }
        r1.<init>();	 Catch:{ all -> 0x0066 }
        r1.append(r8);	 Catch:{ all -> 0x0066 }
        r2 = "&";	 Catch:{ all -> 0x0066 }
        r1.append(r2);	 Catch:{ all -> 0x0066 }
        r0 = r7.b(r0, r3);	 Catch:{ all -> 0x0066 }
        r1.append(r0);	 Catch:{ all -> 0x0066 }
        r8 = r1.toString();	 Catch:{ all -> 0x0066 }
        goto L_0x0066;	 Catch:{ all -> 0x0066 }
    L_0x0029:
        r2 = r1.endsWith(r3);	 Catch:{ all -> 0x0066 }
        if (r2 != 0) goto L_0x003e;	 Catch:{ all -> 0x0066 }
    L_0x002f:
        r2 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0066 }
        r2.<init>();	 Catch:{ all -> 0x0066 }
        r2.append(r1);	 Catch:{ all -> 0x0066 }
        r2.append(r3);	 Catch:{ all -> 0x0066 }
        r1 = r2.toString();	 Catch:{ all -> 0x0066 }
    L_0x003e:
        r2 = r8.indexOf(r1);	 Catch:{ all -> 0x0066 }
        r4 = 0;	 Catch:{ all -> 0x0066 }
        r5 = r8.substring(r4, r2);	 Catch:{ all -> 0x0066 }
        r6 = r1.length();	 Catch:{ all -> 0x0066 }
        r2 = r2 + r6;	 Catch:{ all -> 0x0066 }
        r2 = r8.substring(r2);	 Catch:{ all -> 0x0066 }
        r6 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0066 }
        r6.<init>();	 Catch:{ all -> 0x0066 }
        r6.append(r5);	 Catch:{ all -> 0x0066 }
        r0 = r7.a(r1, r0, r3, r4);	 Catch:{ all -> 0x0066 }
        r6.append(r0);	 Catch:{ all -> 0x0066 }
        r6.append(r2);	 Catch:{ all -> 0x0066 }
        r8 = r6.toString();	 Catch:{ all -> 0x0066 }
    L_0x0066:
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.sys.a.d(java.lang.String):java.lang.String");
    }

    private String a(String str, String str2, String str3) {
        String str4 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str = str.split(str2);
        str2 = null;
        while (str2 < str.length) {
            if (!TextUtils.isEmpty(str[str2]) && str[str2].startsWith(str3)) {
                str4 = str[str2];
                break;
            }
            str2++;
        }
        return str4;
    }

    private String b(String str, String str2) throws JSONException, UnsupportedEncodingException {
        String str3 = "";
        str3 = a(str3, str3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(str3);
        stringBuilder.append(str2);
        return stringBuilder.toString();
    }

    public String a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(f, com.alipay.sdk.cons.a.f);
            jSONObject.put(g, "and_lite");
            jSONObject.put(h, "h.a.3.7.4");
            if (!(this.u.contains(j) && n.b(this.v))) {
                jSONObject.put(i, this.u);
            }
            jSONObject.put(k, this.t);
            jSONObject.put(l, System.currentTimeMillis());
            jSONObject.put(m, c());
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put(str, str2);
            }
            return jSONObject.toString();
        } catch (Throwable th) {
            com.alipay.sdk.util.c.a(th);
            return "";
        }
    }

    private String a(String str, String str2, String str3, boolean z) throws JSONException, UnsupportedEncodingException {
        str = str.substring(str2.length());
        int i = 0;
        str = str.substring(0, str.length() - str3.length());
        String str4 = "\"";
        if (str.length() >= true && str.startsWith(str4) && str.endsWith(str4)) {
            z = new JSONObject(str.substring(1, str.length() - 1));
            i = 1;
        } else {
            z = new JSONObject(str);
        }
        str = f;
        if (!z.has(str)) {
            z.put(str, com.alipay.sdk.cons.a.f);
        }
        str = g;
        if (!z.has(str)) {
            z.put(str, "and_lite");
        }
        str = h;
        if (!z.has(str)) {
            z.put(str, "h.a.3.7.4");
        }
        str = i;
        if (!(z.has(str) || (this.u.contains(j) && n.b(this.v)))) {
            z.put(str, this.u);
        }
        str = k;
        if (!z.has(str)) {
            z.put(str, this.t);
        }
        str = l;
        if (!z.has(str)) {
            z.put(str, System.currentTimeMillis());
        }
        str = m;
        if (!z.has(str)) {
            z.put(str, c());
        }
        str = z.toString();
        if (i != 0) {
            z = new StringBuilder();
            z.append(str4);
            z.append(str);
            z.append(str4);
            str = z.toString();
        }
        z = new StringBuilder();
        z.append(str2);
        z.append(str);
        z.append(str3);
        return z.toString();
    }

    private org.json.JSONObject c() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = new org.json.JSONObject;
        r0.<init>();
        r1 = "ap_link_token";	 Catch:{ all -> 0x000c }
        r2 = r3.p;	 Catch:{ all -> 0x000c }
        r0.put(r1, r2);	 Catch:{ all -> 0x000c }
    L_0x000c:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.sys.a.c():org.json.JSONObject");
    }

    private static java.lang.String c(java.lang.String r7, java.lang.String r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = java.util.Locale.getDefault();	 Catch:{ all -> 0x004e }
        r1 = "%s%s%d%s";	 Catch:{ all -> 0x004e }
        r2 = 4;	 Catch:{ all -> 0x004e }
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x004e }
        r3 = "";
        if (r7 != 0) goto L_0x000e;
    L_0x000d:
        r7 = r3;
    L_0x000e:
        r4 = 0;
        r2[r4] = r7;	 Catch:{ all -> 0x004e }
        if (r8 != 0) goto L_0x0014;	 Catch:{ all -> 0x004e }
    L_0x0013:
        r8 = r3;	 Catch:{ all -> 0x004e }
    L_0x0014:
        r7 = 1;	 Catch:{ all -> 0x004e }
        r2[r7] = r8;	 Catch:{ all -> 0x004e }
        r5 = java.lang.System.currentTimeMillis();	 Catch:{ all -> 0x004e }
        r8 = java.lang.Long.valueOf(r5);	 Catch:{ all -> 0x004e }
        r3 = 2;	 Catch:{ all -> 0x004e }
        r2[r3] = r8;	 Catch:{ all -> 0x004e }
        r8 = java.util.UUID.randomUUID();	 Catch:{ all -> 0x004e }
        r8 = r8.toString();	 Catch:{ all -> 0x004e }
        r5 = 3;	 Catch:{ all -> 0x004e }
        r2[r5] = r8;	 Catch:{ all -> 0x004e }
        r8 = java.lang.String.format(r0, r1, r2);	 Catch:{ all -> 0x004e }
        r8 = com.alipay.sdk.util.n.f(r8);	 Catch:{ all -> 0x004e }
        r0 = "EP%s%s_%s";	 Catch:{ all -> 0x004e }
        r1 = new java.lang.Object[r5];	 Catch:{ all -> 0x004e }
        r2 = "1";	 Catch:{ all -> 0x004e }
        r1[r4] = r2;	 Catch:{ all -> 0x004e }
        r1[r7] = r8;	 Catch:{ all -> 0x004e }
        r7 = java.lang.System.currentTimeMillis();	 Catch:{ all -> 0x004e }
        r7 = java.lang.Long.valueOf(r7);	 Catch:{ all -> 0x004e }
        r1[r3] = r7;	 Catch:{ all -> 0x004e }
        r7 = java.lang.String.format(r0, r1);	 Catch:{ all -> 0x004e }
        goto L_0x0050;
    L_0x004e:
        r7 = "-";
    L_0x0050:
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.sys.a.c(java.lang.String, java.lang.String):java.lang.String");
    }

    public static HashMap<String, String> a(a aVar) {
        HashMap<String, String> hashMap = new HashMap();
        if (aVar != null) {
            hashMap.put("sdk_ver", "15.7.4");
            hashMap.put("app_name", aVar.u);
            hashMap.put("token", aVar.p);
            hashMap.put("call_type", aVar.r);
            hashMap.put("ts_api_invoke", String.valueOf(aVar.q));
        }
        return hashMap;
    }
}
