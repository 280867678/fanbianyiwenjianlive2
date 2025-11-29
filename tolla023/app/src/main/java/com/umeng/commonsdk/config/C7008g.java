package com.umeng.commonsdk.config;

import com.umeng.commonsdk.debug.UMRTLog;

/* renamed from: com.umeng.commonsdk.config.g */
/* loaded from: classes2.dex */
public class C7008g implements AbstractC7006e {
    @Override // com.umeng.commonsdk.config.AbstractC7006e
    /* renamed from: a */
    public void mo3496a(String str, Object obj, String[] strArr) {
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
            UMRTLog.m3488e("Config", str2);
            return;
        }
        UMRTLog.m3487i("Config", "--->>> CollectFieldJudgment: handleConfigItem: item : " + str);
        if (obj == null || !(obj instanceof C6997b)) {
            return;
        }
        for (int i = 0; i < strArr.length; i++) {
            try {
                String str3 = strArr[i];
                if (C7001d.m3499a(str3)) {
                    ((C6997b) obj).mo3497a(str3, Boolean.valueOf(C6996a.m3508a(parseLong, i)));
                }
            } catch (Throwable unused2) {
                return;
            }
        }
    }
}
