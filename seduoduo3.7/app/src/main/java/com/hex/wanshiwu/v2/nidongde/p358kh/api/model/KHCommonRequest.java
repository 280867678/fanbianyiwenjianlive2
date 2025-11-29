package com.hex.wanshiwu.v2.nidongde.p358kh.api.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: KHCommonRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.kh.api.model.KHCommonRequest */
/* loaded from: classes2.dex */
public final class KHCommonRequest {
    @NotNull

    /* renamed from: ct */
    public final String f30010ct;
    @NotNull
    public final String key;

    public KHCommonRequest(@NotNull String ct, @NotNull String key) {
        Intrinsics.m3923c(ct, "ct");
        Intrinsics.m3923c(key, "key");
        this.f30010ct = ct;
        this.key = key;
    }

    public static /* synthetic */ KHCommonRequest copy$default(KHCommonRequest kHCommonRequest, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kHCommonRequest.f30010ct;
        }
        if ((i & 2) != 0) {
            str2 = kHCommonRequest.key;
        }
        return kHCommonRequest.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.f30010ct;
    }

    @NotNull
    public final String component2() {
        return this.key;
    }

    @NotNull
    public final KHCommonRequest copy(@NotNull String ct, @NotNull String key) {
        Intrinsics.m3923c(ct, "ct");
        Intrinsics.m3923c(key, "key");
        return new KHCommonRequest(ct, key);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KHCommonRequest)) {
            return false;
        }
        KHCommonRequest kHCommonRequest = (KHCommonRequest) obj;
        return Intrinsics.m3933a((Object) this.f30010ct, (Object) kHCommonRequest.f30010ct) && Intrinsics.m3933a((Object) this.key, (Object) kHCommonRequest.key);
    }

    @NotNull
    public final String getCt() {
        return this.f30010ct;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public int hashCode() {
        return (this.f30010ct.hashCode() * 31) + this.key.hashCode();
    }

    @NotNull
    public String toString() {
        return "KHCommonRequest(ct=" + this.f30010ct + ", key=" + this.key + ')';
    }
}
