package com.hex.wanshiwu.v2.nidongde.avfan.api.model.request;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AVFFetchCategoryVideoRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.request.AVFFetchCategoryVideoRequest */
/* loaded from: classes2.dex */
public final class AVFFetchCategoryVideoRequest {
    public final int classifyId;
    public final int lastId;
    public final int pageSize;
    public final int sortBy;
    @NotNull
    public final List<Integer> tags;

    public AVFFetchCategoryVideoRequest(int i, int i2, int i3, int i4, @NotNull List<Integer> tags) {
        Intrinsics.m3923c(tags, "tags");
        this.classifyId = i;
        this.lastId = i2;
        this.pageSize = i3;
        this.sortBy = i4;
        this.tags = tags;
    }

    public static /* synthetic */ AVFFetchCategoryVideoRequest copy$default(AVFFetchCategoryVideoRequest aVFFetchCategoryVideoRequest, int i, int i2, int i3, int i4, List list, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = aVFFetchCategoryVideoRequest.classifyId;
        }
        if ((i5 & 2) != 0) {
            i2 = aVFFetchCategoryVideoRequest.lastId;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            i3 = aVFFetchCategoryVideoRequest.pageSize;
        }
        int i7 = i3;
        if ((i5 & 8) != 0) {
            i4 = aVFFetchCategoryVideoRequest.sortBy;
        }
        int i8 = i4;
        List<Integer> list2 = list;
        if ((i5 & 16) != 0) {
            list2 = aVFFetchCategoryVideoRequest.tags;
        }
        return aVFFetchCategoryVideoRequest.copy(i, i6, i7, i8, list2);
    }

    public final int component1() {
        return this.classifyId;
    }

    public final int component2() {
        return this.lastId;
    }

    public final int component3() {
        return this.pageSize;
    }

    public final int component4() {
        return this.sortBy;
    }

    @NotNull
    public final List<Integer> component5() {
        return this.tags;
    }

    @NotNull
    public final AVFFetchCategoryVideoRequest copy(int i, int i2, int i3, int i4, @NotNull List<Integer> tags) {
        Intrinsics.m3923c(tags, "tags");
        return new AVFFetchCategoryVideoRequest(i, i2, i3, i4, tags);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVFFetchCategoryVideoRequest)) {
            return false;
        }
        AVFFetchCategoryVideoRequest aVFFetchCategoryVideoRequest = (AVFFetchCategoryVideoRequest) obj;
        return this.classifyId == aVFFetchCategoryVideoRequest.classifyId && this.lastId == aVFFetchCategoryVideoRequest.lastId && this.pageSize == aVFFetchCategoryVideoRequest.pageSize && this.sortBy == aVFFetchCategoryVideoRequest.sortBy && Intrinsics.m3933a(this.tags, aVFFetchCategoryVideoRequest.tags);
    }

    public final int getClassifyId() {
        return this.classifyId;
    }

    public final int getLastId() {
        return this.lastId;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final int getSortBy() {
        return this.sortBy;
    }

    @NotNull
    public final List<Integer> getTags() {
        return this.tags;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        hashCode = Integer.valueOf(this.classifyId).hashCode();
        hashCode2 = Integer.valueOf(this.lastId).hashCode();
        hashCode3 = Integer.valueOf(this.pageSize).hashCode();
        hashCode4 = Integer.valueOf(this.sortBy).hashCode();
        return (((((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4) * 31) + this.tags.hashCode();
    }

    @NotNull
    public String toString() {
        return "AVFFetchCategoryVideoRequest(classifyId=" + this.classifyId + ", lastId=" + this.lastId + ", pageSize=" + this.pageSize + ", sortBy=" + this.sortBy + ", tags=" + this.tags + ')';
    }

    public /* synthetic */ AVFFetchCategoryVideoRequest(int i, int i2, int i3, int i4, List list, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i5 & 4) != 0 ? 20 : i3, (i5 & 8) != 0 ? 1 : i4, list);
    }
}
