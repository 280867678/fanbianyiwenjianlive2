package com.qq.ssw.v2.nidongde.lutube.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LTMenuResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.LTMenuResponse */
/* loaded from: classes.dex */
public final class LTMenuResponse {
    private final LTMenuConfig menus;

    public LTMenuResponse(LTMenuConfig lTMenuConfig) {
        C5964j.m2153e(lTMenuConfig, "menus");
        this.menus = lTMenuConfig;
    }

    public static /* synthetic */ LTMenuResponse copy$default(LTMenuResponse lTMenuResponse, LTMenuConfig lTMenuConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            lTMenuConfig = lTMenuResponse.menus;
        }
        return lTMenuResponse.copy(lTMenuConfig);
    }

    public final LTMenuConfig component1() {
        return this.menus;
    }

    public final LTMenuResponse copy(LTMenuConfig lTMenuConfig) {
        C5964j.m2153e(lTMenuConfig, "menus");
        return new LTMenuResponse(lTMenuConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LTMenuResponse) && C5964j.m2157a(this.menus, ((LTMenuResponse) obj).menus);
    }

    public final LTMenuConfig getMenus() {
        return this.menus;
    }

    public int hashCode() {
        return this.menus.hashCode();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LTMenuResponse(menus=");
        T.append(this.menus);
        T.append(')');
        return T.toString();
    }
}
