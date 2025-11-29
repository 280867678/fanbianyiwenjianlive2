package com.qq.ssw.v2.nidongde.avfan.api.model.request;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: TJJFetchVideoByStyleRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.request.TJJFetchVideoByStyleRequest */
/* loaded from: classes.dex */
public final class TJJFetchVideoByStyleRequest {
    private final int page;
    private final int pageSize;
    private final int sortBy;
    private final List<String> tagsTitles;

    public TJJFetchVideoByStyleRequest(int i, int i2, int i3, List<String> list) {
        C5964j.m2153e(list, "tagsTitles");
        this.page = i;
        this.pageSize = i2;
        this.sortBy = i3;
        this.tagsTitles = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TJJFetchVideoByStyleRequest copy$default(TJJFetchVideoByStyleRequest tJJFetchVideoByStyleRequest, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = tJJFetchVideoByStyleRequest.page;
        }
        if ((i4 & 2) != 0) {
            i2 = tJJFetchVideoByStyleRequest.pageSize;
        }
        if ((i4 & 4) != 0) {
            i3 = tJJFetchVideoByStyleRequest.sortBy;
        }
        if ((i4 & 8) != 0) {
            list = tJJFetchVideoByStyleRequest.tagsTitles;
        }
        return tJJFetchVideoByStyleRequest.copy(i, i2, i3, list);
    }

    public final int component1() {
        return this.page;
    }

    public final int component2() {
        return this.pageSize;
    }

    public final int component3() {
        return this.sortBy;
    }

    public final List<String> component4() {
        return this.tagsTitles;
    }

    public final TJJFetchVideoByStyleRequest copy(int i, int i2, int i3, List<String> list) {
        C5964j.m2153e(list, "tagsTitles");
        return new TJJFetchVideoByStyleRequest(i, i2, i3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TJJFetchVideoByStyleRequest)) {
            return false;
        }
        TJJFetchVideoByStyleRequest tJJFetchVideoByStyleRequest = (TJJFetchVideoByStyleRequest) obj;
        return this.page == tJJFetchVideoByStyleRequest.page && this.pageSize == tJJFetchVideoByStyleRequest.pageSize && this.sortBy == tJJFetchVideoByStyleRequest.sortBy && C5964j.m2157a(this.tagsTitles, tJJFetchVideoByStyleRequest.tagsTitles);
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final int getSortBy() {
        return this.sortBy;
    }

    public final List<String> getTagsTitles() {
        return this.tagsTitles;
    }

    public int hashCode() {
        return this.tagsTitles.hashCode() + outline.m3637b(this.sortBy, outline.m3637b(this.pageSize, Integer.hashCode(this.page) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TJJFetchVideoByStyleRequest(page=");
        T.append(this.page);
        T.append(", pageSize=");
        T.append(this.pageSize);
        T.append(", sortBy=");
        T.append(this.sortBy);
        T.append(", tagsTitles=");
        return outline.m3651O(T, this.tagsTitles, ')');
    }

    public /* synthetic */ TJJFetchVideoByStyleRequest(int i, int i2, int i3, List list, int i4, DefaultConstructorMarker fVar) {
        this(i, (i4 & 2) != 0 ? 20 : i2, (i4 & 4) != 0 ? 1 : i3, list);
    }
}
