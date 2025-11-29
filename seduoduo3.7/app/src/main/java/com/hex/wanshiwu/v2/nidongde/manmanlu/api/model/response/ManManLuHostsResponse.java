package com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ManManLuHostsResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.response.ManManLuHostsResponse */
/* loaded from: classes2.dex */
public final class ManManLuHostsResponse {
    @NotNull

    /* renamed from: a */
    public final List<ManManLuDomain> f30939a;
    @NotNull

    /* renamed from: b */
    public final List<ManManLuDomain> f30940b;
    @NotNull

    /* renamed from: c */
    public final List<ManManLuDomain> f30941c;
    @NotNull

    /* renamed from: d */
    public final List<ManManLuDomain> f30942d;

    @NotNull
    /* renamed from: a */
    public final List<ManManLuDomain> m12040a() {
        return this.f30939a;
    }

    @NotNull
    /* renamed from: b */
    public final List<ManManLuDomain> m12039b() {
        return this.f30940b;
    }

    @NotNull
    /* renamed from: c */
    public final List<ManManLuDomain> m12038c() {
        return this.f30941c;
    }

    @NotNull
    /* renamed from: d */
    public final List<ManManLuDomain> m12037d() {
        return this.f30942d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuHostsResponse)) {
            return false;
        }
        ManManLuHostsResponse manManLuHostsResponse = (ManManLuHostsResponse) obj;
        return Intrinsics.m3933a(this.f30939a, manManLuHostsResponse.f30939a) && Intrinsics.m3933a(this.f30940b, manManLuHostsResponse.f30940b) && Intrinsics.m3933a(this.f30941c, manManLuHostsResponse.f30941c) && Intrinsics.m3933a(this.f30942d, manManLuHostsResponse.f30942d);
    }

    public int hashCode() {
        return (((((this.f30939a.hashCode() * 31) + this.f30940b.hashCode()) * 31) + this.f30941c.hashCode()) * 31) + this.f30942d.hashCode();
    }

    @NotNull
    public String toString() {
        return "ManManLuHostsResponse(api=" + this.f30939a + ", comic=" + this.f30940b + ", fiction=" + this.f30941c + ", stream=" + this.f30942d + ')';
    }
}
