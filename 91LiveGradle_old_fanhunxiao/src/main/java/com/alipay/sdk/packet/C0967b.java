package com.alipay.sdk.packet;

import android.text.TextUtils;
import com.alipay.sdk.util.C0986c;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.b */
public final class C0967b {

    /* renamed from: a */
    private final String f1008a;

    /* renamed from: b */
    private final String f1009b;

    public C0967b(String str, String str2) {
        this.f1008a = str;
        this.f1009b = str2;
    }

    /* renamed from: a */
    public String mo12691a() {
        return this.f1008a;
    }

    /* renamed from: b */
    public String mo12692b() {
        return this.f1009b;
    }

    /* renamed from: c */
    public JSONObject mo12693c() {
        if (TextUtils.isEmpty(this.f1009b)) {
            return null;
        }
        try {
            return new JSONObject(this.f1009b);
        } catch (Exception e) {
            C0986c.m1317a(e);
            return null;
        }
    }

    public String toString() {
        return String.format("<Letter envelop=%s body=%s>", this.f1008a, this.f1009b);
    }
}
