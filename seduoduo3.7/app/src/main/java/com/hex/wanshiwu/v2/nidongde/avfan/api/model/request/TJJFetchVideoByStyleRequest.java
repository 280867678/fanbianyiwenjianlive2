package com.hex.wanshiwu.v2.nidongde.avfan.api.model.request;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TJJFetchVideoByStyleRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.request.TJJFetchVideoByStyleRequest */
/* loaded from: classes2.dex */
public final class TJJFetchVideoByStyleRequest {
    public final int page;
    public final int pageSize;
    public final int sortBy;
    @NotNull
    public final List<String> tagsTitles;

    public TJJFetchVideoByStyleRequest(int i, int i2, int i3, @NotNull List<String> tagsTitles) {
        Intrinsics.m3923c(tagsTitles, "tagsTitles");
        this.page = i;
        this.pageSize = i2;
        this.sortBy = i3;
        this.tagsTitles = tagsTitles;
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

    @NotNull
    public final List<String> component4() {
        return this.tagsTitles;
    }

    @NotNull
    public final TJJFetchVideoByStyleRequest copy(int i, int i2, int i3, @NotNull List<String> tagsTitles) {
        Intrinsics.m3923c(tagsTitles, "tagsTitles");
        return new TJJFetchVideoByStyleRequest(i, i2, i3, tagsTitles);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TJJFetchVideoByStyleRequest)) {
            return false;
        }
        TJJFetchVideoByStyleRequest tJJFetchVideoByStyleRequest = (TJJFetchVideoByStyleRequest) obj;
        return this.page == tJJFetchVideoByStyleRequest.page && this.pageSize == tJJFetchVideoByStyleRequest.pageSize && this.sortBy == tJJFetchVideoByStyleRequest.sortBy && Intrinsics.m3933a(this.tagsTitles, tJJFetchVideoByStyleRequest.tagsTitles);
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

    @NotNull
    public final List<String> getTagsTitles() {
        return this.tagsTitles;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.page).hashCode();
        hashCode2 = Integer.valueOf(this.pageSize).hashCode();
        hashCode3 = Integer.valueOf(this.sortBy).hashCode();
        return (((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + this.tagsTitles.hashCode();
    }

    @NotNull
    public String toString() {
        return "TJJFetchVideoByStyleRequest(page=" + this.page + ", pageSize=" + this.pageSize + ", sortBy=" + this.sortBy + ", tagsTitles=" + this.tagsTitles + ')';
    }

    public /* synthetic */ TJJFetchVideoByStyleRequest(int i, int i2, int i3, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i4 & 2) != 0 ? 20 : i2, (i4 & 4) != 0 ? 1 : i3, list);
    }
}
