package com.tencent.wxop.stat;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class NetworkMonitor {

    /* renamed from: a */
    private long f46656a = 0;

    /* renamed from: b */
    private int f46657b = 0;

    /* renamed from: c */
    private String f46658c = "";

    /* renamed from: d */
    private int f46659d = 0;

    /* renamed from: e */
    private String f46660e = "";

    public String getDomain() {
        return this.f46658c;
    }

    public long getMillisecondsConsume() {
        return this.f46656a;
    }

    public int getPort() {
        return this.f46659d;
    }

    public String getRemoteIp() {
        return this.f46660e;
    }

    public int getStatusCode() {
        return this.f46657b;
    }

    public void setDomain(String str) {
        this.f46658c = str;
    }

    public void setMillisecondsConsume(long j) {
        this.f46656a = j;
    }

    public void setPort(int i) {
        this.f46659d = i;
    }

    public void setRemoteIp(String str) {
        this.f46660e = str;
    }

    public void setStatusCode(int i) {
        this.f46657b = i;
    }

    public JSONObject toJSONObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tm", this.f46656a);
            jSONObject.put("st", this.f46657b);
            if (this.f46658c != null) {
                jSONObject.put("dm", this.f46658c);
            }
            jSONObject.put("pt", this.f46659d);
            if (this.f46660e != null) {
                jSONObject.put("rip", this.f46660e);
            }
            jSONObject.put("ts", System.currentTimeMillis() / 1000);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
