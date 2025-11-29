package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MaoMiCartoonCategoryResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.response.category.MaoMiCartoonCategoryResponse */
/* loaded from: classes2.dex */
public final class MaoMiCartoonCategoryResponse {
    public final int code;
    @Nullable
    public final Data data;
    @NotNull
    public final String message;

    public MaoMiCartoonCategoryResponse(int i, @Nullable Data data, @NotNull String message) {
        Intrinsics.m3923c(message, "message");
        this.code = i;
        this.data = data;
        this.message = message;
    }

    public static /* synthetic */ MaoMiCartoonCategoryResponse copy$default(MaoMiCartoonCategoryResponse maoMiCartoonCategoryResponse, int i, Data data, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = maoMiCartoonCategoryResponse.code;
        }
        if ((i2 & 2) != 0) {
            data = maoMiCartoonCategoryResponse.data;
        }
        if ((i2 & 4) != 0) {
            str = maoMiCartoonCategoryResponse.message;
        }
        return maoMiCartoonCategoryResponse.copy(i, data, str);
    }

    public final int component1() {
        return this.code;
    }

    @Nullable
    public final Data component2() {
        return this.data;
    }

    @NotNull
    public final String component3() {
        return this.message;
    }

    @NotNull
    public final MaoMiCartoonCategoryResponse copy(int i, @Nullable Data data, @NotNull String message) {
        Intrinsics.m3923c(message, "message");
        return new MaoMiCartoonCategoryResponse(i, data, message);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiCartoonCategoryResponse)) {
            return false;
        }
        MaoMiCartoonCategoryResponse maoMiCartoonCategoryResponse = (MaoMiCartoonCategoryResponse) obj;
        return this.code == maoMiCartoonCategoryResponse.code && Intrinsics.m3933a(this.data, maoMiCartoonCategoryResponse.data) && Intrinsics.m3933a((Object) this.message, (Object) maoMiCartoonCategoryResponse.message);
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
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
        int i = hashCode * 31;
        Data data = this.data;
        return ((i + (data == null ? 0 : data.hashCode())) * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "MaoMiCartoonCategoryResponse(code=" + this.code + ", data=" + this.data + ", message=" + this.message + ')';
    }
}
