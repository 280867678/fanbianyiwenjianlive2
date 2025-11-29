package com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TianMeiFakeCommonVideosResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeCommonVideosResponse */
/* loaded from: classes2.dex */
public final class TianMeiFakeCommonVideosResponse {
    @NotNull
    public final List<TianMeiFakeVideo> vdieos;

    public TianMeiFakeCommonVideosResponse(@NotNull List<TianMeiFakeVideo> vdieos) {
        Intrinsics.m3923c(vdieos, "vdieos");
        this.vdieos = vdieos;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TianMeiFakeCommonVideosResponse copy$default(TianMeiFakeCommonVideosResponse tianMeiFakeCommonVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = tianMeiFakeCommonVideosResponse.vdieos;
        }
        return tianMeiFakeCommonVideosResponse.copy(list);
    }

    @NotNull
    public final List<TianMeiFakeVideo> component1() {
        return this.vdieos;
    }

    @NotNull
    public final TianMeiFakeCommonVideosResponse copy(@NotNull List<TianMeiFakeVideo> vdieos) {
        Intrinsics.m3923c(vdieos, "vdieos");
        return new TianMeiFakeCommonVideosResponse(vdieos);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TianMeiFakeCommonVideosResponse) && Intrinsics.m3933a(this.vdieos, ((TianMeiFakeCommonVideosResponse) obj).vdieos);
    }

    @NotNull
    public final List<TianMeiFakeVideo> getVdieos() {
        return this.vdieos;
    }

    public int hashCode() {
        return this.vdieos.hashCode();
    }

    @NotNull
    public String toString() {
        return "TianMeiFakeCommonVideosResponse(vdieos=" + this.vdieos + ')';
    }
}
