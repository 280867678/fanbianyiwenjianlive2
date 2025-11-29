package com.hex.wanshiwu.v2.nidongde.loufeng.api;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LFListResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.loufeng.api.LFListResponse */
/* loaded from: classes2.dex */
public final class LFListResponse {
    @Nullable
    public final List<LFInfo> data;

    public LFListResponse(@Nullable List<LFInfo> list) {
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LFListResponse copy$default(LFListResponse lFListResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lFListResponse.data;
        }
        return lFListResponse.copy(list);
    }

    @Nullable
    public final List<LFInfo> component1() {
        return this.data;
    }

    @NotNull
    public final LFListResponse copy(@Nullable List<LFInfo> list) {
        return new LFListResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LFListResponse) && Intrinsics.m3933a(this.data, ((LFListResponse) obj).data);
    }

    @Nullable
    public final List<LFInfo> getData() {
        return this.data;
    }

    public int hashCode() {
        List<LFInfo> list = this.data;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "LFListResponse(data=" + this.data + ')';
    }
}
