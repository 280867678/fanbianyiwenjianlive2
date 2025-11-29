package com.youdao.sdk.app.other;

import java.util.HashMap;
import java.util.Map;

public abstract class g {
    protected Map<String, String> parameters = new HashMap();

    /* access modifiers changed from: protected */
    public void addParam(String str, String str2) {
        if (str2 != null && !y.a(str2)) {
            this.parameters.put(str, str2);
        }
    }

    /* access modifiers changed from: protected */
    public void setApiVersion(String str) {
        addParam("version", str);
    }

    /* access modifiers changed from: protected */
    public void setAppVersion(String str) {
        addParam("av", str);
    }

    /* access modifiers changed from: protected */
    public void setExternalStoragePermission(boolean z) {
        addParam("android_perms_ext_storage", z ? "1" : "0");
    }

    /* access modifiers changed from: protected */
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

    /* access modifiers changed from: protected */
    public void setDoNotTrack(boolean z) {
        if (z) {
            addParam("dnt", "1");
        }
    }

    /* access modifiers changed from: protected */
    public void setUdid(String str) {
        addParam("udid", str);
    }

    /* access modifiers changed from: protected */
    public void setAUid(String str) {
        addParam("auid", str);
    }

    /* access modifiers changed from: protected */
    public void setOSVS(String str) {
        addParam("osvs", str);
    }

    /* access modifiers changed from: protected */
    public void setOSVR(String str) {
        addParam("osv", str);
    }
}
