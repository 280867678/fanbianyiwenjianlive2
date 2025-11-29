package com.youdao.sdk.app.other;

import com.alipay.sdk.sys.C1031a;
import com.seven.movie.commonres.utils.CommonUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.youdao.sdk.app.other.g */
/* loaded from: classes10.dex */
public abstract class AbstractC8938g {
    protected Map<String, String> parameters = new HashMap();

    /* JADX INFO: Access modifiers changed from: protected */
    public void addParam(String str, String str2) {
        if (str2 != null && !C8958y.m166a(str2)) {
            this.parameters.put(str, str2);
        }
    }

    protected void setApiVersion(String str) {
        addParam("version", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setAppVersion(String str) {
        addParam(C1031a.f574k, str);
    }

    protected void setExternalStoragePermission(boolean z) {
        addParam("android_perms_ext_storage", z ? "1" : "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setDeviceInfo(String... strArr) {
        StringBuilder sb = new StringBuilder();
        if (strArr != null && strArr.length >= 1) {
            for (int i = 0; i < strArr.length - 1; i++) {
                sb.append(strArr[i]);
                sb.append(CommonUtils.COMMA_STR);
            }
            sb.append(strArr[strArr.length - 1]);
            addParam("dn", sb.toString());
        }
    }

    protected void setDoNotTrack(boolean z) {
        if (z) {
            addParam("dnt", "1");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setUdid(String str) {
        addParam("udid", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setAUid(String str) {
        addParam("auid", str);
    }

    protected void setOSVS(String str) {
        addParam("osvs", str);
    }

    protected void setOSVR(String str) {
        addParam("osv", str);
    }
}
