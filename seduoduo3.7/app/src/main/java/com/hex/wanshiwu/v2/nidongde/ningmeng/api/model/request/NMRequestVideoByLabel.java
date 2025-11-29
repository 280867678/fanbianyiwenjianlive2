package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NMRequestVideoByLabel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMRequestVideoByLabel */
/* loaded from: classes2.dex */
public final class NMRequestVideoByLabel {
    public final boolean isAsc;
    public final int page;
    public final int pageSize;
    @NotNull
    public final String sortName;
    @NotNull
    public final List<Integer> videoLabelIds;

    public NMRequestVideoByLabel(boolean z, int i, int i2, @NotNull String sortName, @NotNull List<Integer> videoLabelIds) {
        Intrinsics.m3923c(sortName, "sortName");
        Intrinsics.m3923c(videoLabelIds, "videoLabelIds");
        this.isAsc = z;
        this.page = i;
        this.pageSize = i2;
        this.sortName = sortName;
        this.videoLabelIds = videoLabelIds;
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

    @NotNull
    public final String component4() {
        return this.sortName;
    }

    @NotNull
    public final List<Integer> component5() {
        return this.videoLabelIds;
    }

    @NotNull
    public final NMRequestVideoByLabel copy(boolean z, int i, int i2, @NotNull String sortName, @NotNull List<Integer> videoLabelIds) {
        Intrinsics.m3923c(sortName, "sortName");
        Intrinsics.m3923c(videoLabelIds, "videoLabelIds");
        return new NMRequestVideoByLabel(z, i, i2, sortName, videoLabelIds);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NMRequestVideoByLabel)) {
            return false;
        }
        NMRequestVideoByLabel nMRequestVideoByLabel = (NMRequestVideoByLabel) obj;
        return this.isAsc == nMRequestVideoByLabel.isAsc && this.page == nMRequestVideoByLabel.page && this.pageSize == nMRequestVideoByLabel.pageSize && Intrinsics.m3933a((Object) this.sortName, (Object) nMRequestVideoByLabel.sortName) && Intrinsics.m3933a(this.videoLabelIds, nMRequestVideoByLabel.videoLabelIds);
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

    @NotNull
    public final List<Integer> getVideoLabelIds() {
        return this.videoLabelIds;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        boolean z = this.isAsc;
        if (z) {
            z = true;
        }
        int i = z ? 1 : 0;
        int i2 = z ? 1 : 0;
        hashCode = Integer.valueOf(this.page).hashCode();
        hashCode2 = Integer.valueOf(this.pageSize).hashCode();
        return (((((((i * 31) + hashCode) * 31) + hashCode2) * 31) + this.sortName.hashCode()) * 31) + this.videoLabelIds.hashCode();
    }

    public final boolean isAsc() {
        return this.isAsc;
    }

    @NotNull
    public String toString() {
        return "NMRequestVideoByLabel(isAsc=" + this.isAsc + ", page=" + this.page + ", pageSize=" + this.pageSize + ", sortName=" + this.sortName + ", videoLabelIds=" + this.videoLabelIds + ')';
    }

    public /* synthetic */ NMRequestVideoByLabel(boolean z, int i, int i2, String str, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, i, (i3 & 4) != 0 ? 10 : i2, (i3 & 8) != 0 ? "v_create_date" : str, list);
    }
}
