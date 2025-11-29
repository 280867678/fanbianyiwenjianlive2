package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NMRequestChannelVideosModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMRequestChannelVideosModel */
/* loaded from: classes2.dex */
public final class NMRequestChannelVideosModel {
    public final boolean isAsc;
    public final int page;
    public final int pageSize;
    @NotNull
    public final String sortName;
    public final int videoChannelId;

    public NMRequestChannelVideosModel(int i, boolean z, int i2, @NotNull String sortName, int i3) {
        Intrinsics.m3923c(sortName, "sortName");
        this.videoChannelId = i;
        this.isAsc = z;
        this.page = i2;
        this.sortName = sortName;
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

    @NotNull
    public final String component4() {
        return this.sortName;
    }

    public final int component5() {
        return this.pageSize;
    }

    @NotNull
    public final NMRequestChannelVideosModel copy(int i, boolean z, int i2, @NotNull String sortName, int i3) {
        Intrinsics.m3923c(sortName, "sortName");
        return new NMRequestChannelVideosModel(i, z, i2, sortName, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NMRequestChannelVideosModel)) {
            return false;
        }
        NMRequestChannelVideosModel nMRequestChannelVideosModel = (NMRequestChannelVideosModel) obj;
        return this.videoChannelId == nMRequestChannelVideosModel.videoChannelId && this.isAsc == nMRequestChannelVideosModel.isAsc && this.page == nMRequestChannelVideosModel.page && Intrinsics.m3933a((Object) this.sortName, (Object) nMRequestChannelVideosModel.sortName) && this.pageSize == nMRequestChannelVideosModel.pageSize;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final String getSortName() {
        return this.sortName;
    }

    public final int getVideoChannelId() {
        return this.videoChannelId;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.videoChannelId).hashCode();
        int i = hashCode * 31;
        boolean z = this.isAsc;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        hashCode2 = Integer.valueOf(this.page).hashCode();
        hashCode3 = Integer.valueOf(this.pageSize).hashCode();
        return ((((((i + i2) * 31) + hashCode2) * 31) + this.sortName.hashCode()) * 31) + hashCode3;
    }

    public final boolean isAsc() {
        return this.isAsc;
    }

    @NotNull
    public String toString() {
        return "NMRequestChannelVideosModel(videoChannelId=" + this.videoChannelId + ", isAsc=" + this.isAsc + ", page=" + this.page + ", sortName=" + this.sortName + ", pageSize=" + this.pageSize + ')';
    }

    public /* synthetic */ NMRequestChannelVideosModel(int i, boolean z, int i2, String str, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i4 & 2) != 0 ? true : z, i2, (i4 & 8) != 0 ? "v_time_len" : str, (i4 & 16) != 0 ? 10 : i3);
    }
}
