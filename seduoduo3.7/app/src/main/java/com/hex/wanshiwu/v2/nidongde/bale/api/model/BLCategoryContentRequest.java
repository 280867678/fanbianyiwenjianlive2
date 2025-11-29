package com.hex.wanshiwu.v2.nidongde.bale.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BLCategoryContentRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.api.model.BLCategoryContentRequest */
/* loaded from: classes2.dex */
public final class BLCategoryContentRequest {
    @NotNull
    public final String sortId;
    @NotNull
    public final String tagId;

    public BLCategoryContentRequest(@NotNull String sortId, @NotNull String tagId) {
        Intrinsics.m3923c(sortId, "sortId");
        Intrinsics.m3923c(tagId, "tagId");
        this.sortId = sortId;
        this.tagId = tagId;
    }

    public static /* synthetic */ BLCategoryContentRequest copy$default(BLCategoryContentRequest bLCategoryContentRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bLCategoryContentRequest.sortId;
        }
        if ((i & 2) != 0) {
            str2 = bLCategoryContentRequest.tagId;
        }
        return bLCategoryContentRequest.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.sortId;
    }

    @NotNull
    public final String component2() {
        return this.tagId;
    }

    @NotNull
    public final BLCategoryContentRequest copy(@NotNull String sortId, @NotNull String tagId) {
        Intrinsics.m3923c(sortId, "sortId");
        Intrinsics.m3923c(tagId, "tagId");
        return new BLCategoryContentRequest(sortId, tagId);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BLCategoryContentRequest)) {
            return false;
        }
        BLCategoryContentRequest bLCategoryContentRequest = (BLCategoryContentRequest) obj;
        return Intrinsics.m3933a((Object) this.sortId, (Object) bLCategoryContentRequest.sortId) && Intrinsics.m3933a((Object) this.tagId, (Object) bLCategoryContentRequest.tagId);
    }

    @NotNull
    public final String getSortId() {
        return this.sortId;
    }

    @NotNull
    public final String getTagId() {
        return this.tagId;
    }

    public int hashCode() {
        return (this.sortId.hashCode() * 31) + this.tagId.hashCode();
    }

    @NotNull
    public String toString() {
        return "BLCategoryContentRequest(sortId=" + this.sortId + ", tagId=" + this.tagId + ')';
    }
}
