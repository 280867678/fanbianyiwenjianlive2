package com.qq.ssw.v2.nidongde.avfan.api.model.request;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: AVFFetchCategoryVideoRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.request.AVFFetchCategoryVideoRequest */
/* loaded from: classes.dex */
public final class AVFFetchCategoryVideoRequest {
    private final int classifyId;
    private final int lastId;
    private final int pageSize;
    private final int sortBy;
    private final List<Integer> tags;

    public AVFFetchCategoryVideoRequest(int i, int i2, int i3, int i4, List<Integer> list) {
        C5964j.m2153e(list, "tags");
        this.classifyId = i;
        this.lastId = i2;
        this.pageSize = i3;
        this.sortBy = i4;
        this.tags = list;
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

    public final List<Integer> component5() {
        return this.tags;
    }

    public final AVFFetchCategoryVideoRequest copy(int i, int i2, int i3, int i4, List<Integer> list) {
        C5964j.m2153e(list, "tags");
        return new AVFFetchCategoryVideoRequest(i, i2, i3, i4, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AVFFetchCategoryVideoRequest)) {
            return false;
        }
        AVFFetchCategoryVideoRequest aVFFetchCategoryVideoRequest = (AVFFetchCategoryVideoRequest) obj;
        return this.classifyId == aVFFetchCategoryVideoRequest.classifyId && this.lastId == aVFFetchCategoryVideoRequest.lastId && this.pageSize == aVFFetchCategoryVideoRequest.pageSize && this.sortBy == aVFFetchCategoryVideoRequest.sortBy && C5964j.m2157a(this.tags, aVFFetchCategoryVideoRequest.tags);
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

    public final List<Integer> getTags() {
        return this.tags;
    }

    public int hashCode() {
        return this.tags.hashCode() + outline.m3637b(this.sortBy, outline.m3637b(this.pageSize, outline.m3637b(this.lastId, Integer.hashCode(this.classifyId) * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("AVFFetchCategoryVideoRequest(classifyId=");
        T.append(this.classifyId);
        T.append(", lastId=");
        T.append(this.lastId);
        T.append(", pageSize=");
        T.append(this.pageSize);
        T.append(", sortBy=");
        T.append(this.sortBy);
        T.append(", tags=");
        return outline.m3651O(T, this.tags, ')');
    }

    public /* synthetic */ AVFFetchCategoryVideoRequest(int i, int i2, int i3, int i4, List list, int i5, DefaultConstructorMarker fVar) {
        this(i, i2, (i5 & 4) != 0 ? 20 : i3, (i5 & 8) != 0 ? 1 : i4, list);
    }
}
