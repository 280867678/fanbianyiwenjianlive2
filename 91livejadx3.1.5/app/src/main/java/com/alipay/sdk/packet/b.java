package com.alipay.sdk.packet;

import android.text.TextUtils;
import com.alipay.sdk.util.c;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f370a;

    /* renamed from: b  reason: collision with root package name */
    private final String f371b;

    public b(String str, String str2) {
        this.f370a = str;
        this.f371b = str2;
    }

    public String a() {
        return this.f370a;
    }

    public String b() {
        return this.f371b;
    }

    public JSONObject c() {
        if (TextUtils.isEmpty(this.f371b)) {
            return null;
        }
        try {
            return new JSONObject(this.f371b);
        } catch (Exception e) {
            c.a(e);
            return null;
        }
    }

    public String toString() {
        return String.format("<Letter envelop=%s body=%s>", this.f370a, this.f371b);
    }
}
