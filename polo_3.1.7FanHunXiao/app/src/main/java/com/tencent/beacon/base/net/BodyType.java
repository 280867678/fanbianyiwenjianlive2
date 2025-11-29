package com.tencent.beacon.base.net;

import com.tencent.qcloud.core.http.HttpConstants;

/* loaded from: classes2.dex */
public enum BodyType {
    JSON("application/json; charset=utf-8"),
    FORM(HttpConstants.ContentType.X_WWW_FORM_URLENCODED),
    DATA(HttpConstants.ContentType.MULTIPART_FORM_DATA);
    
    public String httpType;

    BodyType(String str) {
        this.httpType = str;
    }
}
