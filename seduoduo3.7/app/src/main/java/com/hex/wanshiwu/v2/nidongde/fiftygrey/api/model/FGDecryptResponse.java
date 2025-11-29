package com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FGDecryptResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.fiftygrey.api.model.FGDecryptResponse */
/* loaded from: classes2.dex */
public final class FGDecryptResponse<T> {
    public final T data;
    public final int status;

    public FGDecryptResponse(int i, T t) {
        this.status = i;
        this.data = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FGDecryptResponse copy$default(FGDecryptResponse fGDecryptResponse, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = fGDecryptResponse.status;
        }
        if ((i2 & 2) != 0) {
            obj = fGDecryptResponse.data;
        }
        return fGDecryptResponse.copy(i, obj);
    }

    public final int component1() {
        return this.status;
    }

    public final T component2() {
        return this.data;
    }

    @NotNull
    public final FGDecryptResponse<T> copy(int i, T t) {
        return new FGDecryptResponse<>(i, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FGDecryptResponse)) {
            return false;
        }
        FGDecryptResponse fGDecryptResponse = (FGDecryptResponse) obj;
        return this.status == fGDecryptResponse.status && Intrinsics.m3933a(this.data, fGDecryptResponse.data);
    }

    public final T getData() {
        return this.data;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.status).hashCode();
        int i = hashCode * 31;
        T t = this.data;
        return i + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "FGDecryptResponse(status=" + this.status + ", data=" + this.data + ')';
    }
}
