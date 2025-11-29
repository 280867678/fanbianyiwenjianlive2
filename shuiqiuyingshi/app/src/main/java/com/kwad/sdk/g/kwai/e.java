package com.kwad.sdk.g.kwai;

import android.hardware.SensorEvent;
import com.kwad.sdk.utils.r;
import com.umeng.umcrash.UMCrash;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class e extends com.kwad.sdk.core.response.kwai.a implements com.kwad.sdk.core.b {

    /* renamed from: a  reason: collision with root package name */
    public int f3628a = -1;

    /* renamed from: b  reason: collision with root package name */
    public List<Float> f3629b = new ArrayList();
    public long c = 0;

    public static e a(SensorEvent sensorEvent, long j) {
        if (sensorEvent == null) {
            return null;
        }
        e eVar = new e();
        eVar.f3628a = sensorEvent.sensor.getType();
        eVar.c = j / 1000;
        for (float f : sensorEvent.values) {
            eVar.f3629b.add(Float.valueOf(f));
        }
        return eVar;
    }

    private void a(e eVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        eVar.f3628a = jSONObject.optInt("sensorType");
        eVar.c = jSONObject.optLong(UMCrash.SP_KEY_TIMESTAMP);
        super.afterToJson(jSONObject);
    }

    private static JSONObject b(e eVar, JSONObject jSONObject) {
        r.a(jSONObject, "sensorType", eVar.f3628a);
        r.a(jSONObject, UMCrash.SP_KEY_TIMESTAMP, eVar.c);
        return jSONObject;
    }

    @Override // com.kwad.sdk.core.response.kwai.a
    public final void afterToJson(JSONObject jSONObject) {
        super.afterToJson(jSONObject);
        r.a(jSONObject, "values", this.f3629b);
    }

    @Override // com.kwad.sdk.core.response.kwai.a, com.kwad.sdk.core.b
    public final void parseJson(JSONObject jSONObject) {
        a(this, jSONObject);
        afterParseJson(jSONObject);
    }

    @Override // com.kwad.sdk.core.response.kwai.a, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        JSONObject b2 = b(this, new JSONObject());
        afterToJson(b2);
        return b2;
    }
}
