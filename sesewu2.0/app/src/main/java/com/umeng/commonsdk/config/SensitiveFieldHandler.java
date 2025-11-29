package com.umeng.commonsdk.config;

import com.umeng.commonsdk.debug.UMRTLog;

/* renamed from: com.umeng.commonsdk.config.g */
/* loaded from: classes.dex */
public class SensitiveFieldHandler implements IConfigHandler {
    @Override // com.umeng.commonsdk.config.IConfigHandler
    /* renamed from: a */
    public void mo10996a(String str, Object obj, String[] strArr) {
        if (str != null && str.length() > 0) {
            try {
                long parseLong = Long.parseLong(str);
                if (parseLong == -1) {
                    UMRTLog.m10988e("Config", "--->>> SensitiveFieldHandler: handleConfigItem: invalid config value.");
                    return;
                }
                UMRTLog.m10987i("Config", "--->>> CollectFieldJudgment: handleConfigItem: item : " + str);
                if (obj != null && (obj instanceof CollectController)) {
                    for (int i = 0; i < strArr.length; i++) {
                        try {
                            String str2 = strArr[i];
                            if (FieldTable.m10999a(str2)) {
                                ((CollectController) obj).mo10997a(str2, Boolean.valueOf(BitUtils.m11007a(parseLong, i)));
                            }
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                }
            } catch (Throwable unused2) {
                UMRTLog.m10988e("Config", "--->>> SensitiveFieldHandler: handleConfigItem: parseLong exception.");
            }
        }
    }
}
