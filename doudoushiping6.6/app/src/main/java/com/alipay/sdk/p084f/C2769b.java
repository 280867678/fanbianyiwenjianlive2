package com.alipay.sdk.p084f;

import android.text.TextUtils;
import com.alipay.sdk.util.C2788e;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.b */
/* loaded from: classes2.dex */
public final class C2769b {

    /* renamed from: a */
    private final String f5638a;

    /* renamed from: b */
    private final String f5639b;

    public C2769b(String str, String str2) {
        this.f5638a = str;
        this.f5639b = str2;
    }

    /* renamed from: a */
    public String m66706a() {
        return this.f5638a;
    }

    /* renamed from: b */
    public String m66705b() {
        return this.f5639b;
    }

    /* renamed from: c */
    public JSONObject m66704c() {
        if (TextUtils.isEmpty(this.f5639b)) {
            return null;
        }
        try {
            return new JSONObject(this.f5639b);
        } catch (Exception e) {
            C2788e.m66577a(e);
            return null;
        }
    }

    public String toString() {
        return String.format("<Letter envelop=%s body=%s>", this.f5638a, this.f5639b);
    }
}
