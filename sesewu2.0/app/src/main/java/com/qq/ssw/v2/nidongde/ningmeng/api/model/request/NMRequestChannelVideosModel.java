package com.qq.ssw.v2.nidongde.ningmeng.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: NMRequestChannelVideosModel.kt */
/* renamed from: com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMRequestChannelVideosModel */
/* loaded from: classes.dex */
public final class NMRequestChannelVideosModel {
    private final boolean isAsc;
    private final int page;
    private final int pageSize;
    private final String sortName;
    private final int videoChannelId;

    public NMRequestChannelVideosModel(int i, boolean z, int i2, String str, int i3) {
        C5964j.m2153e(str, "sortName");
        this.videoChannelId = i;
        this.isAsc = z;
        this.page = i2;
        this.sortName = str;
        this.pageSize = i3;
    }

    public static /* synthetic */ NMRequestChannelVideosModel copy$default(NMRequestChannelVideosModel nMRequestChannelVideosModel, int i, boolean z, int i2, String str, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = nMRequestChannelVideosModel.videoChannelId;
        }
        if ((i4 & 2) != 0) {
            z = nMRequestChannelVideosModel.isAsc;
        }
        boolean z2 = z;
        if ((i4 & 4) != 0) {
            i2 = nMRequestChannelVideosModel.page;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            str = nMRequestChannelVideosModel.sortName;
        }
        String str2 = str;
        if ((i4 & 16) != 0) {
            i3 = nMRequestChannelVideosModel.pageSize;
        }
        return nMRequestChannelVideosModel.copy(i, z2, i5, str2, i3);
    }

    public final int component1() {
        return this.videoChannelId;
    }

    public final boolean component2() {
        return this.isAsc;
    }

    public final int component3() {
        return this.page;
    }

    public final String component4() {
        return this.sortName;
    }

    public final int component5() {
        return this.pageSize;
    }

    public final NMRequestChannelVideosModel copy(int i, boolean z, int i2, String str, int i3) {
        C5964j.m2153e(str, "sortName");
        return new NMRequestChannelVideosModel(i, z, i2, str, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NMRequestChannelVideosModel)) {
            return false;
        }
        NMRequestChannelVideosModel nMRequestChannelVideosModel = (NMRequestChannelVideosModel) obj;
        return this.videoChannelId == nMRequestChannelVideosModel.videoChannelId && this.isAsc == nMRequestChannelVideosModel.isAsc && this.page == nMRequestChannelVideosModel.page && C5964j.m2157a(this.sortName, nMRequestChannelVideosModel.sortName) && this.pageSize == nMRequestChannelVideosModel.pageSize;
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

    public final int getVideoChannelId() {
        return this.videoChannelId;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.videoChannelId) * 31;
        boolean z = this.isAsc;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        return Integer.hashCode(this.pageSize) + outline.m3647S(this.sortName, outline.m3637b(this.page, (hashCode + i) * 31, 31), 31);
    }

    public final boolean isAsc() {
        return this.isAsc;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("NMRequestChannelVideosModel(videoChannelId=");
        T.append(this.videoChannelId);
        T.append(", isAsc=");
        T.append(this.isAsc);
        T.append(", page=");
        T.append(this.page);
        T.append(", sortName=");
        T.append(this.sortName);
        T.append(", pageSize=");
        return outline.m3658H(T, this.pageSize, ')');
    }

    public /* synthetic */ NMRequestChannelVideosModel(int i, boolean z, int i2, String str, int i3, int i4, DefaultConstructorMarker fVar) {
        this(i, (i4 & 2) != 0 ? true : z, i2, (i4 & 8) != 0 ? "v_time_len" : str, (i4 & 16) != 0 ? 10 : i3);
    }
}
