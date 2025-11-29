package com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.request;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MaoMiCartoonListRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.maomi.model.cartoon.request.MaoMiCartoonListRequest */
/* loaded from: classes2.dex */
public final class MaoMiCartoonListRequest {
    public final int page;

    public MaoMiCartoonListRequest(int i) {
        this.page = i;
    }

    public static /* synthetic */ MaoMiCartoonListRequest copy$default(MaoMiCartoonListRequest maoMiCartoonListRequest, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = maoMiCartoonListRequest.page;
        }
        return maoMiCartoonListRequest.copy(i);
    }

    public final int component1() {
        return this.page;
    }

    @NotNull
    public final MaoMiCartoonListRequest copy(int i) {
        return new MaoMiCartoonListRequest(i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MaoMiCartoonListRequest) && this.page == ((MaoMiCartoonListRequest) obj).page;
    }

    public final int getPage() {
        return this.page;
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.page).hashCode();
        return hashCode;
    }

    @NotNull
    public String toString() {
        return "MaoMiCartoonListRequest(page=" + this.page + ')';
    }
}
