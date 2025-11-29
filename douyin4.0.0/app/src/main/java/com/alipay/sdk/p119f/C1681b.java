package com.alipay.sdk.p119f;

import android.text.TextUtils;
import com.alipay.sdk.util.C1699e;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.b */
/* loaded from: classes.dex */
public final class C1681b {

    /* renamed from: a */
    private final String f11412a;

    /* renamed from: b */
    private final String f11413b;

    public C1681b(String str, String str2) {
        this.f11412a = str;
        this.f11413b = str2;
    }

    /* renamed from: a */
    public String m32658a() {
        return this.f11412a;
    }

    /* renamed from: b */
    public String m32657b() {
        return this.f11413b;
    }

    /* renamed from: c */
    public JSONObject m32656c() {
        if (TextUtils.isEmpty(this.f11413b)) {
            return null;
        }
        try {
            return new JSONObject(this.f11413b);
        } catch (Exception e) {
            C1699e.m32533a(e);
            return null;
        }
    }

    public String toString() {
        return String.format("<Letter envelop=%s body=%s>", this.f11412a, this.f11413b);
    }
}
