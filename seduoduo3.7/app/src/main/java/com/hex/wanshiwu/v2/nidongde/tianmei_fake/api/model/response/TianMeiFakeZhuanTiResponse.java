package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TianMeiFakeZhuanTiResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeZhuanTiResponse */
/* loaded from: classes2.dex */
public final class TianMeiFakeZhuanTiResponse {
    @NotNull
    public final List<TianMeiFakeZhuanTi> cates;

    public TianMeiFakeZhuanTiResponse(@NotNull List<TianMeiFakeZhuanTi> cates) {
        Intrinsics.m3923c(cates, "cates");
        this.cates = cates;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TianMeiFakeZhuanTiResponse copy$default(TianMeiFakeZhuanTiResponse tianMeiFakeZhuanTiResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tianMeiFakeZhuanTiResponse.cates;
        }
        return tianMeiFakeZhuanTiResponse.copy(list);
    }

    @NotNull
    public final List<TianMeiFakeZhuanTi> component1() {
        return this.cates;
    }

    @NotNull
    public final TianMeiFakeZhuanTiResponse copy(@NotNull List<TianMeiFakeZhuanTi> cates) {
        Intrinsics.m3923c(cates, "cates");
        return new TianMeiFakeZhuanTiResponse(cates);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiFakeZhuanTiResponse) && Intrinsics.m3933a(this.cates, ((TianMeiFakeZhuanTiResponse) obj).cates);
    }

    @NotNull
    public final List<TianMeiFakeZhuanTi> getCates() {
        return this.cates;
    }

    public int hashCode() {
        return this.cates.hashCode();
    }

    @NotNull
    public String toString() {
        return "TianMeiFakeZhuanTiResponse(cates=" + this.cates + ')';
    }
}
