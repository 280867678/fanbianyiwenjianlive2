package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHZQLabel.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHZQLabel */
/* loaded from: classes2.dex */
public final class KHZQLabel {
    @NotNull
    public final String labelClassifyId;
    @NotNull
    public final String labelClassifyName;

    public KHZQLabel(@NotNull String labelClassifyName, @NotNull String labelClassifyId) {
        Intrinsics.m3923c(labelClassifyName, "labelClassifyName");
        Intrinsics.m3923c(labelClassifyId, "labelClassifyId");
        this.labelClassifyName = labelClassifyName;
        this.labelClassifyId = labelClassifyId;
    }

    public static /* synthetic */ KHZQLabel copy$default(KHZQLabel kHZQLabel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHZQLabel.labelClassifyName;
        }
        if ((i & 2) != 0) {
            str2 = kHZQLabel.labelClassifyId;
        }
        return kHZQLabel.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.labelClassifyName;
    }

    @NotNull
    public final String component2() {
        return this.labelClassifyId;
    }

    @NotNull
    public final KHZQLabel copy(@NotNull String labelClassifyName, @NotNull String labelClassifyId) {
        Intrinsics.m3923c(labelClassifyName, "labelClassifyName");
        Intrinsics.m3923c(labelClassifyId, "labelClassifyId");
        return new KHZQLabel(labelClassifyName, labelClassifyId);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHZQLabel)) {
            return false;
        }
        KHZQLabel kHZQLabel = (KHZQLabel) obj;
        return Intrinsics.m3933a((Object) this.labelClassifyName, (Object) kHZQLabel.labelClassifyName) && Intrinsics.m3933a((Object) this.labelClassifyId, (Object) kHZQLabel.labelClassifyId);
    }

    @NotNull
    public final String getLabelClassifyId() {
        return this.labelClassifyId;
    }

    @NotNull
    public final String getLabelClassifyName() {
        return this.labelClassifyName;
    }

    public int hashCode() {
        return (this.labelClassifyName.hashCode() * 31) + this.labelClassifyId.hashCode();
    }

    @NotNull
    public String toString() {
        return "KHZQLabel(labelClassifyName=" + this.labelClassifyName + ", labelClassifyId=" + this.labelClassifyId + ')';
    }
}
