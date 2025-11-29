package com.hex.wanshiwu.v2.nidongde.smt.api.modle.response;

import com.hex.wanshiwu.v2.nidongde.p361ks.api.model.response.KSTab;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTNavResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTNavResponse */
/* loaded from: classes2.dex */
public final class SMTNavResponse {
    @NotNull
    public final List<KSTab> data;

    public SMTNavResponse(@NotNull List<KSTab> data) {
        Intrinsics.m3923c(data, "data");
        this.data = data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SMTNavResponse copy$default(SMTNavResponse sMTNavResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sMTNavResponse.data;
        }
        return sMTNavResponse.copy(list);
    }

    @NotNull
    public final List<KSTab> component1() {
        return this.data;
    }

    @NotNull
    public final SMTNavResponse copy(@NotNull List<KSTab> data) {
        Intrinsics.m3923c(data, "data");
        return new SMTNavResponse(data);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SMTNavResponse) && Intrinsics.m3933a(this.data, ((SMTNavResponse) obj).data);
    }

    @NotNull
    public final List<KSTab> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @NotNull
    public String toString() {
        return "SMTNavResponse(data=" + this.data + ')';
    }
}
