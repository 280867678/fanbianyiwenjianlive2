package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.detail;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MaoMiCartoonDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.detail.MaoMiCartoonDetailResponse */
/* loaded from: classes2.dex */
public final class MaoMiCartoonDetailResponse {
    public final int code;
    @Nullable
    public final List<Data> data;
    @NotNull
    public final String message;

    public MaoMiCartoonDetailResponse(int i, @Nullable List<Data> list, @NotNull String message) {
        Intrinsics.m3923c(message, "message");
        this.code = i;
        this.data = list;
        this.message = message;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaoMiCartoonDetailResponse copy$default(MaoMiCartoonDetailResponse maoMiCartoonDetailResponse, int i, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = maoMiCartoonDetailResponse.code;
        }
        if ((i2 & 2) != 0) {
            list = maoMiCartoonDetailResponse.data;
        }
        if ((i2 & 4) != 0) {
            str = maoMiCartoonDetailResponse.message;
        }
        return maoMiCartoonDetailResponse.copy(i, list, str);
    }

    public final int component1() {
        return this.code;
    }

    @Nullable
    public final List<Data> component2() {
        return this.data;
    }

    @NotNull
    public final String component3() {
        return this.message;
    }

    @NotNull
    public final MaoMiCartoonDetailResponse copy(int i, @Nullable List<Data> list, @NotNull String message) {
        Intrinsics.m3923c(message, "message");
        return new MaoMiCartoonDetailResponse(i, list, message);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiCartoonDetailResponse)) {
            return false;
        }
        MaoMiCartoonDetailResponse maoMiCartoonDetailResponse = (MaoMiCartoonDetailResponse) obj;
        return this.code == maoMiCartoonDetailResponse.code && Intrinsics.m3933a(this.data, maoMiCartoonDetailResponse.data) && Intrinsics.m3933a((Object) this.message, (Object) maoMiCartoonDetailResponse.message);
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final List<Data> getData() {
        return this.data;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.code).hashCode();
        int i = hashCode * 31;
        List<Data> list = this.data;
        return ((i + (list == null ? 0 : list.hashCode())) * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "MaoMiCartoonDetailResponse(code=" + this.code + ", data=" + this.data + ", message=" + this.message + ')';
    }
}
