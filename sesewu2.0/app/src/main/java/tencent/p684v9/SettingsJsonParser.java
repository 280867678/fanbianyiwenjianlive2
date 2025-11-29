package tencent.p684v9;

import org.json.JSONObject;
import tencent.p467o9.SystemCurrentTimeProvider;
import tencent.p715w9.SettingsData;

/* renamed from: tencent.v9.g */
/* loaded from: classes.dex */
public class SettingsJsonParser {

    /* renamed from: a */
    public final SystemCurrentTimeProvider f22515a;

    public SettingsJsonParser(SystemCurrentTimeProvider o0Var) {
        this.f22515a = o0Var;
    }

    /* renamed from: a */
    public SettingsData m2283a(JSONObject jSONObject) {
        SettingsJsonTransform hVar;
        if (jSONObject.getInt("settings_version") != 3) {
            hVar = new DefaultSettingsJsonTransform();
        } else {
            hVar = new SettingsV3JsonTransform();
        }
        return hVar.mo2282a(this.f22515a, jSONObject);
    }
}
