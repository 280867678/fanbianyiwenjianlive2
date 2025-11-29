package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHVideo.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHVideoLabel */
/* loaded from: classes2.dex */
public final class KHVideoLabel {
    @NotNull
    public final String lableId;

    public KHVideoLabel(@NotNull String lableId) {
        Intrinsics.m3923c(lableId, "lableId");
        this.lableId = lableId;
    }

    public static /* synthetic */ KHVideoLabel copy$default(KHVideoLabel kHVideoLabel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHVideoLabel.lableId;
        }
        return kHVideoLabel.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.lableId;
    }

    @NotNull
    public final KHVideoLabel copy(@NotNull String lableId) {
        Intrinsics.m3923c(lableId, "lableId");
        return new KHVideoLabel(lableId);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof KHVideoLabel) && Intrinsics.m3933a((Object) this.lableId, (Object) ((KHVideoLabel) obj).lableId);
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
        return "KHVideoLabel(lableId=" + this.lableId + ')';
    }
}
