package com.alipay.sdk.p112f;

import android.text.TextUtils;
import com.alipay.sdk.util.C1487e;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.f.b */
/* loaded from: classes.dex */
public final class C1469b {

    /* renamed from: a */
    private final String f9882a;

    /* renamed from: b */
    private final String f9883b;

    public C1469b(String str, String str2) {
        this.f9882a = str;
        this.f9883b = str2;
    }

    /* renamed from: a */
    public String m28814a() {
        return this.f9882a;
    }

    /* renamed from: b */
    public String m28813b() {
        return this.f9883b;
    }

    /* renamed from: c */
    public JSONObject m28812c() {
        if (TextUtils.isEmpty(this.f9883b)) {
            return null;
        }
        try {
            return new JSONObject(this.f9883b);
        } catch (Exception e) {
            C1487e.m28689a(e);
            return null;
        }
    }

    public String toString() {
        return String.format("<Letter envelop=%s body=%s>", this.f9882a, this.f9883b);
    }
}
