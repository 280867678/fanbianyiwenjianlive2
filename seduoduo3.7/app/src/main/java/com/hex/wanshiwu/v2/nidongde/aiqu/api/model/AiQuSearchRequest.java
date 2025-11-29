package com.hex.wanshiwu.v2.nidongde.aiqu.api.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AiQuSearchRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuSearchRequest */
/* loaded from: classes2.dex */
public final class AiQuSearchRequest {
    @NotNull
    public final String keywords;
    public final int pageNo;
    public final int pageSize;
    @NotNull
    public final String tagId;

    public AiQuSearchRequest(@NotNull String keywords, int i, @NotNull String tagId, int i2) {
        Intrinsics.m3923c(keywords, "keywords");
        Intrinsics.m3923c(tagId, "tagId");
        this.keywords = keywords;
        this.pageNo = i;
        this.tagId = tagId;
        this.pageSize = i2;
    }

    public static /* synthetic */ AiQuSearchRequest copy$default(AiQuSearchRequest aiQuSearchRequest, String str, int i, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = aiQuSearchRequest.keywords;
        }
        if ((i3 & 2) != 0) {
            i = aiQuSearchRequest.pageNo;
        }
        if ((i3 & 4) != 0) {
            str2 = aiQuSearchRequest.tagId;
        }
        if ((i3 & 8) != 0) {
            i2 = aiQuSearchRequest.pageSize;
        }
        return aiQuSearchRequest.copy(str, i, str2, i2);
    }

    @NotNull
    public final String component1() {
        return this.keywords;
    }

    public final int component2() {
        return this.pageNo;
    }

    @NotNull
    public final String component3() {
        return this.tagId;
    }

    public final int component4() {
        return this.pageSize;
    }

    @NotNull
    public final AiQuSearchRequest copy(@NotNull String keywords, int i, @NotNull String tagId, int i2) {
        Intrinsics.m3923c(keywords, "keywords");
        Intrinsics.m3923c(tagId, "tagId");
        return new AiQuSearchRequest(keywords, i, tagId, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiQuSearchRequest)) {
            return false;
        }
        AiQuSearchRequest aiQuSearchRequest = (AiQuSearchRequest) obj;
        return Intrinsics.m3933a((Object) this.keywords, (Object) aiQuSearchRequest.keywords) && this.pageNo == aiQuSearchRequest.pageNo && Intrinsics.m3933a((Object) this.tagId, (Object) aiQuSearchRequest.tagId) && this.pageSize == aiQuSearchRequest.pageSize;
    }

    @NotNull
    public final String getKeywords() {
        return this.keywords;
    }

    public final int getPageNo() {
        return this.pageNo;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final String getTagId() {
        return this.tagId;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.pageNo).hashCode();
        hashCode2 = Integer.valueOf(this.pageSize).hashCode();
        return (((((this.keywords.hashCode() * 31) + hashCode) * 31) + this.tagId.hashCode()) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "AiQuSearchRequest(keywords=" + this.keywords + ", pageNo=" + this.pageNo + ", tagId=" + this.tagId + ", pageSize=" + this.pageSize + ')';
    }

    public /* synthetic */ AiQuSearchRequest(String str, int i, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? 20 : i2);
    }
}
