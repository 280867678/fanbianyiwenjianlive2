package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.home.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MaoMiHomeRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.home.request.MaoMiHomeRequest */
/* loaded from: classes2.dex */
public final class MaoMiHomeRequest {
    public final int page;
    @NotNull
    public final String special_id;

    public MaoMiHomeRequest(@NotNull String special_id, int i) {
        Intrinsics.m3923c(special_id, "special_id");
        this.special_id = special_id;
        this.page = i;
    }

    public static /* synthetic */ MaoMiHomeRequest copy$default(MaoMiHomeRequest maoMiHomeRequest, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = maoMiHomeRequest.special_id;
        }
        if ((i2 & 2) != 0) {
            i = maoMiHomeRequest.page;
        }
        return maoMiHomeRequest.copy(str, i);
    }

    @NotNull
    public final String component1() {
        return this.special_id;
    }

    public final int component2() {
        return this.page;
    }

    @NotNull
    public final MaoMiHomeRequest copy(@NotNull String special_id, int i) {
        Intrinsics.m3923c(special_id, "special_id");
        return new MaoMiHomeRequest(special_id, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaoMiHomeRequest)) {
            return false;
        }
        MaoMiHomeRequest maoMiHomeRequest = (MaoMiHomeRequest) obj;
        return Intrinsics.m3933a((Object) this.special_id, (Object) maoMiHomeRequest.special_id) && this.page == maoMiHomeRequest.page;
    }

    public final int getPage() {
        return this.page;
    }

    @NotNull
    public final String getSpecial_id() {
        return this.special_id;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.page).hashCode();
        return (this.special_id.hashCode() * 31) + hashCode;
    }

    @NotNull
    public String toString() {
        return "MaoMiHomeRequest(special_id=" + this.special_id + ", page=" + this.page + ')';
    }
}
