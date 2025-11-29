package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MaoMiDetailRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.detail.request.MaoMiDetailRequest */
/* loaded from: classes2.dex */
public final class MaoMiDetailRequest {
    @NotNull

    /* renamed from: id */
    public final String f29635id;

    public MaoMiDetailRequest(@NotNull String id) {
        Intrinsics.m3923c(id, "id");
        this.f29635id = id;
    }

    public static /* synthetic */ MaoMiDetailRequest copy$default(MaoMiDetailRequest maoMiDetailRequest, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = maoMiDetailRequest.f29635id;
        }
        return maoMiDetailRequest.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.f29635id;
    }

    @NotNull
    public final MaoMiDetailRequest copy(@NotNull String id) {
        Intrinsics.m3923c(id, "id");
        return new MaoMiDetailRequest(id);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MaoMiDetailRequest) && Intrinsics.m3933a((Object) this.f29635id, (Object) ((MaoMiDetailRequest) obj).f29635id);
    }

    @NotNull
    public final String getId() {
        return this.f29635id;
    }

    public int hashCode() {
        return this.f29635id.hashCode();
    }

    @NotNull
    public String toString() {
        return "MaoMiDetailRequest(id=" + this.f29635id + ')';
    }
}
