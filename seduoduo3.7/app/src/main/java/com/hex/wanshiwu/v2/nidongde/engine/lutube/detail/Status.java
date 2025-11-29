package com.hex.wanshiwu.v2.nidongde.engine.lutube.detail;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Status.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.lutube.detail.Status */
/* loaded from: classes2.dex */
public final class Status {
    public final int code;
    @NotNull
    public final String message;

    public Status(int i, @NotNull String message) {
        Intrinsics.m3923c(message, "message");
        this.code = i;
        this.message = message;
    }

    public static /* synthetic */ Status copy$default(Status status, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = status.code;
        }
        if ((i2 & 2) != 0) {
            str = status.message;
        }
        return status.copy(i, str);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.message;
    }

    @NotNull
    public final Status copy(int i, @NotNull String message) {
        Intrinsics.m3923c(message, "message");
        return new Status(i, message);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.code == status.code && Intrinsics.m3933a((Object) this.message, (Object) status.message);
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
        return "Status(code=" + this.code + ", message=" + this.message + ')';
    }
}
