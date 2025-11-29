package com.hex.wanshiwu.v2.nidongde.aiqu.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AiQuRandomResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.aiqu.api.model.AiQuRandomResponse */
/* loaded from: classes2.dex */
public final class AiQuRandomResponse {
    @NotNull
    public final List<AiQuVideoModel> data;

    public AiQuRandomResponse(@NotNull List<AiQuVideoModel> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AiQuRandomResponse copy$default(AiQuRandomResponse aiQuRandomResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = aiQuRandomResponse.data;
        }
        return aiQuRandomResponse.copy(list);
    }

    @NotNull
    public final List<AiQuVideoModel> component1() {
        return this.data;
    }

    @NotNull
    public final AiQuRandomResponse copy(@NotNull List<AiQuVideoModel> data) {
        Intrinsics.m3923c(data, "data");
        return new AiQuRandomResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AiQuRandomResponse) && Intrinsics.m3933a(this.data, ((AiQuRandomResponse) obj).data);
    }

    @NotNull
    public final List<AiQuVideoModel> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "AiQuRandomResponse(data=" + this.data + ')';
    }
}
