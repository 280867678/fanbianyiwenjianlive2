package com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KSTabResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.api.model.response.KSTabResponse */
/* loaded from: classes2.dex */
public final class KSTabResponse {
    @NotNull
    public final List<KSTab> tab;

    public KSTabResponse(@NotNull List<KSTab> tab) {
        Intrinsics.m3923c(tab, "tab");
        this.tab = tab;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KSTabResponse copy$default(KSTabResponse kSTabResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = kSTabResponse.tab;
        }
        return kSTabResponse.copy(list);
    }

    @NotNull
    public final List<KSTab> component1() {
        return this.tab;
    }

    @NotNull
    public final KSTabResponse copy(@NotNull List<KSTab> tab) {
        Intrinsics.m3923c(tab, "tab");
        return new KSTabResponse(tab);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KSTabResponse) && Intrinsics.m3933a(this.tab, ((KSTabResponse) obj).tab);
    }

    @NotNull
    public final List<KSTab> getTab() {
        return this.tab;
    }

    public int hashCode() {
        return this.tab.hashCode();
    }

    @NotNull
    public String toString() {
        return "KSTabResponse(tab=" + this.tab + ')';
    }
}
