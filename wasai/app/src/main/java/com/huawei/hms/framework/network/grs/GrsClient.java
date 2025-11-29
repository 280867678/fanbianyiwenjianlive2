package com.huawei.hms.framework.network.grs;

import android.content.Context;
import java.util.Map;

/* loaded from: classes.dex */
public class GrsClient {
    private C3301c grsClientGlobal;

    public GrsClient(Context context, GrsBaseInfo grsBaseInfo) {
        if (context == null || grsBaseInfo == null) {
            throw new NullPointerException("invalid init params for context is null or GrsBaseInfo instance is null Object.");
        }
        this.grsClientGlobal = C3314d.m8800a(grsBaseInfo, context);
    }

    public void ayncGetGrsUrl(String str, String str2, IQueryUrlCallBack iQueryUrlCallBack) {
        this.grsClientGlobal.m8833a(str, str2, iQueryUrlCallBack);
    }

    public void ayncGetGrsUrls(String str, IQueryUrlsCallBack iQueryUrlsCallBack) {
        this.grsClientGlobal.m8835a(str, iQueryUrlsCallBack);
    }

    public void clearSp() {
        this.grsClientGlobal.m8831b();
    }

    public boolean forceExpire() {
        return this.grsClientGlobal.m8843a();
    }

    public String synGetGrsUrl(String str, String str2) {
        return this.grsClientGlobal.m8834a(str, str2);
    }

    public Map<String, String> synGetGrsUrls(String str) {
        return this.grsClientGlobal.m8836a(str);
    }
}
