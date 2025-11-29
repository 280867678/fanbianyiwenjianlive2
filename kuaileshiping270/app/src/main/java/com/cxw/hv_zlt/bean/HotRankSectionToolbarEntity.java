package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes6.dex */
public final class HotRankSectionToolbarEntity {
    public final int icon;
    public final String title;

    public HotRankSectionToolbarEntity(String str, int i) {
        C1907tw.OooO0o0(str, "title");
        this.title = str;
        this.icon = i;
    }

    public static /* synthetic */ HotRankSectionToolbarEntity copy$default(HotRankSectionToolbarEntity hotRankSectionToolbarEntity, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = hotRankSectionToolbarEntity.title;
        }
        if ((i2 & 2) != 0) {
            i = hotRankSectionToolbarEntity.icon;
        }
        return hotRankSectionToolbarEntity.copy(str, i);
    }

    public final String component1() {
        return this.title;
    }

    public final int component2() {
        return this.icon;
    }

    public final HotRankSectionToolbarEntity copy(String str, int i) {
        C1907tw.OooO0o0(str, "title");
        return new HotRankSectionToolbarEntity(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotRankSectionToolbarEntity)) {
            return false;
        }
        HotRankSectionToolbarEntity hotRankSectionToolbarEntity = (HotRankSectionToolbarEntity) obj;
        return C1907tw.OooO00o(this.title, hotRankSectionToolbarEntity.title) && this.icon == hotRankSectionToolbarEntity.icon;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        return ((str != null ? str.hashCode() : 0) * 31) + this.icon;
    }

    public String toString() {
        return "HotRankSectionToolbarEntity(title=" + this.title + ", icon=" + this.icon + ")";
    }
}
