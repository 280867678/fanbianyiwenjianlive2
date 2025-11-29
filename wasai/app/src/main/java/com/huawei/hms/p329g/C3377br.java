package com.huawei.hms.p329g;

import android.text.TextUtils;
import com.amap.api.fence.GeoFence;
import com.huawei.hms.p329g.C3355az;
import java.io.UnsupportedEncodingException;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.g.br */
/* loaded from: classes.dex */
public class C3377br implements AbstractC3378bs {

    /* renamed from: a */
    private List<C3376bq> f15925a;

    /* renamed from: b */
    private AbstractC3374bo f15926b;

    /* renamed from: c */
    private AbstractC3375bp f15927c;

    /* renamed from: d */
    private AbstractC3378bs f15928d;

    /* renamed from: e */
    private String f15929e = "";

    /* renamed from: f */
    private String f15930f;

    public C3377br(String str) {
        this.f15930f = str;
    }

    @Override // com.huawei.hms.p329g.AbstractC3378bs
    /* renamed from: a */
    public JSONObject mo8454a() {
        String str;
        String str2;
        List<C3376bq> list = this.f15925a;
        if (list == null || list.size() == 0) {
            str = "EventUploadModel";
            str2 = "Not have actionEvent to send";
        } else if (this.f15926b == null || this.f15927c == null || this.f15928d == null) {
            str = "EventUploadModel";
            str2 = "model in wrong format";
        } else {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("header", this.f15926b.mo8454a());
            JSONObject jSONObject2 = new JSONObject();
            JSONObject a = this.f15928d.mo8454a();
            a.put("properties", this.f15927c.mo8454a());
            try {
                a.put("events_global_properties", new JSONObject(this.f15929e));
            } catch (JSONException unused) {
                a.put("events_global_properties", this.f15929e);
            }
            jSONObject2.put("events_common", a);
            JSONArray jSONArray = new JSONArray();
            for (C3376bq bqVar : this.f15925a) {
                JSONObject a2 = bqVar.mo8454a();
                if (a2 != null) {
                    jSONArray.put(a2);
                } else {
                    C3385g.m8413c("EventUploadModel", "custom event is empty,delete this event");
                }
            }
            jSONObject2.put("events", jSONArray);
            try {
                String a3 = C3355az.m8605a().m8604a(C3355az.EnumC3357a.AES).mo8587a(this.f15930f, C3329ac.m8717a(jSONObject2.toString().getBytes("UTF-8")));
                if (TextUtils.isEmpty(a3)) {
                    C3385g.m8413c("EventUploadModel", "eventInfo encrypt failed,report over!");
                    return null;
                }
                jSONObject.put(GeoFence.BUNDLE_KEY_FENCESTATUS, a3);
                return jSONObject;
            } catch (UnsupportedEncodingException unused2) {
                str = "EventUploadModel";
                str2 = "getBitZip(): Unsupported coding : utf-8";
            }
        }
        C3385g.m8413c(str, str2);
        return null;
    }

    /* renamed from: a */
    public void m8459a(C3342an anVar) {
        this.f15928d = anVar;
    }

    /* renamed from: a */
    public void m8458a(AbstractC3374bo boVar) {
        this.f15926b = boVar;
    }

    /* renamed from: a */
    public void m8457a(AbstractC3375bp bpVar) {
        this.f15927c = bpVar;
    }

    /* renamed from: a */
    public void m8456a(String str) {
        if (str != null) {
            this.f15929e = str;
        }
    }

    /* renamed from: a */
    public void m8455a(List<C3376bq> list) {
        this.f15925a = list;
    }
}
