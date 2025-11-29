package com.danikula.videocache.entity;

import android.text.TextUtils;
import com.danikula.videocache.net.UrlParse;
import kotlin.text.Typography;

/* loaded from: classes7.dex */
public class HlsPlay {
    public int currentNum;
    public String filePath;
    public String paramForType;
    public String rootUrl;
    public String url;

    public String getParamType(boolean z) {
        if (!TextUtils.isEmpty(this.paramForType)) {
            return this.paramForType;
        }
        String urlParamForKey = UrlParse.urlParamForKey(this.url, "type");
        if (TextUtils.isEmpty(urlParamForKey)) {
            return "";
        }
        if (z) {
            return "&type=" + urlParamForKey;
        }
        return "?type=" + urlParamForKey;
    }

    public String getFileParam() {
        int indexOf;
        return (!TextUtils.isEmpty(this.filePath) && (indexOf = this.filePath.indexOf("?")) != -1) ? this.filePath.substring(indexOf + 1) : "";
    }

    public String toString() {
        return "{\"currentNum\":" + this.currentNum + ",\"rootUrl\":\"" + this.rootUrl + Typography.quote + ",\"url\":\"" + this.url + Typography.quote + ",\"filePath\":\"" + this.filePath + Typography.quote + ",\"paramForType\":\"" + this.paramForType + Typography.quote + '}';
    }
}
