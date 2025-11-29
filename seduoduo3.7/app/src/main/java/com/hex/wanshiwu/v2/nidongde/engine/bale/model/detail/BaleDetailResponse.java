package com.hex.wanshiwu.v2.nidongde.engine.bale.model.detail;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BaleDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.bale.model.detail.BaleDetailResponse */
/* loaded from: classes2.dex */
public final class BaleDetailResponse {
    @NotNull
    public final String message;
    @NotNull
    public final Result result;
    public final int status;

    public BaleDetailResponse(@NotNull String message, @NotNull Result result, int i) {
        Intrinsics.m3923c(message, "message");
        Intrinsics.m3923c(result, "result");
        this.message = message;
        this.result = result;
        this.status = i;
    }

    public static /* synthetic */ BaleDetailResponse copy$default(BaleDetailResponse baleDetailResponse, String str, Result result, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = baleDetailResponse.message;
        }
        if ((i2 & 2) != 0) {
            result = baleDetailResponse.result;
        }
        if ((i2 & 4) != 0) {
            i = baleDetailResponse.status;
        }
        return baleDetailResponse.copy(str, result, i);
    }

    @NotNull
    public final String component1() {
        return this.message;
    }

    @NotNull
    public final Result component2() {
        return this.result;
    }

    public final int component3() {
        return this.status;
    }

    @NotNull
    public final BaleDetailResponse copy(@NotNull String message, @NotNull Result result, int i) {
        Intrinsics.m3923c(message, "message");
        Intrinsics.m3923c(result, "result");
        return new BaleDetailResponse(message, result, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BaleDetailResponse)) {
            return false;
        }
        BaleDetailResponse baleDetailResponse = (BaleDetailResponse) obj;
        return Intrinsics.m3933a((Object) this.message, (Object) baleDetailResponse.message) && Intrinsics.m3933a(this.result, baleDetailResponse.result) && this.status == baleDetailResponse.status;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final Result getResult() {
        return this.result;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.status).hashCode();
        return (((this.message.hashCode() * 31) + this.result.hashCode()) * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "BaleDetailResponse(message=" + this.message + ", result=" + this.result + ", status=" + this.status + ')';
    }
}
