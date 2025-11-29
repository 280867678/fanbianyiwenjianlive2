package com.huawei.hms.push;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.aaid.p307a.PushEncrypter;
import com.huawei.hms.support.p344d.HMSLog;

/* compiled from: PushDataEncrypterManager.java */
/* renamed from: com.huawei.hms.push.x */
/* loaded from: classes.dex */
public abstract class AbstractC3435x {
    /* renamed from: a */
    public static String m8069a(Context context, String str) {
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        try {
            str2 = PushEncrypter.m9324b(context, new C3428g(context, str).m8173b("token_info_v2"));
        } catch (Exception e) {
            HMSLog.m7975d("PushDataEncrypterManager", "getSecureData" + e.getMessage());
        }
        if (TextUtils.isEmpty(str2)) {
            HMSLog.m7979a("PushDataEncrypterManager", "getSecureData not exist");
        }
        return str2;
    }

    /* renamed from: a */
    public static boolean m8068a(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return new C3428g(context, str).m8174a("token_info_v2", PushEncrypter.m9325a(context, str2));
        } catch (Exception e) {
            HMSLog.m7975d("PushDataEncrypterManager", "saveSecureData" + e.getMessage());
            return false;
        }
    }
}
