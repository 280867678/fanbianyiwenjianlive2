package com.amap.api.p213a.p214a;

import android.text.TextUtils;
import com.p416ut.device.AidConstants;

/* renamed from: com.amap.api.a.a.df */
/* loaded from: classes.dex */
public class EngineStyleKeyItem {

    /* renamed from: a */
    int f9273a;

    /* renamed from: b */
    int[] f9274b;

    /* renamed from: c */
    int f9275c;

    /* renamed from: d */
    int f9276d;

    /* renamed from: e */
    String f9277e;

    /* renamed from: f */
    String f9278f;

    /* renamed from: g */
    String f9279g;

    public EngineStyleKeyItem(int i, int[] iArr, String str, String str2, String str3) {
        this.f9273a = i;
        this.f9274b = iArr;
        this.f9277e = str;
        this.f9278f = str2;
        this.f9279g = str3;
        str = TextUtils.isEmpty(str) ? str2 : str;
        this.f9275c = -1000;
        if ("regions".equals(str)) {
            this.f9275c = 1001;
        } else if ("water".equals(str)) {
            this.f9275c = 1002;
        } else if ("buildings".equals(str)) {
            this.f9275c = 1003;
        } else if ("roads".equals(str)) {
            this.f9275c = 1004;
        } else if ("labels".equals(str)) {
            this.f9275c = 1005;
        } else if ("borders".equals(str)) {
            this.f9275c = 1006;
        }
        this.f9276d = (i * AidConstants.EVENT_REQUEST_STARTED) + iArr.hashCode();
    }
}
