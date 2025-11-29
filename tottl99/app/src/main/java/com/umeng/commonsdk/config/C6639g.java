package com.umeng.commonsdk.config;

import com.umeng.commonsdk.debug.UMRTLog;

/* renamed from: com.umeng.commonsdk.config.g */
/* loaded from: classes.dex */
public class C6639g implements AbstractC6637e {
    @Override // com.umeng.commonsdk.config.AbstractC6637e
    /* renamed from: a */
    public void mo23941a(String str, Object obj, String[] strArr) {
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
            UMRTLog.m28908e("Config", str2);
            return;
        }
        UMRTLog.m28909i("Config", "--->>> CollectFieldJudgment: handleConfigItem: item : " + str);
        if (obj == null || !(obj instanceof C6628b)) {
            return;
        }
        for (int i = 0; i < strArr.length; i++) {
            try {
                String str3 = strArr[i];
                if (C6632d.m28896a(str3)) {
                    ((C6628b) obj).mo23940a(str3, Boolean.valueOf(C6627a.m28885a(parseLong, i)));
                }
            } catch (Throwable unused2) {
                return;
            }
        }
    }
}
