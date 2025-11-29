package com.hex.wanshiwu.v2.nidongde.smt.api.modle.response;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SMTVideoDetailResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.smt.api.modle.response.SMTVideoDetailResponse */
/* loaded from: classes2.dex */
public final class SMTVideoDetailResponse {
    @NotNull
    public final SMTVideo detail;

    public SMTVideoDetailResponse(@NotNull SMTVideo detail) {
        Intrinsics.m3923c(detail, "detail");
        this.detail = detail;
    }

    public static /* synthetic */ SMTVideoDetailResponse copy$default(SMTVideoDetailResponse sMTVideoDetailResponse, SMTVideo sMTVideo, int i, Object obj) {
        if ((i & 1) != 0) {
            sMTVideo = sMTVideoDetailResponse.detail;
        }
        return sMTVideoDetailResponse.copy(sMTVideo);
    }

    @NotNull
    public final SMTVideo component1() {
        return this.detail;
    }

    @NotNull
    public final SMTVideoDetailResponse copy(@NotNull SMTVideo detail) {
        Intrinsics.m3923c(detail, "detail");
        return new SMTVideoDetailResponse(detail);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SMTVideoDetailResponse) && Intrinsics.m3933a(this.detail, ((SMTVideoDetailResponse) obj).detail);
    }

    @NotNull
    public final SMTVideo getDetail() {
        return this.detail;
    }

    public int hashCode() {
        return this.detail.hashCode();
    }

    @NotNull
    public String toString() {
        return "SMTVideoDetailResponse(detail=" + this.detail + ')';
    }
}
