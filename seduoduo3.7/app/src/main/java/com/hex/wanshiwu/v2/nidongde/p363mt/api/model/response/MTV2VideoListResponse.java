package com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MTV2VideoListResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.api.model.response.MTV2VideoListResponse */
/* loaded from: classes2.dex */
public final class MTV2VideoListResponse {
    @NotNull
    public final List<MTV2Video> list;

    public MTV2VideoListResponse(@NotNull List<MTV2Video> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MTV2VideoListResponse copy$default(MTV2VideoListResponse mTV2VideoListResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mTV2VideoListResponse.list;
        }
        return mTV2VideoListResponse.copy(list);
    }

    @NotNull
    public final List<MTV2Video> component1() {
        return this.list;
    }

    @NotNull
    public final MTV2VideoListResponse copy(@NotNull List<MTV2Video> list) {
        Intrinsics.m3923c(list, "list");
        return new MTV2VideoListResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MTV2VideoListResponse) && Intrinsics.m3933a(this.list, ((MTV2VideoListResponse) obj).list);
    }

    @NotNull
    public final List<MTV2Video> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "MTV2VideoListResponse(list=" + this.list + ')';
    }
}
