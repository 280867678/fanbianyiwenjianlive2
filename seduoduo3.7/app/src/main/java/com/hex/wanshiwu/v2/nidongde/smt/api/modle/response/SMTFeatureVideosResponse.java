package com.hex.wanshiwu.v2.nidongde.smt.api.modle.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTFeatureVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTFeatureVideosResponse */
/* loaded from: classes2.dex */
public final class SMTFeatureVideosResponse {
    @NotNull
    public final List<SMTCategory> items;
    @NotNull
    public final SMTCategory tui;

    public SMTFeatureVideosResponse(@NotNull SMTCategory tui, @NotNull List<SMTCategory> items) {
        Intrinsics.m3923c(tui, "tui");
        Intrinsics.m3923c(items, "items");
        this.tui = tui;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTFeatureVideosResponse copy$default(SMTFeatureVideosResponse sMTFeatureVideosResponse, SMTCategory sMTCategory, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            sMTCategory = sMTFeatureVideosResponse.tui;
        }
        if ((i & 2) != 0) {
            list = sMTFeatureVideosResponse.items;
        }
        return sMTFeatureVideosResponse.copy(sMTCategory, list);
    }

    @NotNull
    public final SMTCategory component1() {
        return this.tui;
    }

    @NotNull
    public final List<SMTCategory> component2() {
        return this.items;
    }

    @NotNull
    public final SMTFeatureVideosResponse copy(@NotNull SMTCategory tui, @NotNull List<SMTCategory> items) {
        Intrinsics.m3923c(tui, "tui");
        Intrinsics.m3923c(items, "items");
        return new SMTFeatureVideosResponse(tui, items);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SMTFeatureVideosResponse)) {
            return false;
        }
        SMTFeatureVideosResponse sMTFeatureVideosResponse = (SMTFeatureVideosResponse) obj;
        return Intrinsics.m3933a(this.tui, sMTFeatureVideosResponse.tui) && Intrinsics.m3933a(this.items, sMTFeatureVideosResponse.items);
    }

    @NotNull
    public final List<SMTCategory> getItems() {
        return this.items;
    }

    @NotNull
    public final SMTCategory getTui() {
        return this.tui;
    }

    public int hashCode() {
        return (this.tui.hashCode() * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "SMTFeatureVideosResponse(tui=" + this.tui + ", items=" + this.items + ')';
    }
}
