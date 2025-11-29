package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.home;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MaoMiCartoonHomeResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.home.MaoMiCartoonHomeResponse */
/* loaded from: classes2.dex */
public final class MaoMiCartoonHomeResponse {
    public final int code;
    @NotNull
    public final Data data;
    @NotNull
    public final String message;

    public MaoMiCartoonHomeResponse(int i, @NotNull Data data, @NotNull String message) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(message, "message");
        this.code = i;
        this.data = data;
        this.message = message;
    }

    public static /* synthetic */ MaoMiCartoonHomeResponse copy$default(MaoMiCartoonHomeResponse maoMiCartoonHomeResponse, int i, Data data, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = maoMiCartoonHomeResponse.code;
        }
        if ((i2 & 2) != 0) {
            data = maoMiCartoonHomeResponse.data;
        }
        if ((i2 & 4) != 0) {
            str = maoMiCartoonHomeResponse.message;
        }
        return maoMiCartoonHomeResponse.copy(i, data, str);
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
    public final MaoMiCartoonHomeResponse copy(int i, @NotNull Data data, @NotNull String message) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(message, "message");
        return new MaoMiCartoonHomeResponse(i, data, message);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiCartoonHomeResponse)) {
            return false;
        }
        MaoMiCartoonHomeResponse maoMiCartoonHomeResponse = (MaoMiCartoonHomeResponse) obj;
        return this.code == maoMiCartoonHomeResponse.code && Intrinsics.m3933a(this.data, maoMiCartoonHomeResponse.data) && Intrinsics.m3933a((Object) this.message, (Object) maoMiCartoonHomeResponse.message);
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
        return "MaoMiCartoonHomeResponse(code=" + this.code + ", data=" + this.data + ", message=" + this.message + ')';
    }
}
