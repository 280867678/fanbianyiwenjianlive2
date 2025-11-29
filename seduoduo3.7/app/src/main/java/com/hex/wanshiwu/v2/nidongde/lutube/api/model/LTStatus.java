package com.hex.wanshiwu.v2.nidongde.lutube.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTStatus */
/* loaded from: classes2.dex */
public final class LTStatus {
    public final int code;
    @NotNull
    public final String message;

    public LTStatus(int i, @NotNull String message) {
        Intrinsics.m3923c(message, "message");
        this.code = i;
        this.message = message;
    }

    public static /* synthetic */ LTStatus copy$default(LTStatus lTStatus, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = lTStatus.code;
        }
        if ((i2 & 2) != 0) {
            str = lTStatus.message;
        }
        return lTStatus.copy(i, str);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final LTStatus copy(int i, @NotNull String message) {
        Intrinsics.m3923c(message, "message");
        return new LTStatus(i, message);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTStatus)) {
            return false;
        }
        LTStatus lTStatus = (LTStatus) obj;
        return this.code == lTStatus.code && Intrinsics.m3933a((Object) this.message, (Object) lTStatus.message);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.code).hashCode();
        return (hashCode * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "LTStatus(code=" + this.code + ", message=" + this.message + ')';
    }
}
