package com.cxw.hv_sgp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class HomeEntity {
    public final String currentPage;
    public final int hasNextPage;
    public final List<C1027T> list;
    public final int totalPage;

    public HomeEntity(String str, int i, List<C1027T> list, int i2) {
        C1907tw.OooO0o0(str, "currentPage");
        C1907tw.OooO0o0(list, "list");
        this.currentPage = str;
        this.hasNextPage = i;
        this.list = list;
        this.totalPage = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeEntity copy$default(HomeEntity homeEntity, String str, int i, List list, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = homeEntity.currentPage;
        }
        if ((i3 & 2) != 0) {
            i = homeEntity.hasNextPage;
        }
        if ((i3 & 4) != 0) {
            list = homeEntity.list;
        }
        if ((i3 & 8) != 0) {
            i2 = homeEntity.totalPage;
        }
        return homeEntity.copy(str, i, list, i2);
    }

    public final String component1() {
        return this.currentPage;
    }

    public final int component2() {
        return this.hasNextPage;
    }

    public final List<C1027T> component3() {
        return this.list;
    }

    public final int component4() {
        return this.totalPage;
    }

    public final HomeEntity copy(String str, int i, List<C1027T> list, int i2) {
        C1907tw.OooO0o0(str, "currentPage");
        C1907tw.OooO0o0(list, "list");
        return new HomeEntity(str, i, list, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeEntity)) {
            return false;
        }
        HomeEntity homeEntity = (HomeEntity) obj;
        return C1907tw.OooO00o(this.currentPage, homeEntity.currentPage) && this.hasNextPage == homeEntity.hasNextPage && C1907tw.OooO00o(this.list, homeEntity.list) && this.totalPage == homeEntity.totalPage;
    }

    public final String getCurrentPage() {
        return this.currentPage;
    }

    public final int getHasNextPage() {
        return this.hasNextPage;
    }

    public final List<C1027T> getList() {
        return this.list;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public int hashCode() {
        String str = this.currentPage;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.hasNextPage) * 31;
        List<C1027T> list = this.list;
        if (list != null) {
            i = list.hashCode();
        }
        return ((hashCode + i) * 31) + this.totalPage;
    }

    public String toString() {
        return "HomeEntity(currentPage=" + this.currentPage + ", hasNextPage=" + this.hasNextPage + ", list=" + this.list + ", totalPage=" + this.totalPage + ")";
    }
}
