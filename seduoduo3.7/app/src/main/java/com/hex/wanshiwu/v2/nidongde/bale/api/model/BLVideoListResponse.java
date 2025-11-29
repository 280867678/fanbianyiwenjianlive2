package com.hex.wanshiwu.v2.nidongde.bale.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BLVideoListResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.api.model.BLVideoListResponse */
/* loaded from: classes2.dex */
public final class BLVideoListResponse {
    public final int current_page;
    @NotNull
    public final List<BLVideo> data;

    public BLVideoListResponse(int i, @NotNull List<BLVideo> data) {
        Intrinsics.m3923c(data, "data");
        this.current_page = i;
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BLVideoListResponse copy$default(BLVideoListResponse bLVideoListResponse, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = bLVideoListResponse.current_page;
        }
        if ((i2 & 2) != 0) {
            list = bLVideoListResponse.data;
        }
        return bLVideoListResponse.copy(i, list);
    }

    public final int component1() {
        return this.current_page;
    }

    @NotNull
    public final List<BLVideo> component2() {
        return this.data;
    }

    @NotNull
    public final BLVideoListResponse copy(int i, @NotNull List<BLVideo> data) {
        Intrinsics.m3923c(data, "data");
        return new BLVideoListResponse(i, data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BLVideoListResponse)) {
            return false;
        }
        BLVideoListResponse bLVideoListResponse = (BLVideoListResponse) obj;
        return this.current_page == bLVideoListResponse.current_page && Intrinsics.m3933a(this.data, bLVideoListResponse.data);
    }

    public final int getCurrent_page() {
        return this.current_page;
    }

    @NotNull
    public final List<BLVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.current_page).hashCode();
        return (hashCode * 31) + this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "BLVideoListResponse(current_page=" + this.current_page + ", data=" + this.data + ')';
    }
}
