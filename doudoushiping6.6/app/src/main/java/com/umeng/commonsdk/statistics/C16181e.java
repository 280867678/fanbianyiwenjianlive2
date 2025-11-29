package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.framework.C15973d;
import com.umeng.commonsdk.p406a.C15963a;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.commonsdk.proguard.C16057ba;
import com.umeng.commonsdk.statistics.p407a.C16112a;
import com.umeng.commonsdk.statistics.p407a.C16113b;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import com.umeng.commonsdk.statistics.p408b.C16140a;
import com.umeng.commonsdk.statistics.p408b.C16147g;
import com.umeng.commonsdk.statistics.p409c.C16165a;
import com.umeng.commonsdk.statistics.p409c.C16166b;
import com.umeng.commonsdk.statistics.p410d.C16180c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.statistics.e */
/* loaded from: classes3.dex */
public class C16181e {

    /* renamed from: a */
    public static String f50358a = null;

    /* renamed from: b */
    private static final String f50359b = "EnvelopeManager";

    /* renamed from: c */
    private static C16166b f50360c;

    /* renamed from: d */
    private static C16180c f50361d;

    /* renamed from: e */
    private static String f50362e;

    /* renamed from: g */
    private static boolean f50363g;

    /* renamed from: f */
    private int f50364f = 0;

    /* renamed from: a */
    public static long m23740a(Context context) {
        long j = C16112a.f50128b - C16112a.f50127a;
        JSONObject b = m23734b(context);
        if (!(b == null || b.toString() == null || b.toString().getBytes() == null)) {
            long length = b.toString().getBytes().length;
            if (C16138j.f50188a) {
                Log.i(f50359b, "headerLen size is " + length);
            }
            j -= length;
        }
        if (C16138j.f50188a) {
            Log.i(f50359b, "free size is " + j);
        }
        return j;
    }

    /* renamed from: a */
    private JSONObject m23741a(int i, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("exception", i);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("exception", i);
        } catch (Exception unused2) {
        }
        return jSONObject2;
    }

    /* renamed from: a */
    public JSONObject m23738a(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        String str;
        String str2;
        C16140a aVar;
        String str3;
        if (!(!C16138j.f50188a || jSONObject == null || jSONObject2 == null)) {
            Log.i(f50359b, "headerJSONObject size is " + jSONObject.toString().getBytes().length);
            Log.i(f50359b, "bodyJSONObject size is " + jSONObject2.toString().getBytes().length);
        }
        if (context == null || jSONObject2 == null) {
            return m23741a(110, (JSONObject) null);
        }
        try {
            JSONObject b = m23734b(context);
            if (!(b == null || jSONObject == null)) {
                b = m23736a(b, jSONObject);
            }
            if (!(b == null || jSONObject2 == null)) {
                Iterator<String> keys = jSONObject2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!(next == null || !(next instanceof String) || (str3 = next) == null || jSONObject2.opt(str3) == null)) {
                        try {
                            b.put(str3, jSONObject2.opt(str3));
                        } catch (Exception unused) {
                        }
                    }
                }
            }
            if (b != null) {
                StringBuilder sb = new StringBuilder();
                if (b.length() > 0) {
                    if (b.has("push")) {
                        String optString = b.optJSONObject("header").optString(C16041ao.f49866as);
                        if (!TextUtils.isEmpty("p") && !TextUtils.isEmpty(optString)) {
                            sb.append("p");
                            sb.append("==");
                            sb.append(optString);
                            sb.append("&=");
                        }
                    }
                    if (b.has("share")) {
                        String optString2 = b.optJSONObject("header").optString("s_sdk_v");
                        if (!TextUtils.isEmpty(C16041ao.f49863ap) && !TextUtils.isEmpty(optString2)) {
                            sb.append(C16041ao.f49863ap);
                            sb.append("==");
                            sb.append(optString2);
                            sb.append("&=");
                        }
                    }
                    if (b.has("analytics")) {
                        String str4 = b.has(C16041ao.f49855ah) ? C16041ao.f49861an : "a";
                        String optString3 = b.optJSONObject("header").optString(C16041ao.f49865ar);
                        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(optString3)) {
                            sb.append(str4);
                            sb.append("==");
                            sb.append(optString3);
                            sb.append("&=");
                        }
                    }
                    if (b.has(C16041ao.f49855ah)) {
                        String optString4 = b.optJSONObject("header").optString(C16041ao.f49865ar);
                        if (b.has("analytics")) {
                            if (!sb.toString().contains(C16041ao.f49861an) && !TextUtils.isEmpty(C16041ao.f49861an) && !TextUtils.isEmpty(optString4)) {
                                sb.append(C16041ao.f49861an);
                                sb.append("==");
                                sb.append(optString4);
                                sb.append("&=");
                            }
                        } else if (!TextUtils.isEmpty("d") && !TextUtils.isEmpty(optString4)) {
                            sb.append("d");
                            sb.append("==");
                            sb.append(optString4);
                            sb.append("&=");
                        }
                    }
                    if (b.has(C16041ao.f49858ak)) {
                        String optString5 = b.optJSONObject("header").optString(C16041ao.f49868au);
                        if (!TextUtils.isEmpty("i") && !TextUtils.isEmpty(optString5)) {
                            sb.append("i");
                            sb.append("==");
                            sb.append(optString5);
                            sb.append("&=");
                        }
                    }
                }
                str2 = sb.toString();
                if (TextUtils.isEmpty(str2)) {
                    return m23741a(101, b);
                }
                if (str2.endsWith("&=")) {
                    str2 = str2.substring(0, str2.length() - 2);
                }
            } else {
                str2 = null;
            }
            if (b != null) {
                try {
                    C16147g a = C16147g.m23825a(context);
                    if (a != null) {
                        a.m23827a();
                        String encodeToString = Base64.encodeToString(new C16057ba().m24342a(a.m23822b()), 0);
                        if (!TextUtils.isEmpty(encodeToString)) {
                            JSONObject jSONObject5 = b.getJSONObject("header");
                            jSONObject5.put(C16041ao.f49842V, encodeToString);
                            b.put("header", jSONObject5);
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            if (f50360c == null) {
                f50360c = C16166b.m23794a(context);
                f50361d = C16180c.m23746a(context, f50360c);
            }
            if (f50361d != null && f50361d.m23747a()) {
                long d = f50361d.m23743d();
                long e = f50361d.m23742e();
                if (b != null) {
                    try {
                        JSONObject jSONObject6 = new JSONObject();
                        JSONObject jSONObject7 = new JSONObject();
                        jSONObject7.put(C16041ao.f49873az, e / 1000);
                        jSONObject7.put(C16041ao.f49872ay, d);
                        jSONObject6.put(C16041ao.f49871ax, jSONObject7);
                        JSONObject jSONObject8 = b.getJSONObject("header");
                        jSONObject8.put(C16041ao.f49870aw, jSONObject6);
                        b.put("header", jSONObject8);
                    } catch (Exception unused3) {
                    }
                }
            }
            if (b == null || !C16112a.m24046a(b.toString().getBytes().length, C16112a.f50128b)) {
                if (b != null) {
                    aVar = m23737a(context, b.toString().getBytes());
                    if (aVar == null) {
                        return m23741a(111, b);
                    }
                } else {
                    aVar = null;
                }
                if (aVar != null && C16112a.m24046a(aVar.m23862c().length, C16112a.f50129c)) {
                    return m23741a(114, b);
                }
                int a2 = m23739a(context, aVar, str2, b != null ? b.optJSONObject("header").optString("app_version") : null);
                if (a2 != 0) {
                    return m23741a(a2, b);
                }
                if (C16138j.f50188a) {
                    Log.i(f50359b, "constructHeader size is " + b.toString().getBytes().length);
                }
                return b;
            }
            SharedPreferences a3 = C16165a.m23797a(context);
            if (a3 != null) {
                a3.edit().putInt("serial", a3.getInt("serial", 1) + 1).commit();
            }
            return m23741a(113, b);
        } catch (Throwable th) {
            C16030ag.m24421a(context, th);
            if (jSONObject != null) {
                try {
                    jSONObject3 = new JSONObject();
                    try {
                        try {
                            jSONObject3.put("header", jSONObject);
                        } catch (JSONException unused4) {
                        }
                        jSONObject4 = jSONObject2;
                    } catch (Exception e2) {
                        e = e2;
                        C16030ag.m24421a(context, e);
                        return m23741a(110, jSONObject3);
                    }
                } catch (Exception e3) {
                    e = e3;
                    jSONObject3 = null;
                    C16030ag.m24421a(context, e);
                    return m23741a(110, jSONObject3);
                }
            } else {
                jSONObject4 = jSONObject2;
                jSONObject3 = null;
            }
            if (jSONObject4 != null) {
                if (jSONObject3 == null) {
                    jSONObject3 = new JSONObject();
                }
                if (jSONObject4 != null) {
                    Iterator<String> keys2 = jSONObject2.keys();
                    while (keys2.hasNext()) {
                        String next2 = keys2.next();
                        if (!(next2 == null || !(next2 instanceof String) || (str = next2) == null || jSONObject4.opt(str) == null)) {
                            try {
                                jSONObject3.put(str, jSONObject4.opt(str));
                            } catch (Exception unused5) {
                            }
                        }
                    }
                }
            }
            return m23741a(110, jSONObject3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0224 A[Catch: Exception -> 0x022a, Throwable -> 0x0298, TRY_LEAVE, TryCatch #3 {Exception -> 0x022a, blocks: (B:50:0x01fa, B:52:0x01fe, B:54:0x0206, B:56:0x021e, B:58:0x0224), top: B:95:0x01fa, outer: #9 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static org.json.JSONObject m23734b(android.content.Context r14) {
        /*
            Method dump skipped, instructions count: 669
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.C16181e.m23734b(android.content.Context):org.json.JSONObject");
    }

    /* renamed from: a */
    private JSONObject m23736a(JSONObject jSONObject, JSONObject jSONObject2) {
        String str;
        if (!(jSONObject == null || jSONObject2 == null || jSONObject.opt("header") == null || !(jSONObject.opt("header") instanceof JSONObject))) {
            JSONObject jSONObject3 = (JSONObject) jSONObject.opt("header");
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!(next == null || !(next instanceof String) || (str = next) == null || jSONObject2.opt(str) == null)) {
                    try {
                        jSONObject3.put(str, jSONObject2.opt(str));
                        if (str.equals("vertical_type") && (jSONObject2.opt(str) instanceof Integer)) {
                            this.f50364f = ((Integer) jSONObject2.opt(str)).intValue();
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return jSONObject;
    }

    /* renamed from: a */
    private C16140a m23737a(Context context, byte[] bArr) {
        String a = C15970a.m24685a(context, "codex", (String) null);
        int i = -1;
        try {
            if (!TextUtils.isEmpty(a)) {
                i = Integer.valueOf(a).intValue();
            }
        } catch (NumberFormatException e) {
            C16030ag.m24421a(context, e);
        }
        if (i == 0) {
            return C16140a.m23869a(context, C15963a.m24746b(context), bArr);
        }
        if (i == 1) {
            return C16140a.m23863b(context, C15963a.m24746b(context), bArr);
        }
        if (f50363g) {
            return C16140a.m23863b(context, C15963a.m24746b(context), bArr);
        }
        return C16140a.m23869a(context, C15963a.m24746b(context), bArr);
    }

    /* renamed from: a */
    private int m23739a(Context context, C16140a aVar, String str, String str2) {
        if (context == null || aVar == null || TextUtils.isEmpty(str)) {
            return 101;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = C16113b.m24009e(context);
        }
        return C15973d.m24671a(context, str + "&&" + str2 + AbstractC17582d.f55805a + System.currentTimeMillis() + "_envelope.log", aVar.m23862c());
    }

    /* renamed from: a */
    public static void m23735a(boolean z) {
        f50363g = z;
    }
}
