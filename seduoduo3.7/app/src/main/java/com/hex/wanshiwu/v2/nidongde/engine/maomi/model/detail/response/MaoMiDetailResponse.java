package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MaoMiDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.response.MaoMiDetailResponse */
/* loaded from: classes2.dex */
public final class MaoMiDetailResponse {
    public final int code;
    @NotNull
    public final Data data;
    @NotNull
    public final String message;

    public MaoMiDetailResponse(int i, @NotNull Data data, @NotNull String message) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(message, "message");
        this.code = i;
        this.data = data;
        this.message = message;
    }

    public static /* synthetic */ MaoMiDetailResponse copy$default(MaoMiDetailResponse maoMiDetailResponse, int i, Data data, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = maoMiDetailResponse.code;
        }
        if ((i2 & 2) != 0) {
            data = maoMiDetailResponse.data;
        }
        if ((i2 & 4) != 0) {
            str = maoMiDetailResponse.message;
        }
        return maoMiDetailResponse.copy(i, data, str);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final Data component2() {
        return this.data;
    }

    @NotNull
    public final String component3() {
        return this.message;
    }

    @NotNull
    public final MaoMiDetailResponse copy(int i, @NotNull Data data, @NotNull String message) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(message, "message");
        return new MaoMiDetailResponse(i, data, message);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiDetailResponse)) {
            return false;
        }
        MaoMiDetailResponse maoMiDetailResponse = (MaoMiDetailResponse) obj;
        return this.code == maoMiDetailResponse.code && Intrinsics.m3933a(this.data, maoMiDetailResponse.data) && Intrinsics.m3933a((Object) this.message, (Object) maoMiDetailResponse.message);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final Data getData() {
        return this.data;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.code).hashCode();
        return (((hashCode * 31) + this.data.hashCode()) * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "MaoMiDetailResponse(code=" + this.code + ", data=" + this.data + ", message=" + this.message + ')';
    }
}
