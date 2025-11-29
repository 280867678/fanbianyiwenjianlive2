package com.hex.wanshiwu.v2.nidongde.lsj.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LSJCommonVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.api.model.response.LSJCommonVideosResponse */
/* loaded from: classes2.dex */
public final class LSJCommonVideosResponse {
    @NotNull
    public final String domain;
    @NotNull
    public final List<LSJVideo> list;

    public LSJCommonVideosResponse(@NotNull String domain, @NotNull List<LSJVideo> list) {
        Intrinsics.m3923c(domain, "domain");
        Intrinsics.m3923c(list, "list");
        this.domain = domain;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LSJCommonVideosResponse copy$default(LSJCommonVideosResponse lSJCommonVideosResponse, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lSJCommonVideosResponse.domain;
        }
        if ((i & 2) != 0) {
            list = lSJCommonVideosResponse.list;
        }
        return lSJCommonVideosResponse.copy(str, list);
    }

    @NotNull
    public final String component1() {
        return this.domain;
    }

    @NotNull
    public final List<LSJVideo> component2() {
        return this.list;
    }

    @NotNull
    public final LSJCommonVideosResponse copy(@NotNull String domain, @NotNull List<LSJVideo> list) {
        Intrinsics.m3923c(domain, "domain");
        Intrinsics.m3923c(list, "list");
        return new LSJCommonVideosResponse(domain, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LSJCommonVideosResponse)) {
            return false;
        }
        LSJCommonVideosResponse lSJCommonVideosResponse = (LSJCommonVideosResponse) obj;
        return Intrinsics.m3933a((Object) this.domain, (Object) lSJCommonVideosResponse.domain) && Intrinsics.m3933a(this.list, lSJCommonVideosResponse.list);
    }

    @NotNull
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    public final List<LSJVideo> getList() {
        return this.list;
    }

    public int hashCode() {
        return (this.domain.hashCode() * 31) + this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "LSJCommonVideosResponse(domain=" + this.domain + ", list=" + this.list + ')';
    }
}
