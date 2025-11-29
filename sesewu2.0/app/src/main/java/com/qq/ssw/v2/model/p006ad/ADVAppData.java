package com.qq.ssw.v2.model.p006ad;

import tencent.p109cq.VAppData;

/* renamed from: com.qq.ssw.v2.model.ad.ADVAppData */
/* loaded from: classes.dex */
public class ADVAppData extends VAppData {
    public String actionHref;

    public ADVAppData() {
        this.actionHref = "";
    }

    public ADVAppData(String str, String str2, String str3, String str4) {
        this.actionHref = "";
        this.appTitle = str;
        this.actionHref = str2;
        this.iconUrl = str3;
        this.appPkg = "";
    }
}
