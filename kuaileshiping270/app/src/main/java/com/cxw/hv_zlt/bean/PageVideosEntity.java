package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class PageVideosEntity {
    public final int currentPage;
    public final int hasNextPage;
    public final List<Vod> list;
    public final int totalPage;

    public PageVideosEntity(int i, int i2, List<Vod> list, int i3) {
        C1907tw.OooO0o0(list, "list");
        this.currentPage = i;
        this.hasNextPage = i2;
        this.list = list;
        this.totalPage = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PageVideosEntity copy$default(PageVideosEntity pageVideosEntity, int i, int i2, List list, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = pageVideosEntity.currentPage;
        }
        if ((i4 & 2) != 0) {
            i2 = pageVideosEntity.hasNextPage;
        }
        if ((i4 & 4) != 0) {
            list = pageVideosEntity.list;
        }
        if ((i4 & 8) != 0) {
            i3 = pageVideosEntity.totalPage;
        }
        return pageVideosEntity.copy(i, i2, list, i3);
    }

    public final int component1() {
        return this.currentPage;
    }

    public final int component2() {
        return this.hasNextPage;
    }

    public final List<Vod> component3() {
        return this.list;
    }

    public final int component4() {
        return this.totalPage;
    }

    public final PageVideosEntity copy(int i, int i2, List<Vod> list, int i3) {
        C1907tw.OooO0o0(list, "list");
        return new PageVideosEntity(i, i2, list, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageVideosEntity)) {
            return false;
        }
        PageVideosEntity pageVideosEntity = (PageVideosEntity) obj;
        return this.currentPage == pageVideosEntity.currentPage && this.hasNextPage == pageVideosEntity.hasNextPage && C1907tw.OooO00o(this.list, pageVideosEntity.list) && this.totalPage == pageVideosEntity.totalPage;
    }

    public final int getCurrentPage() {
        return this.currentPage;
    }

    public final int getHasNextPage() {
        return this.hasNextPage;
    }

    public final List<Vod> getList() {
        return this.list;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public int hashCode() {
        int i = ((this.currentPage * 31) + this.hasNextPage) * 31;
        List<Vod> list = this.list;
        return ((i + (list != null ? list.hashCode() : 0)) * 31) + this.totalPage;
    }

    public String toString() {
        return "PageVideosEntity(currentPage=" + this.currentPage + ", hasNextPage=" + this.hasNextPage + ", list=" + this.list + ", totalPage=" + this.totalPage + ")";
    }
}
