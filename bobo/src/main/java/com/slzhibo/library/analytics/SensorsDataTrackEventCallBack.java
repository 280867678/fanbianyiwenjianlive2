package com.slzhibo.library.analytics;

import org.json.JSONObject;

public interface SensorsDataTrackEventCallBack {
    boolean onTrackEvent(String str, JSONObject jSONObject);
}
