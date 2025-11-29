package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MaoMiCartoonDetailRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.request.MaoMiCartoonDetailRequest */
/* loaded from: classes2.dex */
public final class MaoMiCartoonDetailRequest {
    @NotNull
    public final String list_id;

    public MaoMiCartoonDetailRequest(@NotNull String list_id) {
        Intrinsics.m3923c(list_id, "list_id");
        this.list_id = list_id;
    }

    public static /* synthetic */ MaoMiCartoonDetailRequest copy$default(MaoMiCartoonDetailRequest maoMiCartoonDetailRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = maoMiCartoonDetailRequest.list_id;
        }
        return maoMiCartoonDetailRequest.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.list_id;
    }

    @NotNull
    public final MaoMiCartoonDetailRequest copy(@NotNull String list_id) {
        Intrinsics.m3923c(list_id, "list_id");
        return new MaoMiCartoonDetailRequest(list_id);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MaoMiCartoonDetailRequest) && Intrinsics.m3933a((Object) this.list_id, (Object) ((MaoMiCartoonDetailRequest) obj).list_id);
    }

    @NotNull
    public final String getList_id() {
        return this.list_id;
    }

    public int hashCode() {
        return this.list_id.hashCode();
    }

    @NotNull
    public String toString() {
        return "MaoMiCartoonDetailRequest(list_id=" + this.list_id + ')';
    }
}
