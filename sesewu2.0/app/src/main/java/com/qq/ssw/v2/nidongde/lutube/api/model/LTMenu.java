package com.qq.ssw.v2.nidongde.lutube.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: LTMenuResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.lutube.api.model.LTMenu */
/* loaded from: classes.dex */
public final class LTMenu {
    private final int menu_id;
    private final String menu_name;

    public LTMenu(int i, String str) {
        C5964j.m2153e(str, "menu_name");
        this.menu_id = i;
        this.menu_name = str;
    }

    public static /* synthetic */ LTMenu copy$default(LTMenu lTMenu, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lTMenu.menu_id;
        }
        if ((i2 & 2) != 0) {
            str = lTMenu.menu_name;
        }
        return lTMenu.copy(i, str);
    }

    public final int component1() {
        return this.menu_id;
    }

    public final String component2() {
        return this.menu_name;
    }

    public final LTMenu copy(int i, String str) {
        C5964j.m2153e(str, "menu_name");
        return new LTMenu(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTMenu)) {
            return false;
        }
        LTMenu lTMenu = (LTMenu) obj;
        return this.menu_id == lTMenu.menu_id && C5964j.m2157a(this.menu_name, lTMenu.menu_name);
    }

    public final int getMenu_id() {
        return this.menu_id;
    }

    public final String getMenu_name() {
        return this.menu_name;
    }

    public int hashCode() {
        return this.menu_name.hashCode() + (Integer.hashCode(this.menu_id) * 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("LTMenu(menu_id=");
        T.append(this.menu_id);
        T.append(", menu_name=");
        return outline.m3654L(T, this.menu_name, ')');
    }
}
