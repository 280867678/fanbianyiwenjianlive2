package com.alipay.sdk.packet;

import android.text.TextUtils;
import com.alipay.sdk.util.C2613c;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.b */
/* loaded from: classes.dex */
public final class C2593b {

    /* renamed from: a */
    public final String f8886a;

    /* renamed from: b */
    public final String f8887b;

    public C2593b(String str, String str2) {
        this.f8886a = str;
        this.f8887b = str2;
    }

    /* renamed from: a */
    public String m35556a() {
        return this.f8886a;
    }

    /* renamed from: b */
    public String m35555b() {
        return this.f8887b;
    }

    /* renamed from: c */
    public JSONObject m35554c() {
        if (TextUtils.isEmpty(this.f8887b)) {
            return null;
        }
        try {
            return new JSONObject(this.f8887b);
        } catch (Exception e) {
            C2613c.m35466a(e);
            return null;
        }
    }

    public String toString() {
        return String.format("<Letter envelop=%s body=%s>", this.f8886a, this.f8887b);
    }
}
