package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.novel;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MaoMiNovelHomeResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.novel.MaoMiNovelHomeResponse */
/* loaded from: classes2.dex */
public final class MaoMiNovelHomeResponse {
    public final int code;
    @NotNull
    public final List<Data> data;
    @NotNull
    public final String message;

    public MaoMiNovelHomeResponse(int i, @NotNull List<Data> data, @NotNull String message) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(message, "message");
        this.code = i;
        this.data = data;
        this.message = message;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaoMiNovelHomeResponse copy$default(MaoMiNovelHomeResponse maoMiNovelHomeResponse, int i, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = maoMiNovelHomeResponse.code;
        }
        if ((i2 & 2) != 0) {
            list = maoMiNovelHomeResponse.data;
        }
        if ((i2 & 4) != 0) {
            str = maoMiNovelHomeResponse.message;
        }
        return maoMiNovelHomeResponse.copy(i, list, str);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final List<Data> component2() {
        return this.data;
    }

    @NotNull
    public final String component3() {
        return this.message;
    }

    @NotNull
    public final MaoMiNovelHomeResponse copy(int i, @NotNull List<Data> data, @NotNull String message) {
        Intrinsics.m3923c(data, "data");
        Intrinsics.m3923c(message, "message");
        return new MaoMiNovelHomeResponse(i, data, message);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiNovelHomeResponse)) {
            return false;
        }
        MaoMiNovelHomeResponse maoMiNovelHomeResponse = (MaoMiNovelHomeResponse) obj;
        return this.code == maoMiNovelHomeResponse.code && Intrinsics.m3933a(this.data, maoMiNovelHomeResponse.data) && Intrinsics.m3933a((Object) this.message, (Object) maoMiNovelHomeResponse.message);
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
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
        return (((hashCode * 31) + this.data.hashCode()) * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "MaoMiNovelHomeResponse(code=" + this.code + ", data=" + this.data + ", message=" + this.message + ')';
    }
}
