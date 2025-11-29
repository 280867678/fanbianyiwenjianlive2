package com.umeng.commonsdk.config;

import com.umeng.commonsdk.debug.UMRTLog;

/* renamed from: com.umeng.commonsdk.config.g */
/* loaded from: classes2.dex */
public class SensitiveFieldHandler implements IConfigHandler {
    @Override // com.umeng.commonsdk.config.IConfigHandler
    /* renamed from: a */
    public void mo7119a(String str, Object obj, String[] strArr) {
        if (str != null && str.length() > 0) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong == -1) {
                    UMRTLog.m7107a("Config", "--->>> SensitiveFieldHandler: handleConfigItem: invalid config value.");
                    return;
                }
                UMRTLog.m7104c("Config", "--->>> CollectFieldJudgment: handleConfigItem: item : " + str);
                if (obj != null && (obj instanceof CollectController)) {
                    try {
                        Boolean.valueOf(true);
                        for (int i = 0; i < strArr.length; i++) {
                            String str2 = strArr[i];
                            if (FieldTable.m7121a(str2)) {
                                ((CollectController) obj).m7123a(str2, Boolean.valueOf(BitUtils.m7126a(parseLong, i)));
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable unused2) {
                UMRTLog.m7107a("Config", "--->>> SensitiveFieldHandler: handleConfigItem: parseLong exception.");
            }
        }
    }
}
