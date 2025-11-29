package com.umeng.commonsdk.stateless;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.p406a.C15963a;
import com.umeng.commonsdk.proguard.C16030ag;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.commonsdk.proguard.C16057ba;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import com.umeng.commonsdk.statistics.p408b.C16147g;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: com.umeng.commonsdk.stateless.a */
/* loaded from: classes3.dex */
public class C16093a {

    /* renamed from: a */
    public static Context f50027a = null;

    /* renamed from: b */
    public static String f50028b = null;

    /* renamed from: c */
    private static final String f50029c = "UMSLEnvelopeBuild";

    /* renamed from: d */
    private static String f50030d;

    /* renamed from: e */
    private static boolean f50031e;

    /* JADX WARN: Removed duplicated region for block: B:55:0x021e A[Catch: Exception -> 0x0223, Throwable -> 0x0296, all -> 0x02ba, TRY_LEAVE, TryCatch #4 {, blocks: (B:3:0x0001, B:8:0x0026, B:11:0x0032, B:47:0x01f4, B:49:0x01f8, B:51:0x0200, B:53:0x0218, B:55:0x021e, B:56:0x0223, B:58:0x022f, B:59:0x0234, B:61:0x0238, B:63:0x023e, B:64:0x0247, B:71:0x029a, B:9:0x002a, B:13:0x003e, B:15:0x0090, B:16:0x0096, B:17:0x009d, B:19:0x00a7, B:20:0x00ac, B:22:0x00b6, B:23:0x00bb, B:25:0x00c5, B:26:0x00ca, B:28:0x0128, B:29:0x0145, B:31:0x0189, B:32:0x0191, B:34:0x019b, B:35:0x01a3, B:36:0x01aa, B:38:0x01b4, B:39:0x01bb, B:41:0x01d1, B:42:0x01d8, B:46:0x01e2, B:66:0x0259, B:68:0x025f), top: B:87:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized org.json.JSONObject m24162a(android.content.Context r10) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.stateless.C16093a.m24162a(android.content.Context):org.json.JSONObject");
    }

    /* renamed from: a */
    private synchronized JSONObject m24163a(int i, JSONObject jSONObject) {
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
    public synchronized JSONObject m24161a(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        C16102d dVar;
        String str2;
        C16138j.m23900a("walle", "[stateless] build envelope, heade is " + jSONObject.toString());
        C16138j.m23900a("walle", "[stateless] build envelope, body is " + jSONObject2.toString());
        C16138j.m23900a("walle", "[stateless] build envelope, thread is " + Thread.currentThread());
        if (context == null || jSONObject == null || jSONObject2 == null || str == null) {
            C16138j.m23900a("walle", "[stateless] build envelope, context is null or header is null or body is null");
            return m24163a(110, (JSONObject) null);
        }
        Context applicationContext = context.getApplicationContext();
        if (!(jSONObject == null || jSONObject2 == null)) {
            Iterator<String> keys = jSONObject2.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!(next == null || !(next instanceof String) || (str2 = next) == null || jSONObject2.opt(str2) == null)) {
                    try {
                        jSONObject.put(str2, jSONObject2.opt(str2));
                    } catch (Exception unused) {
                    }
                }
            }
        }
        if (jSONObject != null) {
            try {
                C16147g a = C16147g.m23825a(applicationContext);
                if (a != null) {
                    a.m23827a();
                    String encodeToString = Base64.encodeToString(new C16057ba().m24342a(a.m23822b()), 0);
                    if (!TextUtils.isEmpty(encodeToString)) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject("header");
                        jSONObject3.put(C16041ao.f49842V, encodeToString);
                        jSONObject.put("header", jSONObject3);
                    }
                }
            } catch (Exception unused2) {
            }
        }
        if (jSONObject == null || !C16108g.m24060a(jSONObject.toString().getBytes().length, C16101c.f50078c)) {
            C16138j.m23900a("walle", "[stateless] build envelope, json size is " + jSONObject.toString().getBytes().length);
            if (jSONObject != null) {
                dVar = m24160a(applicationContext, jSONObject.toString().getBytes());
                if (dVar == null) {
                    C16138j.m23900a("walle", "[stateless] build envelope, envelope is null !!!!");
                    return m24163a(111, jSONObject);
                }
            } else {
                dVar = null;
            }
            if (dVar == null || !C16108g.m24060a(dVar.m24077b().length, C16101c.f50079d)) {
                if (!C16108g.m24057a(applicationContext, Base64.encodeToString(str.getBytes(), 0), Base64.encodeToString((str + AbstractC17582d.f55805a + System.currentTimeMillis()).getBytes(), 0), dVar.m24077b())) {
                    C16138j.m23900a("walle", "[stateless] build envelope, save fail ----->>>>>");
                    return m24163a(101, jSONObject);
                }
                C16138j.m23900a("walle", "[stateless] build envelope, save ok ----->>>>>");
                C16138j.m23900a("walle", "[stateless] envelope file size is " + jSONObject.toString().getBytes().length);
                new C16103e(applicationContext);
                C16103e.m24068b(273);
                C16138j.m23900a("walle", "[stateless] build envelope end, thread is " + Thread.currentThread());
                return jSONObject;
            }
            C16138j.m23900a("walle", "[stateless] build envelope, envelope overstep!!!! size is " + dVar.m24077b().length);
            return m24163a(114, jSONObject);
        }
        C16138j.m23900a("walle", "[stateless] build envelope, json overstep!!!! size is " + jSONObject.toString().getBytes().length);
        return m24163a(113, jSONObject);
    }

    /* renamed from: a */
    private synchronized C16102d m24160a(Context context, byte[] bArr) {
        C16102d dVar;
        int i = -1;
        String a = C15970a.m24685a(context, "slcodex", (String) null);
        C16138j.m23900a("walle", "[stateless] build envelope, codexStr is " + a);
        try {
            if (!TextUtils.isEmpty(a)) {
                i = Integer.valueOf(a).intValue();
            }
        } catch (NumberFormatException e) {
            C16030ag.m24421a(context, e);
        }
        if (i == 0) {
            C16138j.m23900a("walle", "[stateless] build envelope, codexValue is 0");
            dVar = C16102d.m24080a(context, C15963a.m24746b(context), bArr);
        } else if (i == 1) {
            C16138j.m23900a("walle", "[stateless] build envelope, codexValue is 1");
            dVar = C16102d.m24076b(context, C15963a.m24746b(context), bArr);
        } else if (f50031e) {
            C16138j.m23900a("walle", "[stateless] build envelope, isEncryptEnabled is true");
            dVar = C16102d.m24076b(context, C15963a.m24746b(context), bArr);
        } else {
            C16138j.m23900a("walle", "[stateless] build envelope, isEncryptEnabled is false");
            dVar = C16102d.m24080a(context, C15963a.m24746b(context), bArr);
        }
        return dVar;
    }

    /* renamed from: a */
    public static void m24159a(boolean z) {
        f50031e = z;
    }
}
