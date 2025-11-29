package com.p262mh.webappStart.android_plugin_impl.beans;

import com.alipay.sdk.widget.C2812j;

/* renamed from: com.mh.webappStart.android_plugin_impl.beans.CameraType */
/* loaded from: classes4.dex */
public enum CameraType {
    CAMERA_TYPE_FRONT("front"),
    CAMERA_TYPE_BACK(C2812j.f5816j);
    
    private String desc;

    CameraType(String str) {
        this.desc = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.desc;
    }
}
