package com.one.cucumber.p292ui.pay.core;

import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import com.alipay.sdk.util.C2797m;
import java.util.Map;

/* renamed from: com.one.cucumber.ui.pay.core.c */
/* loaded from: classes4.dex */
public class C10022c {

    /* renamed from: a */
    private String f33683a;

    /* renamed from: b */
    private String f33684b;

    /* renamed from: c */
    private String f33685c;

    public C10022c(Map<String, String> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                if (TextUtils.equals(str, C2797m.f5774a)) {
                    this.f33683a = map.get(str);
                } else if (TextUtils.equals(str, "result")) {
                    this.f33684b = map.get(str);
                } else if (TextUtils.equals(str, C2797m.f5775b)) {
                    this.f33685c = map.get(str);
                }
            }
        }
    }

    public String toString() {
        return "resultStatus={" + this.f33683a + "};memo={" + this.f33685c + "};result={" + this.f33684b + C2794j.f5766d;
    }

    /* renamed from: a */
    public String m38429a() {
        return this.f33683a;
    }

    /* renamed from: b */
    public String m38428b() {
        return this.f33685c;
    }

    /* renamed from: c */
    public String m38427c() {
        return this.f33684b;
    }
}
