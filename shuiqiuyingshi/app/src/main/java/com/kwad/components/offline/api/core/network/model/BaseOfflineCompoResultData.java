package com.kwad.components.offline.api.core.network.model;

import com.kwad.sdk.core.network.BaseResultData;
import com.kwad.sdk.core.network.EmptyResultData;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class BaseOfflineCompoResultData implements Serializable {
    private static final int CODE_RESULT_OK = 1;
    private static final long serialVersionUID = 7464537023322307192L;
    public String cookie;
    public String errorMsg;
    public String extra;
    public boolean hasAd;
    public long llsid;
    private BaseResultData mBaseResultData = new EmptyResultData();
    public int result;

    public boolean hasData() {
        return this.hasAd;
    }

    public boolean isDataEmpty() {
        return false;
    }

    public boolean isResultOk() {
        return this.result == 1;
    }

    public void parseJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (this.mBaseResultData == null) {
            this.mBaseResultData = new EmptyResultData();
        }
        this.mBaseResultData.parseJson(jSONObject);
        this.llsid = this.mBaseResultData.llsid;
        this.result = this.mBaseResultData.result;
        this.hasAd = this.mBaseResultData.hasAd;
        this.errorMsg = this.mBaseResultData.errorMsg;
        this.extra = this.mBaseResultData.extra;
        this.cookie = this.mBaseResultData.cookie;
    }

    public JSONObject toJson() {
        BaseResultData baseResultData = this.mBaseResultData;
        return baseResultData == null ? new JSONObject() : baseResultData.toJson();
    }
}
