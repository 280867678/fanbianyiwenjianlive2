package com.wasai.apk.p434i;

import android.text.TextUtils;
import java.util.Map;

/* renamed from: com.wasai.apk.i.a */
/* loaded from: classes2.dex */
public class PayResult {

    /* renamed from: a */
    private String f22998a;

    /* renamed from: b */
    private String f22999b;

    /* renamed from: c */
    private String f23000c;

    public PayResult(Map<String, String> map) {
        if (map != null) {
            for (String str : map.keySet()) {
                if (TextUtils.equals(str, "resultStatus")) {
                    this.f22998a = map.get(str);
                } else if (TextUtils.equals(str, "result")) {
                    this.f22999b = map.get(str);
                } else if (TextUtils.equals(str, "memo")) {
                    this.f23000c = map.get(str);
                }
            }
        }
    }

    public String toString() {
        return "resultStatus={" + this.f22998a + "};memo={" + this.f23000c + "};result={" + this.f22999b + "}";
    }

    /* renamed from: a */
    public String m3976a() {
        return this.f22998a;
    }

    /* renamed from: b */
    public String m3975b() {
        return this.f22999b;
    }
}
