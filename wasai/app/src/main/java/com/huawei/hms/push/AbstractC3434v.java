package com.huawei.hms.push;

import android.text.TextUtils;
import org.json.JSONObject;

/* compiled from: CommFun.java */
/* renamed from: com.huawei.hms.push.v */
/* loaded from: classes.dex */
public abstract class AbstractC3434v {

    /* renamed from: a */
    private static final Object f16220a = new Object();

    /* renamed from: b */
    private static int f16221b = -1;

    /* renamed from: a */
    public static boolean m8072a(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        return jSONObject == null || (TextUtils.isEmpty(str) && jSONObject2 == null);
    }
}
