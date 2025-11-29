package com.hex.wanshiwu.v2.nidongde.lsj.api.model.request;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJFetchCategoryVideosRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.request.LSJFetchCategoryVideosRequest */
/* loaded from: classes2.dex */
public final class LSJFetchCategoryVideosRequest {
    public final int choiceId;
    public final int choiceSort;
    public final int hotspotId;
    public final int hotspotSort;
    public final int pageSize;
    @NotNull
    public final List<Integer> videoIds;

    public LSJFetchCategoryVideosRequest(int i, int i2, int i3, int i4, int i5, @NotNull List<Integer> videoIds) {
        Intrinsics.m3923c(videoIds, "videoIds");
        this.choiceId = i;
        this.choiceSort = i2;
        this.hotspotId = i3;
        this.hotspotSort = i4;
        this.pageSize = i5;
        this.videoIds = videoIds;
    }

    public static /* synthetic */ LSJFetchCategoryVideosRequest copy$default(LSJFetchCategoryVideosRequest lSJFetchCategoryVideosRequest, int i, int i2, int i3, int i4, int i5, List list, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = lSJFetchCategoryVideosRequest.choiceId;
        }
        if ((i6 & 2) != 0) {
            i2 = lSJFetchCategoryVideosRequest.choiceSort;
        }
        int i7 = i2;
        if ((i6 & 4) != 0) {
            i3 = lSJFetchCategoryVideosRequest.hotspotId;
        }
        int i8 = i3;
        if ((i6 & 8) != 0) {
            i4 = lSJFetchCategoryVideosRequest.hotspotSort;
        }
        int i9 = i4;
        if ((i6 & 16) != 0) {
            i5 = lSJFetchCategoryVideosRequest.pageSize;
        }
        int i10 = i5;
        List<Integer> list2 = list;
        if ((i6 & 32) != 0) {
            list2 = lSJFetchCategoryVideosRequest.videoIds;
        }
        return lSJFetchCategoryVideosRequest.copy(i, i7, i8, i9, i10, list2);
    }

    public final int component1() {
        return this.choiceId;
    }

    public final int component2() {
        return this.choiceSort;
    }

    public final int component3() {
        return this.hotspotId;
    }

    public final int component4() {
        return this.hotspotSort;
    }

    public final int component5() {
        return this.pageSize;
    }

    @NotNull
    public final List<Integer> component6() {
        return this.videoIds;
    }

    @NotNull
    public final LSJFetchCategoryVideosRequest copy(int i, int i2, int i3, int i4, int i5, @NotNull List<Integer> videoIds) {
        Intrinsics.m3923c(videoIds, "videoIds");
        return new LSJFetchCategoryVideosRequest(i, i2, i3, i4, i5, videoIds);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJFetchCategoryVideosRequest)) {
            return false;
        }
        LSJFetchCategoryVideosRequest lSJFetchCategoryVideosRequest = (LSJFetchCategoryVideosRequest) obj;
        return this.choiceId == lSJFetchCategoryVideosRequest.choiceId && this.choiceSort == lSJFetchCategoryVideosRequest.choiceSort && this.hotspotId == lSJFetchCategoryVideosRequest.hotspotId && this.hotspotSort == lSJFetchCategoryVideosRequest.hotspotSort && this.pageSize == lSJFetchCategoryVideosRequest.pageSize && Intrinsics.m3933a(this.videoIds, lSJFetchCategoryVideosRequest.videoIds);
    }

    public final int getChoiceId() {
        return this.choiceId;
    }

    public final int getChoiceSort() {
        return this.choiceSort;
    }

    public final int getHotspotId() {
        return this.hotspotId;
    }

    public final int getHotspotSort() {
        return this.hotspotSort;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final List<Integer> getVideoIds() {
        return this.videoIds;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        hashCode = Integer.valueOf(this.choiceId).hashCode();
        hashCode2 = Integer.valueOf(this.choiceSort).hashCode();
        hashCode3 = Integer.valueOf(this.hotspotId).hashCode();
        hashCode4 = Integer.valueOf(this.hotspotSort).hashCode();
        hashCode5 = Integer.valueOf(this.pageSize).hashCode();
        return (((((((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4) * 31) + hashCode5) * 31) + this.videoIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJFetchCategoryVideosRequest(choiceId=" + this.choiceId + ", choiceSort=" + this.choiceSort + ", hotspotId=" + this.hotspotId + ", hotspotSort=" + this.hotspotSort + ", pageSize=" + this.pageSize + ", videoIds=" + this.videoIds + ')';
    }
}
