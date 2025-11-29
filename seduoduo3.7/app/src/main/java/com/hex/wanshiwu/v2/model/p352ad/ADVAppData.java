package com.hex.wanshiwu.v2.model.p352ad;

import com.hex.wanshiwu.v2.vapp.VAppData;

/* renamed from: com.hex.wanshiwu.v2.model.ad.ADVAppData */
/* loaded from: classes2.dex */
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
        this.appPkg = str4;
    }
}
