package com.kwad.sdk.core.video.kwai.kwai;

import com.kwad.sdk.core.report.s;
import com.kwad.sdk.utils.r;
import com.umeng.umcrash.UMCrash;
import java.util.UUID;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c extends com.kwad.sdk.core.report.c implements com.kwad.sdk.core.b {

    /* renamed from: b  reason: collision with root package name */
    private String f3455b;
    private String c;
    private long d = System.currentTimeMillis();
    private String e = s.b();
    private long f = s.d();

    public c(String str, String str2) {
        this.f3375a = UUID.randomUUID().toString();
        this.f3455b = str;
        this.c = str2;
    }

    @Override // com.kwad.sdk.core.response.kwai.a, com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            this.d = jSONObject.optLong(UMCrash.SP_KEY_TIMESTAMP);
            if (jSONObject.has("actionId")) {
                this.f3375a = jSONObject.optString("actionId");
            }
            if (jSONObject.has("sessionId")) {
                this.e = jSONObject.optString("sessionId");
            }
            this.f = jSONObject.optLong("seq");
            if (jSONObject.has("mediaPlayerAction")) {
                this.f3455b = jSONObject.optString("mediaPlayerAction");
            }
            if (!jSONObject.has("mediaPlayerMsg")) {
                return;
            }
            this.c = jSONObject.optString("mediaPlayerMsg");
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
    }

    @Override // com.kwad.sdk.core.response.kwai.a, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        r.a(jSONObject, "actionId", this.f3375a);
        r.a(jSONObject, UMCrash.SP_KEY_TIMESTAMP, this.d);
        r.a(jSONObject, "sessionId", this.e);
        r.a(jSONObject, "seq", this.f);
        r.a(jSONObject, "mediaPlayerAction", this.f3455b);
        r.a(jSONObject, "mediaPlayerMsg", this.c);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.response.kwai.a
    public final String toString() {
        return "MediaPlayerReportAction{actionId='" + this.f3375a + "', timestamp=" + this.d + ", sessionId='" + this.e + "', seq=" + this.f + ", mediaPlayerAction='" + this.f3455b + "', mediaPlayerMsg='" + this.c + "'}";
    }
}
