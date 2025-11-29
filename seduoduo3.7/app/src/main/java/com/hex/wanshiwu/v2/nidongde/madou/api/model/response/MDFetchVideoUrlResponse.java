package com.hex.wanshiwu.v2.nidongde.madou.api.model.response;

import com.hex.wanshiwu.v2.config.AppConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MDFetchVideoUrlResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.madou.api.model.response.MDFetchVideoUrlResponse */
/* loaded from: classes2.dex */
public final class MDFetchVideoUrlResponse {
    @NotNull
    public final String vodUrl;

    public MDFetchVideoUrlResponse(@NotNull String vodUrl) {
        Intrinsics.m3923c(vodUrl, "vodUrl");
        this.vodUrl = vodUrl;
    }

    public static /* synthetic */ MDFetchVideoUrlResponse copy$default(MDFetchVideoUrlResponse mDFetchVideoUrlResponse, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mDFetchVideoUrlResponse.vodUrl;
        }
        return mDFetchVideoUrlResponse.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.vodUrl;
    }

    @NotNull
    public final MDFetchVideoUrlResponse copy(@NotNull String vodUrl) {
        Intrinsics.m3923c(vodUrl, "vodUrl");
        return new MDFetchVideoUrlResponse(vodUrl);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MDFetchVideoUrlResponse) && Intrinsics.m3933a((Object) this.vodUrl, (Object) ((MDFetchVideoUrlResponse) obj).vodUrl);
    }

    @NotNull
    public final String getVideoUrl() {
        return Intrinsics.m3930a(AppConst.MDConfig.f28849j, (Object) this.vodUrl);
    }

    @NotNull
    public final String getVodUrl() {
        return this.vodUrl;
    }

    public int hashCode() {
        return this.vodUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "MDFetchVideoUrlResponse(vodUrl=" + this.vodUrl + ')';
    }
}
