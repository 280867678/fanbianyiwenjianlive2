package com.youdao.sdk.app.other;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class g {
    protected Map<String, String> parameters = new HashMap();

    public void addParam(String str, String str2) {
        if (str2 != null && !y.a(str2)) {
            this.parameters.put(str, str2);
        }
    }

    public void setAppVersion(String str) {
        addParam("av", str);
    }

    public void setDeviceInfo(String... strArr) {
        StringBuilder sb = new StringBuilder();
        if (strArr != null && strArr.length >= 1) {
            for (int i = 0; i < strArr.length - 1; i++) {
                sb.append(strArr[i]);
                sb.append(",");
            }
            sb.append(strArr[strArr.length - 1]);
            addParam("dn", sb.toString());
        }
    }

    public void setUdid(String str) {
        addParam("udid", str);
    }

    public void setAUid(String str) {
        addParam("auid", str);
    }
}
