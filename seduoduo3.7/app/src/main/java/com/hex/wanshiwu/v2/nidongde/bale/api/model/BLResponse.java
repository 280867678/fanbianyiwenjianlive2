package com.hex.wanshiwu.v2.nidongde.bale.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BLResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.bale.api.model.BLResponse */
/* loaded from: classes2.dex */
public final class BLResponse<T> {
    @NotNull
    public final String message;
    public final T result;
    public final int status;

    public BLResponse(int i, @NotNull String message, T t) {
        Intrinsics.m3923c(message, "message");
        this.status = i;
        this.message = message;
        this.result = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BLResponse copy$default(BLResponse bLResponse, int i, String str, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = bLResponse.status;
        }
        if ((i2 & 2) != 0) {
            str = bLResponse.message;
        }
        if ((i2 & 4) != 0) {
            obj = bLResponse.result;
        }
        return bLResponse.copy(i, str, obj);
    }

    public final int component1() {
        return this.status;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    public final T component3() {
        return this.result;
    }

    @NotNull
    public final BLResponse<T> copy(int i, @NotNull String message, T t) {
        Intrinsics.m3923c(message, "message");
        return new BLResponse<>(i, message, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BLResponse)) {
            return false;
        }
        BLResponse bLResponse = (BLResponse) obj;
        return this.status == bLResponse.status && Intrinsics.m3933a((Object) this.message, (Object) bLResponse.message) && Intrinsics.m3933a(this.result, bLResponse.result);
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final T getResult() {
        return this.result;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.status).hashCode();
        int hashCode2 = ((hashCode * 31) + this.message.hashCode()) * 31;
        T t = this.result;
        return hashCode2 + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "BLResponse(status=" + this.status + ", message=" + this.message + ", result=" + this.result + ')';
    }
}
