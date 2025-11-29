package com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: NMRelevantVideoRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.api.model.request.NMRelevantVideoRequest */
/* loaded from: classes2.dex */
public final class NMRelevantVideoRequest {
    @NotNull

    /* renamed from: id */
    public final String f31054id;
    public final int page;
    public final int pageSize;

    public NMRelevantVideoRequest(@NotNull String id, int i, int i2) {
        Intrinsics.m3923c(id, "id");
        this.f31054id = id;
        this.page = i;
        this.pageSize = i2;
    }

    public static /* synthetic */ NMRelevantVideoRequest copy$default(NMRelevantVideoRequest nMRelevantVideoRequest, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = nMRelevantVideoRequest.f31054id;
        }
        if ((i3 & 2) != 0) {
            i = nMRelevantVideoRequest.page;
        }
        if ((i3 & 4) != 0) {
            i2 = nMRelevantVideoRequest.pageSize;
        }
        return nMRelevantVideoRequest.copy(str, i, i2);
    }

    @NotNull
    public final String component1() {
        return this.f31054id;
    }

    public final int component2() {
        return this.page;
    }

    public final int component3() {
        return this.pageSize;
    }

    @NotNull
    public final NMRelevantVideoRequest copy(@NotNull String id, int i, int i2) {
        Intrinsics.m3923c(id, "id");
        return new NMRelevantVideoRequest(id, i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NMRelevantVideoRequest)) {
            return false;
        }
        NMRelevantVideoRequest nMRelevantVideoRequest = (NMRelevantVideoRequest) obj;
        return Intrinsics.m3933a((Object) this.f31054id, (Object) nMRelevantVideoRequest.f31054id) && this.page == nMRelevantVideoRequest.page && this.pageSize == nMRelevantVideoRequest.pageSize;
    }

    @NotNull
    public final String getId() {
        return this.f31054id;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.page).hashCode();
        hashCode2 = Integer.valueOf(this.pageSize).hashCode();
        return (((this.f31054id.hashCode() * 31) + hashCode) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "NMRelevantVideoRequest(id=" + this.f31054id + ", page=" + this.page + ", pageSize=" + this.pageSize + ')';
    }
}
