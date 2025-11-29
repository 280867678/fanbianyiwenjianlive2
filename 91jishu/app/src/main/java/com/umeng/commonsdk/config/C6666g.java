package com.umeng.commonsdk.config;

import com.umeng.commonsdk.debug.UMRTLog;

/* renamed from: com.umeng.commonsdk.config.g */
/* loaded from: classes.dex */
public class C6666g implements AbstractC6664e {
    @Override // com.umeng.commonsdk.config.AbstractC6664e
    /* renamed from: a */
    public void mo3367a(String str, Object obj, String[] strArr) {
        String str2;
        long parseLong;
        if (str == null || str.length() <= 0) {
            return;
        }
        try {
            parseLong = Long.parseLong(str);
        } catch (Throwable unused) {
            str2 = "--->>> SensitiveFieldHandler: handleConfigItem: parseLong exception.";
        }
        if (parseLong == -1) {
            str2 = "--->>> SensitiveFieldHandler: handleConfigItem: invalid config value.";
            UMRTLog.m3359e("Config", str2);
            return;
        }
        UMRTLog.m3358i("Config", "--->>> CollectFieldJudgment: handleConfigItem: item : " + str);
        if (obj == null || !(obj instanceof C6655b)) {
            return;
        }
        for (int i = 0; i < strArr.length; i++) {
            try {
                String str3 = strArr[i];
                if (C6659d.m3370a(str3)) {
                    ((C6655b) obj).mo3368a(str3, Boolean.valueOf(C6654a.m3379a(parseLong, i)));
                }
            } catch (Throwable unused2) {
                return;
            }
        }
    }
}
