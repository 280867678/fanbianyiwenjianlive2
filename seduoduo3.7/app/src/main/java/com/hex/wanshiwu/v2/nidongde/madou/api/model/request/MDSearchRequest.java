package com.hex.wanshiwu.v2.nidongde.madou.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDSearchRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.request.MDSearchRequest */
/* loaded from: classes2.dex */
public final class MDSearchRequest extends MDCommonRequest {
    public final int pageNum;
    public final int pageSize;
    @NotNull
    public final String vod_name;

    public /* synthetic */ MDSearchRequest(String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, (i3 & 4) != 0 ? 15 : i2);
    }

    public static /* synthetic */ MDSearchRequest copy$default(MDSearchRequest mDSearchRequest, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = mDSearchRequest.vod_name;
        }
        if ((i3 & 2) != 0) {
            i = mDSearchRequest.pageNum;
        }
        if ((i3 & 4) != 0) {
            i2 = mDSearchRequest.pageSize;
        }
        return mDSearchRequest.copy(str, i, i2);
    }

    @NotNull
    public final String component1() {
        return this.vod_name;
    }

    public final int component2() {
        return this.pageNum;
    }

    public final int component3() {
        return this.pageSize;
    }

    @NotNull
    public final MDSearchRequest copy(@NotNull String vod_name, int i, int i2) {
        Intrinsics.m3923c(vod_name, "vod_name");
        return new MDSearchRequest(vod_name, i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDSearchRequest)) {
            return false;
        }
        MDSearchRequest mDSearchRequest = (MDSearchRequest) obj;
        return Intrinsics.m3933a((Object) this.vod_name, (Object) mDSearchRequest.vod_name) && this.pageNum == mDSearchRequest.pageNum && this.pageSize == mDSearchRequest.pageSize;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final String getVod_name() {
        return this.vod_name;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.pageNum).hashCode();
        hashCode2 = Integer.valueOf(this.pageSize).hashCode();
        return (((this.vod_name.hashCode() * 31) + hashCode) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "MDSearchRequest(vod_name=" + this.vod_name + ", pageNum=" + this.pageNum + ", pageSize=" + this.pageSize + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MDSearchRequest(@NotNull String vod_name, int i, int i2) {
        super(null, null, null, null, 15, null);
        Intrinsics.m3923c(vod_name, "vod_name");
        this.vod_name = vod_name;
        this.pageNum = i;
        this.pageSize = i2;
    }
}
