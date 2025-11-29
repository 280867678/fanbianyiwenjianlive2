package com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.home;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengHomeResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.loufeng.model.home.LouFengHomeResponse */
/* loaded from: classes2.dex */
public final class LouFengHomeResponse {
    @NotNull
    public final List<Data> data;
    @NotNull
    public final String msg;
    public final int status;
    public final int total_num_rows;
    public final int total_page;

    public LouFengHomeResponse(@NotNull List<Data> data, @NotNull String msg, int i, int i2, int i3) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(msg, "msg");
        this.data = data;
        this.msg = msg;
        this.status = i;
        this.total_num_rows = i2;
        this.total_page = i3;
    }

    public static /* synthetic */ LouFengHomeResponse copy$default(LouFengHomeResponse louFengHomeResponse, List list, String str, int i, int i2, int i3, int i4, Object obj) {
        List<Data> list2 = list;
        if ((i4 & 1) != 0) {
            list2 = louFengHomeResponse.data;
        }
        if ((i4 & 2) != 0) {
            str = louFengHomeResponse.msg;
        }
        String str2 = str;
        if ((i4 & 4) != 0) {
            i = louFengHomeResponse.status;
        }
        int i5 = i;
        if ((i4 & 8) != 0) {
            i2 = louFengHomeResponse.total_num_rows;
        }
        int i6 = i2;
        if ((i4 & 16) != 0) {
            i3 = louFengHomeResponse.total_page;
        }
        return louFengHomeResponse.copy(list2, str2, i5, i6, i3);
    }

    @NotNull
    public final List<Data> component1() {
        return this.data;
    }

    @NotNull
    public final String component2() {
        return this.msg;
    }

    public final int component3() {
        return this.status;
    }

    public final int component4() {
        return this.total_num_rows;
    }

    public final int component5() {
        return this.total_page;
    }

    @NotNull
    public final LouFengHomeResponse copy(@NotNull List<Data> data, @NotNull String msg, int i, int i2, int i3) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(msg, "msg");
        return new LouFengHomeResponse(data, msg, i, i2, i3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LouFengHomeResponse)) {
            return false;
        }
        LouFengHomeResponse louFengHomeResponse = (LouFengHomeResponse) obj;
        return Intrinsics.m3933a(this.data, louFengHomeResponse.data) && Intrinsics.m3933a((Object) this.msg, (Object) louFengHomeResponse.msg) && this.status == louFengHomeResponse.status && this.total_num_rows == louFengHomeResponse.total_num_rows && this.total_page == louFengHomeResponse.total_page;
    }

    @NotNull
    public final List<Data> getData() {
        return this.data;
    }

    @NotNull
    public final String getMsg() {
        return this.msg;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getTotal_num_rows() {
        return this.total_num_rows;
    }

    public final int getTotal_page() {
        return this.total_page;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        hashCode = Integer.valueOf(this.status).hashCode();
        hashCode2 = Integer.valueOf(this.total_num_rows).hashCode();
        hashCode3 = Integer.valueOf(this.total_page).hashCode();
        return (((((((this.data.hashCode() * 31) + this.msg.hashCode()) * 31) + hashCode) * 31) + hashCode2) * 31) + hashCode3;
    }

    @NotNull
    public String toString() {
        return "LouFengHomeResponse(data=" + this.data + ", msg=" + this.msg + ", status=" + this.status + ", total_num_rows=" + this.total_num_rows + ", total_page=" + this.total_page + ')';
    }
}
