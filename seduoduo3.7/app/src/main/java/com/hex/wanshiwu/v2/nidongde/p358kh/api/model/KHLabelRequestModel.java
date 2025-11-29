package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHLabelRequestModel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHLabelRequestModel */
/* loaded from: classes2.dex */
public final class KHLabelRequestModel {
    @NotNull
    public final String lableId;

    public KHLabelRequestModel(@NotNull String lableId) {
        Intrinsics.m3923c(lableId, "lableId");
        this.lableId = lableId;
    }

    public static /* synthetic */ KHLabelRequestModel copy$default(KHLabelRequestModel kHLabelRequestModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHLabelRequestModel.lableId;
        }
        return kHLabelRequestModel.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.lableId;
    }

    @NotNull
    public final KHLabelRequestModel copy(@NotNull String lableId) {
        Intrinsics.m3923c(lableId, "lableId");
        return new KHLabelRequestModel(lableId);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KHLabelRequestModel) && Intrinsics.m3933a((Object) this.lableId, (Object) ((KHLabelRequestModel) obj).lableId);
    }

    @NotNull
    public final String getLableId() {
        return this.lableId;
    }

    public int hashCode() {
        return this.lableId.hashCode();
    }

    @NotNull
    public String toString() {
        return "KHLabelRequestModel(lableId=" + this.lableId + ')';
    }
}
