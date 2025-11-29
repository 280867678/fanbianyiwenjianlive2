package com.hex.wanshiwu.v2.nidongde.madou.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDNavInfoResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDNavInfoResponse */
/* loaded from: classes2.dex */
public final class MDNavInfoResponse {
    @NotNull
    public final List<MDNavInfo> nav;

    public MDNavInfoResponse(@NotNull List<MDNavInfo> nav) {
        Intrinsics.m3923c(nav, "nav");
        this.nav = nav;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MDNavInfoResponse copy$default(MDNavInfoResponse mDNavInfoResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mDNavInfoResponse.nav;
        }
        return mDNavInfoResponse.copy(list);
    }

    @NotNull
    public final List<MDNavInfo> component1() {
        return this.nav;
    }

    @NotNull
    public final MDNavInfoResponse copy(@NotNull List<MDNavInfo> nav) {
        Intrinsics.m3923c(nav, "nav");
        return new MDNavInfoResponse(nav);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MDNavInfoResponse) && Intrinsics.m3933a(this.nav, ((MDNavInfoResponse) obj).nav);
    }

    @NotNull
    public final List<MDNavInfo> getNav() {
        return this.nav;
    }

    public int hashCode() {
        return this.nav.hashCode();
    }

    @NotNull
    public String toString() {
        return "MDNavInfoResponse(nav=" + this.nav + ')';
    }
}
