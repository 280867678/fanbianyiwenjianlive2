package com.hex.wanshiwu.v2.nidongde.lutube.api.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LTHostsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.lutube.api.model.LTHostsResponse */
/* loaded from: classes2.dex */
public final class LTHostsResponse {
    @NotNull
    public final List<LTDomain> api;
    @NotNull
    public final List<LTDomain> img;
    @NotNull
    public final List<LTDomain> stream;

    public LTHostsResponse(@NotNull List<LTDomain> api, @NotNull List<LTDomain> img, @NotNull List<LTDomain> stream) {
        Intrinsics.m3923c(api, "api");
        Intrinsics.m3923c(img, "img");
        Intrinsics.m3923c(stream, "stream");
        this.api = api;
        this.img = img;
        this.stream = stream;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LTHostsResponse copy$default(LTHostsResponse lTHostsResponse, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = lTHostsResponse.api;
        }
        if ((i & 2) != 0) {
            list2 = lTHostsResponse.img;
        }
        if ((i & 4) != 0) {
            list3 = lTHostsResponse.stream;
        }
        return lTHostsResponse.copy(list, list2, list3);
    }

    @NotNull
    public final List<LTDomain> component1() {
        return this.api;
    }

    @NotNull
    public final List<LTDomain> component2() {
        return this.img;
    }

    @NotNull
    public final List<LTDomain> component3() {
        return this.stream;
    }

    @NotNull
    public final LTHostsResponse copy(@NotNull List<LTDomain> api, @NotNull List<LTDomain> img, @NotNull List<LTDomain> stream) {
        Intrinsics.m3923c(api, "api");
        Intrinsics.m3923c(img, "img");
        Intrinsics.m3923c(stream, "stream");
        return new LTHostsResponse(api, img, stream);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LTHostsResponse)) {
            return false;
        }
        LTHostsResponse lTHostsResponse = (LTHostsResponse) obj;
        return Intrinsics.m3933a(this.api, lTHostsResponse.api) && Intrinsics.m3933a(this.img, lTHostsResponse.img) && Intrinsics.m3933a(this.stream, lTHostsResponse.stream);
    }

    @NotNull
    public final List<LTDomain> getApi() {
        return this.api;
    }

    @NotNull
    public final List<LTDomain> getImg() {
        return this.img;
    }

    @NotNull
    public final List<LTDomain> getStream() {
        return this.stream;
    }

    public int hashCode() {
        return (((this.api.hashCode() * 31) + this.img.hashCode()) * 31) + this.stream.hashCode();
    }

    @NotNull
    public String toString() {
        return "LTHostsResponse(api=" + this.api + ", img=" + this.img + ", stream=" + this.stream + ')';
    }
}
