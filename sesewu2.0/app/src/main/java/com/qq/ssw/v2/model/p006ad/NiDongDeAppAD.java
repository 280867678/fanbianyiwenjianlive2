package com.qq.ssw.v2.model.p006ad;

import tencent.p523q3.NiDongDeApp;

/* renamed from: com.qq.ssw.v2.model.ad.NiDongDeAppAD */
/* loaded from: classes.dex */
public class NiDongDeAppAD extends NiDongDeApp {
    public static final int TYPE_AD = -329;
    public String pkgName;

    public NiDongDeAppAD() {
    }

    public NiDongDeAppAD(String str, String str2, String str3, String str4) {
        this.title = str;
        this.url = str2;
        this.icon = str3;
        this.pkgName = str4;
        this.type = TYPE_AD;
    }
}
