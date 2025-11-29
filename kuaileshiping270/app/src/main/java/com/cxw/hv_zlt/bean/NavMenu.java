package com.cxw.hv_zlt.bean;

import com.cxw.hv_zlt.bean.HotRankEntity;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class NavMenu {
    public final List<HotRankEntity.Rank> rankList;

    public NavMenu(List<HotRankEntity.Rank> list) {
        C1907tw.OooO0o0(list, "rankList");
        this.rankList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavMenu copy$default(NavMenu navMenu, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = navMenu.rankList;
        }
        return navMenu.copy(list);
    }

    public final List<HotRankEntity.Rank> component1() {
        return this.rankList;
    }

    public final NavMenu copy(List<HotRankEntity.Rank> list) {
        C1907tw.OooO0o0(list, "rankList");
        return new NavMenu(list);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof NavMenu) && C1907tw.OooO00o(this.rankList, ((NavMenu) obj).rankList);
        }
        return true;
    }

    public final List<HotRankEntity.Rank> getRankList() {
        return this.rankList;
    }

    public int hashCode() {
        List<HotRankEntity.Rank> list = this.rankList;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "NavMenu(rankList=" + this.rankList + ")";
    }
}
