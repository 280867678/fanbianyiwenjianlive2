package com.danikula.videocache.entity;

import android.text.TextUtils;
import com.danikula.videocache.net.UrlParse;

/* loaded from: classes6.dex */
public class HlsPlay {
    public int currentNum;
    public String paramForType;
    public String rootUrl;
    public String url;

    public String getParamType() {
        if (!TextUtils.isEmpty(this.paramForType)) {
            return this.paramForType;
        }
        String urlParamForKey = UrlParse.urlParamForKey(this.url, "type");
        if (TextUtils.isEmpty(urlParamForKey)) {
            return "";
        }
        return "?type=" + urlParamForKey;
    }
}
