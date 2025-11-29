package com.alipay.sdk.packet;

import android.text.TextUtils;
import com.alipay.sdk.util.c;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f386a;

    /* renamed from: b  reason: collision with root package name */
    private final String f387b;

    public b(String str, String str2) {
        this.f386a = str;
        this.f387b = str2;
    }

    public String a() {
        return this.f386a;
    }

    public String b() {
        return this.f387b;
    }

    public JSONObject c() {
        if (TextUtils.isEmpty(this.f387b)) {
            return null;
        }
        try {
            return new JSONObject(this.f387b);
        } catch (Exception e) {
            c.a(e);
            return null;
        }
    }

    public String toString() {
        return String.format("<Letter envelop=%s body=%s>", this.f386a, this.f387b);
    }
}
