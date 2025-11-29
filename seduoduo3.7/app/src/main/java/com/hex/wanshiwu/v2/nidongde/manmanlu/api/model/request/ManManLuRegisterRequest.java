package com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.request;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ManManLuRegisterRequest.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.manmanlu.api.model.request.ManManLuRegisterRequest */
/* loaded from: classes2.dex */
public final class ManManLuRegisterRequest {
    @NotNull

    /* renamed from: a */
    public final String f30922a;
    @NotNull

    /* renamed from: b */
    public final String f30923b;
    @NotNull

    /* renamed from: c */
    public final String f30924c;

    /* renamed from: d */
    public final int f30925d;
    @NotNull

    /* renamed from: e */
    public final String f30926e;

    public ManManLuRegisterRequest(@NotNull String install_channel, @NotNull String key, @NotNull String model, int i, @NotNull String universal_id) {
        Intrinsics.m3923c(install_channel, "install_channel");
        Intrinsics.m3923c(key, "key");
        Intrinsics.m3923c(model, "model");
        Intrinsics.m3923c(universal_id, "universal_id");
        this.f30922a = install_channel;
        this.f30923b = key;
        this.f30924c = model;
        this.f30925d = i;
        this.f30926e = universal_id;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ManManLuRegisterRequest)) {
            return false;
        }
        ManManLuRegisterRequest manManLuRegisterRequest = (ManManLuRegisterRequest) obj;
        return Intrinsics.m3933a((Object) this.f30922a, (Object) manManLuRegisterRequest.f30922a) && Intrinsics.m3933a((Object) this.f30923b, (Object) manManLuRegisterRequest.f30923b) && Intrinsics.m3933a((Object) this.f30924c, (Object) manManLuRegisterRequest.f30924c) && this.f30925d == manManLuRegisterRequest.f30925d && Intrinsics.m3933a((Object) this.f30926e, (Object) manManLuRegisterRequest.f30926e);
    }

    public int hashCode() {
        int hashCode;
        hashCode = Integer.valueOf(this.f30925d).hashCode();
        return (((((((this.f30922a.hashCode() * 31) + this.f30923b.hashCode()) * 31) + this.f30924c.hashCode()) * 31) + hashCode) * 31) + this.f30926e.hashCode();
    }

    @NotNull
    public String toString() {
        return "ManManLuRegisterRequest(install_channel=" + this.f30922a + ", key=" + this.f30923b + ", model=" + this.f30924c + ", platform=" + this.f30925d + ", universal_id=" + this.f30926e + ')';
    }

    public /* synthetic */ ManManLuRegisterRequest(String str, String str2, String str3, int i, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, str2, str3, (i2 & 8) != 0 ? 2 : i, str4);
    }
}
