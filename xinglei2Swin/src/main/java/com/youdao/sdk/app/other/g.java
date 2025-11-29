package com.youdao.sdk.app.other;

import com.alipay.sdk.sys.a;
import java.util.HashMap;
import java.util.Map;

public abstract class g {
    protected Map<String, String> parameters = new HashMap();

    protected void addParam(String str, String str2) {
        if (str2 == null) {
            return;
        }
        if (!y.a(str2)) {
            this.parameters.put(str, str2);
        }
    }

    protected void setApiVersion(String str) {
        addParam("version", str);
    }

    protected void setAppVersion(String str) {
        addParam(a.k, str);
    }

    protected void setExternalStoragePermission(boolean z) {
        addParam("android_perms_ext_storage", z ? "1" : "0");
    }

    protected void setDeviceInfo(String... strArr) {
        StringBuilder stringBuilder = new StringBuilder();
        if (strArr == null) {
            return;
        }
        if (strArr.length >= 1) {
            for (int i = 0; i < strArr.length - 1; i++) {
                stringBuilder.append(strArr[i]);
                stringBuilder.append(",");
            }
            stringBuilder.append(strArr[strArr.length - 1]);
            addParam("dn", stringBuilder.toString());
        }
    }

    protected void setDoNotTrack(boolean z) {
        if (z) {
            addParam("dnt", "1");
        }
    }

    protected void setUdid(String str) {
        addParam("udid", str);
    }

    protected void setAUid(String str) {
        addParam("auid", str);
    }

    protected void setOSVS(String str) {
        addParam("osvs", str);
    }

    protected void setOSVR(String str) {
        addParam("osv", str);
    }
}
