package com.qq.ssw.v2.nidongde.lutube.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: FuLaoMenuResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.FuLaoMenuResponse */
/* loaded from: classes.dex */
public final class FuLaoMenuResponse {
    private final FuLaoMenuConfig menus;

    public FuLaoMenuResponse(FuLaoMenuConfig fuLaoMenuConfig) {
        C5964j.m2153e(fuLaoMenuConfig, "menus");
        this.menus = fuLaoMenuConfig;
    }

    public static /* synthetic */ FuLaoMenuResponse copy$default(FuLaoMenuResponse fuLaoMenuResponse, FuLaoMenuConfig fuLaoMenuConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            fuLaoMenuConfig = fuLaoMenuResponse.menus;
        }
        return fuLaoMenuResponse.copy(fuLaoMenuConfig);
    }

    public final FuLaoMenuConfig component1() {
        return this.menus;
    }

    public final FuLaoMenuResponse copy(FuLaoMenuConfig fuLaoMenuConfig) {
        C5964j.m2153e(fuLaoMenuConfig, "menus");
        return new FuLaoMenuResponse(fuLaoMenuConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FuLaoMenuResponse) && C5964j.m2157a(this.menus, ((FuLaoMenuResponse) obj).menus);
    }

    public final FuLaoMenuConfig getMenus() {
        return this.menus;
    }

    public int hashCode() {
        return this.menus.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("FuLaoMenuResponse(menus=");
        T.append(this.menus);
        T.append(')');
        return T.toString();
    }
}
