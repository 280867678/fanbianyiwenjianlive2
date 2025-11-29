package com.crashlytics.android.answers;

import android.annotation.TargetApi;
import android.os.Build;
import io.fabric.sdk.android.services.p462b.AbstractC17581c;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.crashlytics.android.answers.ao */
/* loaded from: classes2.dex */
class C4139ao implements AbstractC17581c<SessionEvent> {

    /* renamed from: a */
    static final String f12082a = "appBundleId";

    /* renamed from: b */
    static final String f12083b = "executionId";

    /* renamed from: c */
    static final String f12084c = "installationId";

    /* renamed from: d */
    static final String f12085d = "limitAdTrackingEnabled";

    /* renamed from: e */
    static final String f12086e = "betaDeviceToken";

    /* renamed from: f */
    static final String f12087f = "buildId";

    /* renamed from: g */
    static final String f12088g = "osVersion";

    /* renamed from: h */
    static final String f12089h = "deviceModel";

    /* renamed from: i */
    static final String f12090i = "appVersionCode";

    /* renamed from: j */
    static final String f12091j = "appVersionName";

    /* renamed from: k */
    static final String f12092k = "timestamp";

    /* renamed from: l */
    static final String f12093l = "type";

    /* renamed from: m */
    static final String f12094m = "details";

    /* renamed from: n */
    static final String f12095n = "customType";

    /* renamed from: o */
    static final String f12096o = "customAttributes";

    /* renamed from: p */
    static final String f12097p = "predefinedType";

    /* renamed from: q */
    static final String f12098q = "predefinedAttributes";

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public byte[] mo17981a(SessionEvent sessionEvent) throws IOException {
        return m56830b(sessionEvent).toString().getBytes("UTF-8");
    }

    @TargetApi(9)
    /* renamed from: b */
    public JSONObject m56830b(SessionEvent sessionEvent) throws IOException {
        try {
            JSONObject jSONObject = new JSONObject();
            C4138an anVar = sessionEvent.f12007e;
            jSONObject.put(f12082a, anVar.f12071a);
            jSONObject.put(f12083b, anVar.f12072b);
            jSONObject.put(f12084c, anVar.f12073c);
            jSONObject.put(f12085d, anVar.f12074d);
            jSONObject.put(f12086e, anVar.f12075e);
            jSONObject.put(f12087f, anVar.f12076f);
            jSONObject.put("osVersion", anVar.f12077g);
            jSONObject.put(f12089h, anVar.f12078h);
            jSONObject.put(f12090i, anVar.f12079i);
            jSONObject.put(f12091j, anVar.f12080j);
            jSONObject.put("timestamp", sessionEvent.f12008f);
            jSONObject.put("type", sessionEvent.f12009g.toString());
            if (sessionEvent.f12010h != null) {
                jSONObject.put(f12094m, new JSONObject(sessionEvent.f12010h));
            }
            jSONObject.put(f12095n, sessionEvent.f12011i);
            if (sessionEvent.f12012j != null) {
                jSONObject.put(f12096o, new JSONObject(sessionEvent.f12012j));
            }
            jSONObject.put(f12097p, sessionEvent.f12013k);
            if (sessionEvent.f12014l != null) {
                jSONObject.put(f12098q, new JSONObject(sessionEvent.f12014l));
            }
            return jSONObject;
        } catch (JSONException e) {
            if (Build.VERSION.SDK_INT >= 9) {
                throw new IOException(e.getMessage(), e);
            }
            throw new IOException(e.getMessage());
        }
    }
}
