package com.cxw.hv_zlt.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class HomeVideosEntity {
    public final int adSiteLimit;
    public final int firstShow;
    public final PageVideosEntity recContent;
    public final List<Vod> topContent;

    public HomeVideosEntity(int i, int i2, PageVideosEntity pageVideosEntity, List<Vod> list) {
        C1907tw.OooO0o0(pageVideosEntity, "recContent");
        C1907tw.OooO0o0(list, "topContent");
        this.adSiteLimit = i;
        this.firstShow = i2;
        this.recContent = pageVideosEntity;
        this.topContent = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeVideosEntity copy$default(HomeVideosEntity homeVideosEntity, int i, int i2, PageVideosEntity pageVideosEntity, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = homeVideosEntity.adSiteLimit;
        }
        if ((i3 & 2) != 0) {
            i2 = homeVideosEntity.firstShow;
        }
        if ((i3 & 4) != 0) {
            pageVideosEntity = homeVideosEntity.recContent;
        }
        if ((i3 & 8) != 0) {
            list = homeVideosEntity.topContent;
        }
        return homeVideosEntity.copy(i, i2, pageVideosEntity, list);
    }

    public final int component1() {
        return this.adSiteLimit;
    }

    public final int component2() {
        return this.firstShow;
    }

    public final PageVideosEntity component3() {
        return this.recContent;
    }

    public final List<Vod> component4() {
        return this.topContent;
    }

    public final HomeVideosEntity copy(int i, int i2, PageVideosEntity pageVideosEntity, List<Vod> list) {
        C1907tw.OooO0o0(pageVideosEntity, "recContent");
        C1907tw.OooO0o0(list, "topContent");
        return new HomeVideosEntity(i, i2, pageVideosEntity, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeVideosEntity)) {
            return false;
        }
        HomeVideosEntity homeVideosEntity = (HomeVideosEntity) obj;
        return this.adSiteLimit == homeVideosEntity.adSiteLimit && this.firstShow == homeVideosEntity.firstShow && C1907tw.OooO00o(this.recContent, homeVideosEntity.recContent) && C1907tw.OooO00o(this.topContent, homeVideosEntity.topContent);
    }

    public final int getAdSiteLimit() {
        return this.adSiteLimit;
    }

    public final int getFirstShow() {
        return this.firstShow;
    }

    public final PageVideosEntity getRecContent() {
        return this.recContent;
    }

    public final List<Vod> getTopContent() {
        return this.topContent;
    }

    public int hashCode() {
        int i = ((this.adSiteLimit * 31) + this.firstShow) * 31;
        PageVideosEntity pageVideosEntity = this.recContent;
        int i2 = 0;
        int hashCode = (i + (pageVideosEntity != null ? pageVideosEntity.hashCode() : 0)) * 31;
        List<Vod> list = this.topContent;
        if (list != null) {
            i2 = list.hashCode();
        }
        return hashCode + i2;
    }

    public String toString() {
        return "HomeVideosEntity(adSiteLimit=" + this.adSiteLimit + ", firstShow=" + this.firstShow + ", recContent=" + this.recContent + ", topContent=" + this.topContent + ")";
    }
}
