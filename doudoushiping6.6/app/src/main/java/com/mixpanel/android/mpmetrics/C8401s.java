package com.mixpanel.android.mpmetrics;

import com.mixpanel.android.util.C8435f;
import java.security.SecureRandom;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.mixpanel.android.mpmetrics.s */
/* loaded from: classes3.dex */
public class C8401s {

    /* renamed from: a */
    private long f27144a;

    /* renamed from: b */
    private long f27145b;

    /* renamed from: c */
    private long f27146c;

    /* renamed from: d */
    private String f27147d;

    /* renamed from: e */
    private SecureRandom f27148e = new SecureRandom();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8401s() {
        m42499a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m42499a() {
        this.f27144a = 0L;
        this.f27145b = 0L;
        this.f27147d = Long.toHexString(new SecureRandom().nextLong());
        this.f27146c = System.currentTimeMillis() / 1000;
    }

    /* renamed from: b */
    public JSONObject m42497b() {
        return m42498a(true);
    }

    /* renamed from: c */
    public JSONObject m42496c() {
        return m42498a(false);
    }

    /* renamed from: a */
    private JSONObject m42498a(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("$mp_event_id", Long.toHexString(this.f27148e.nextLong()));
            jSONObject.put("$mp_session_id", this.f27147d);
            jSONObject.put("$mp_session_seq_id", z ? this.f27144a : this.f27145b);
            jSONObject.put("$mp_session_start_sec", this.f27146c);
            if (z) {
                this.f27144a++;
            } else {
                this.f27145b++;
            }
        } catch (JSONException e) {
            C8435f.m42384e(C8357d.f26951a, "Cannot create session metadata JSON object", e);
        }
        return jSONObject;
    }
}
