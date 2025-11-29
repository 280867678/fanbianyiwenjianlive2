package com.hex.wanshiwu.v2.nidongde.p363mt.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MTV2ActorResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.mt.api.model.response.MTV2ActorResponse */
/* loaded from: classes2.dex */
public final class MTV2ActorResponse {
    @NotNull
    public final List<MTV2Actor> list;

    public MTV2ActorResponse(@NotNull List<MTV2Actor> list) {
        Intrinsics.m3923c(list, "list");
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MTV2ActorResponse copy$default(MTV2ActorResponse mTV2ActorResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mTV2ActorResponse.list;
        }
        return mTV2ActorResponse.copy(list);
    }

    @NotNull
    public final List<MTV2Actor> component1() {
        return this.list;
    }

    @NotNull
    public final MTV2ActorResponse copy(@NotNull List<MTV2Actor> list) {
        Intrinsics.m3923c(list, "list");
        return new MTV2ActorResponse(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MTV2ActorResponse) && Intrinsics.m3933a(this.list, ((MTV2ActorResponse) obj).list);
    }

    @NotNull
    public final List<MTV2Actor> getList() {
        return this.list;
    }

    public int hashCode() {
        return this.list.hashCode();
    }

    @NotNull
    public String toString() {
        return "MTV2ActorResponse(list=" + this.list + ')';
    }
}
