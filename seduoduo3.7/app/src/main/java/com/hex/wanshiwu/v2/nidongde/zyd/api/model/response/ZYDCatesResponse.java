package com.hex.wanshiwu.v2.nidongde.zyd.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ZYDCatesResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.zyd.api.model.response.ZYDCatesResponse */
/* loaded from: classes2.dex */
public final class ZYDCatesResponse {
    @NotNull
    public final List<ZYDCategory> cateList;

    public ZYDCatesResponse(@NotNull List<ZYDCategory> cateList) {
        Intrinsics.m3923c(cateList, "cateList");
        this.cateList = cateList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ZYDCatesResponse copy$default(ZYDCatesResponse zYDCatesResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = zYDCatesResponse.cateList;
        }
        return zYDCatesResponse.copy(list);
    }

    @NotNull
    public final List<ZYDCategory> component1() {
        return this.cateList;
    }

    @NotNull
    public final ZYDCatesResponse copy(@NotNull List<ZYDCategory> cateList) {
        Intrinsics.m3923c(cateList, "cateList");
        return new ZYDCatesResponse(cateList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZYDCatesResponse) && Intrinsics.m3933a(this.cateList, ((ZYDCatesResponse) obj).cateList);
    }

    @NotNull
    public final List<ZYDCategory> getCateList() {
        return this.cateList;
    }

    public int hashCode() {
        return this.cateList.hashCode();
    }

    @NotNull
    public String toString() {
        return "ZYDCatesResponse(cateList=" + this.cateList + ')';
    }
}
