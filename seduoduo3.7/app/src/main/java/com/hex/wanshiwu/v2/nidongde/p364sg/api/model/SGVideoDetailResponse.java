package com.hex.wanshiwu.v2.nidongde.p364sg.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SGVideoDetail.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.api.model.SGVideoDetailResponse */
/* loaded from: classes2.dex */
public final class SGVideoDetailResponse {
    @NotNull
    public final SGVideoDetail rescont;

    public SGVideoDetailResponse(@NotNull SGVideoDetail rescont) {
        Intrinsics.m3923c(rescont, "rescont");
        this.rescont = rescont;
    }

    public static /* synthetic */ SGVideoDetailResponse copy$default(SGVideoDetailResponse sGVideoDetailResponse, SGVideoDetail sGVideoDetail, int i, Object obj) {
        if ((i & 1) != 0) {
            sGVideoDetail = sGVideoDetailResponse.rescont;
        }
        return sGVideoDetailResponse.copy(sGVideoDetail);
    }

    @NotNull
    public final SGVideoDetail component1() {
        return this.rescont;
    }

    @NotNull
    public final SGVideoDetailResponse copy(@NotNull SGVideoDetail rescont) {
        Intrinsics.m3923c(rescont, "rescont");
        return new SGVideoDetailResponse(rescont);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SGVideoDetailResponse) && Intrinsics.m3933a(this.rescont, ((SGVideoDetailResponse) obj).rescont);
    }

    @NotNull
    public final SGVideoDetail getRescont() {
        return this.rescont;
    }

    public int hashCode() {
        return this.rescont.hashCode();
    }

    @NotNull
    public String toString() {
        return "SGVideoDetailResponse(rescont=" + this.rescont + ')';
    }
}
