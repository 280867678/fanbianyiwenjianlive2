package com.alipay.sdk.packet;

import android.text.TextUtils;
import com.alipay.sdk.util.C1040c;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.packet.b */
/* loaded from: classes.dex */
public final class C1019b {

    /* renamed from: a */
    private final String f527a;

    /* renamed from: b */
    private final String f528b;

    public C1019b(String str, String str2) {
        this.f527a = str;
        this.f528b = str2;
    }

    /* renamed from: a */
    public String m2266a() {
        return this.f527a;
    }

    /* renamed from: b */
    public String m2265b() {
        return this.f528b;
    }

    /* renamed from: c */
    public JSONObject m2264c() {
        if (TextUtils.isEmpty(this.f528b)) {
            return null;
        }
        try {
            return new JSONObject(this.f528b);
        } catch (Exception e) {
            C1040c.m2158a(e);
            return null;
        }
    }

    public String toString() {
        return String.format("<Letter envelop=%s body=%s>", this.f527a, this.f528b);
    }
}
