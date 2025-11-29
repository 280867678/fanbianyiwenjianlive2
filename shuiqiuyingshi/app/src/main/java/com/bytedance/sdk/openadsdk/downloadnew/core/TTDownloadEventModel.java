package com.bytedance.sdk.openadsdk.downloadnew.core;

import org.json.JSONObject;

/* loaded from: classes7.dex */
public class TTDownloadEventModel {

    /* renamed from: a  reason: collision with root package name */
    private String f1140a;

    /* renamed from: b  reason: collision with root package name */
    private String f1141b;
    private JSONObject c;
    private JSONObject d;

    public static TTDownloadEventModel builder() {
        return new TTDownloadEventModel();
    }

    public TTDownloadEventModel setMaterialMeta(JSONObject jSONObject) {
        this.d = jSONObject;
        return this;
    }

    public TTDownloadEventModel setTag(String str) {
        this.f1140a = str;
        return this;
    }

    public TTDownloadEventModel setLabel(String str) {
        this.f1141b = str;
        return this;
    }

    public TTDownloadEventModel setExtJson(JSONObject jSONObject) {
        this.c = jSONObject;
        return this;
    }

    public String getTag() {
        return this.f1140a;
    }

    public String getLabel() {
        return this.f1141b;
    }

    public JSONObject getExtJson() {
        return this.c;
    }

    public JSONObject getMaterialMeta() {
        return this.d;
    }
}
