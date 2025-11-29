package com.qq.ssw.v2.nidongde.ningmeng.api.model.request;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: NMRequestVideoByLabel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMRequestVideoByLabel */
/* loaded from: classes.dex */
public final class NMRequestVideoByLabel {
    private final boolean isAsc;
    private final int page;
    private final int pageSize;
    private final String sortName;
    private final List<Integer> videoLabelIds;

    public NMRequestVideoByLabel(boolean z, int i, int i2, String str, List<Integer> list) {
        C5964j.m2153e(str, "sortName");
        C5964j.m2153e(list, "videoLabelIds");
        this.isAsc = z;
        this.page = i;
        this.pageSize = i2;
        this.sortName = str;
        this.videoLabelIds = list;
    }

    public static /* synthetic */ NMRequestVideoByLabel copy$default(NMRequestVideoByLabel nMRequestVideoByLabel, boolean z, int i, int i2, String str, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = nMRequestVideoByLabel.isAsc;
        }
        if ((i3 & 2) != 0) {
            i = nMRequestVideoByLabel.page;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            i2 = nMRequestVideoByLabel.pageSize;
        }
        int i5 = i2;
        if ((i3 & 8) != 0) {
            str = nMRequestVideoByLabel.sortName;
        }
        String str2 = str;
        List<Integer> list2 = list;
        if ((i3 & 16) != 0) {
            list2 = nMRequestVideoByLabel.videoLabelIds;
        }
        return nMRequestVideoByLabel.copy(z, i4, i5, str2, list2);
    }

    public final boolean component1() {
        return this.isAsc;
    }

    public final int component2() {
        return this.page;
    }

    public final int component3() {
        return this.pageSize;
    }

    public final String component4() {
        return this.sortName;
    }

    public final List<Integer> component5() {
        return this.videoLabelIds;
    }

    public final NMRequestVideoByLabel copy(boolean z, int i, int i2, String str, List<Integer> list) {
        C5964j.m2153e(str, "sortName");
        C5964j.m2153e(list, "videoLabelIds");
        return new NMRequestVideoByLabel(z, i, i2, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NMRequestVideoByLabel)) {
            return false;
        }
        NMRequestVideoByLabel nMRequestVideoByLabel = (NMRequestVideoByLabel) obj;
        return this.isAsc == nMRequestVideoByLabel.isAsc && this.page == nMRequestVideoByLabel.page && this.pageSize == nMRequestVideoByLabel.pageSize && C5964j.m2157a(this.sortName, nMRequestVideoByLabel.sortName) && C5964j.m2157a(this.videoLabelIds, nMRequestVideoByLabel.videoLabelIds);
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final String getSortName() {
        return this.sortName;
    }

    public final List<Integer> getVideoLabelIds() {
        return this.videoLabelIds;
    }

    public int hashCode() {
        boolean z = this.isAsc;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return this.videoLabelIds.hashCode() + outline.m3647S(this.sortName, outline.m3637b(this.pageSize, outline.m3637b(this.page, i * 31, 31), 31), 31);
    }

    public final boolean isAsc() {
        return this.isAsc;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NMRequestVideoByLabel(isAsc=");
        T.append(this.isAsc);
        T.append(", page=");
        T.append(this.page);
        T.append(", pageSize=");
        T.append(this.pageSize);
        T.append(", sortName=");
        T.append(this.sortName);
        T.append(", videoLabelIds=");
        return outline.m3651O(T, this.videoLabelIds, ')');
    }

    public /* synthetic */ NMRequestVideoByLabel(boolean z, int i, int i2, String str, List list, int i3, DefaultConstructorMarker fVar) {
        this((i3 & 1) != 0 ? false : z, i, (i3 & 4) != 0 ? 10 : i2, (i3 & 8) != 0 ? "v_create_date" : str, list);
    }
}
