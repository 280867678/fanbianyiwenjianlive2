package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TianMeiFakeFenLeiResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeFenLeiResponse */
/* loaded from: classes2.dex */
public final class TianMeiFakeFenLeiResponse {
    @NotNull
    public final List<TianMeiFakeFenLei> cates;

    public TianMeiFakeFenLeiResponse(@NotNull List<TianMeiFakeFenLei> cates) {
        Intrinsics.m3923c(cates, "cates");
        this.cates = cates;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TianMeiFakeFenLeiResponse copy$default(TianMeiFakeFenLeiResponse tianMeiFakeFenLeiResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tianMeiFakeFenLeiResponse.cates;
        }
        return tianMeiFakeFenLeiResponse.copy(list);
    }

    @NotNull
    public final List<TianMeiFakeFenLei> component1() {
        return this.cates;
    }

    @NotNull
    public final TianMeiFakeFenLeiResponse copy(@NotNull List<TianMeiFakeFenLei> cates) {
        Intrinsics.m3923c(cates, "cates");
        return new TianMeiFakeFenLeiResponse(cates);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiFakeFenLeiResponse) && Intrinsics.m3933a(this.cates, ((TianMeiFakeFenLeiResponse) obj).cates);
    }

    @NotNull
    public final List<TianMeiFakeFenLei> getCates() {
        return this.cates;
    }

    public int hashCode() {
        return this.cates.hashCode();
    }

    @NotNull
    public String toString() {
        return "TianMeiFakeFenLeiResponse(cates=" + this.cates + ')';
    }
}
