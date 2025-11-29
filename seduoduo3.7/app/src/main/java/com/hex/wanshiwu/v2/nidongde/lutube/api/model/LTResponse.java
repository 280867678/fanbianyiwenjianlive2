package com.hex.wanshiwu.v2.nidongde.lutube.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTResponse */
/* loaded from: classes2.dex */
public final class LTResponse<T> {
    public final T response;
    @NotNull
    public final LTStatus status;

    public LTResponse(@NotNull LTStatus status, T t) {
        Intrinsics.m3923c(status, "status");
        this.status = status;
        this.response = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LTResponse copy$default(LTResponse lTResponse, LTStatus lTStatus, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            lTStatus = lTResponse.status;
        }
        if ((i & 2) != 0) {
            obj = lTResponse.response;
        }
        return lTResponse.copy(lTStatus, obj);
    }

    @NotNull
    public final LTStatus component1() {
        return this.status;
    }

    public final T component2() {
        return this.response;
    }

    @NotNull
    public final LTResponse<T> copy(@NotNull LTStatus status, T t) {
        Intrinsics.m3923c(status, "status");
        return new LTResponse<>(status, t);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTResponse)) {
            return false;
        }
        LTResponse lTResponse = (LTResponse) obj;
        return Intrinsics.m3933a(this.status, lTResponse.status) && Intrinsics.m3933a(this.response, lTResponse.response);
    }

    public final T getResponse() {
        return this.response;
    }

    @NotNull
    public final LTStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode = this.status.hashCode() * 31;
        T t = this.response;
        return hashCode + (t == null ? 0 : t.hashCode());
    }

    @NotNull
    public String toString() {
        return "LTResponse(status=" + this.status + ", response=" + this.response + ')';
    }
}
